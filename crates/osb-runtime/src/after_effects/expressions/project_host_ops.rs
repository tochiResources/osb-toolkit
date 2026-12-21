//! Project expression host: `AeHost` state, query/global and ExprHost impl.

use super::host::{ExprHost, ExprQuery};
use super::project_host::{canonical_property, channel_matches, evaluate_property, ExprSession};
use super::project_host_descriptors::*;
use super::value::Value;
use super::{ExprContext, ExprError, ExprLimits, ExprResult};
use crate::after_effects::{AeItem, AeLayer};

pub struct AeHost<'s, 'p> {
    pub(super) session: &'s ExprSession<'p>,
    pub(super) comp_idx: usize,
    pub(super) layer_idx: usize,
}

impl<'s, 'p> AeHost<'s, 'p> {
    pub fn new(session: &'s ExprSession<'p>, comp_idx: usize, layer_idx: usize) -> Self {
        AeHost {
            session,
            comp_idx,
            layer_idx,
        }
    }

    pub(super) fn comp(&self) -> Option<&'p AeItem> {
        self.session.project.items.get(self.comp_idx)
    }

    pub(super) fn layer(&self) -> Option<&'p AeLayer> {
        self.comp()?.layers.get(self.layer_idx)
    }

    pub(super) fn comp_name(&self) -> String {
        self.comp()
            .map(|comp| comp.name.clone())
            .unwrap_or_default()
    }

    pub(super) fn property_value(
        &self,
        comp_idx: usize,
        layer_idx: usize,
        property: &str,
        axis: &str,
        time_seconds: f64,
        pre: bool,
    ) -> ExprResult<Option<Value>> {
        evaluate_property(
            self.session,
            comp_idx,
            layer_idx,
            property,
            axis,
            time_seconds,
            pre,
        )
    }

    pub(super) fn layer_member(
        &mut self,
        receiver: &Value,
        property: &str,
        _ctx: &ExprContext,
    ) -> Option<Value> {
        let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)?;
        let comp = self.session.project.items.get(comp_idx)?;
        let layer = comp.layers.get(layer_idx)?;
        let comp_name = comp.name.clone();
        match property {
            "name" => Some(Value::String(layer.name.clone())),
            "index" => Some(Value::Number(f64::from(layer.index.max(1)))),
            "inPoint" => Some(Value::Number(layer.start_time / 1000.0)),
            "outPoint" => Some(Value::Number(layer.end_time / 1000.0)),
            "startTime" => Some(Value::Number(layer.start_time / 1000.0)),
            "enabled" => Some(Value::Bool(layer.visible)),
            "audioEnabled" => Some(Value::Bool(layer.audio_enabled)),
            "hasParent" => Some(Value::Bool(layer.parent_id.is_some())),
            "parent" => layer.parent_id.and_then(|id| {
                comp.layers
                    .iter()
                    .position(|candidate| candidate.id == id)
                    .map(|pos| layer_descriptor(&comp_name, pos, &comp.layers[pos]))
            }),
            "source" => {
                let source_id = layer
                    .source_id
                    .or(layer.source_ae_item_id.and_then(|v| u32::try_from(v).ok()))?;
                self.session
                    .project
                    .items
                    .iter()
                    .find(|item| item.id == source_id)
                    .map(footage_descriptor)
            }
            "width" | "height" => {
                let source_id = layer
                    .source_id
                    .or(layer.source_ae_item_id.and_then(|v| u32::try_from(v).ok()));
                let item = source_id
                    .and_then(|id| self.session.project.items.iter().find(|item| item.id == id));
                let value = match property {
                    "width" => item.map(|item| item.width).unwrap_or(comp.width),
                    _ => item.map(|item| item.height).unwrap_or(comp.height),
                };
                Some(Value::Number(f64::from(value)))
            }
            "transform" => Some(transform_descriptor(&comp_name, layer_idx)),
            "marker" => Some(markers_descriptor(&comp_name, Some(layer_idx))),
            "text" => layer
                .text
                .as_ref()
                .map(|_| text_descriptor(&comp_name, layer_idx)),
            _ => None,
        }
    }

    pub(super) fn property_member(
        &mut self,
        receiver: &Value,
        property: &str,
        ctx: &ExprContext,
    ) -> Option<Value> {
        match property {
            "value" => object_field(receiver, Value::BOXED_VALUE).cloned(),
            "numKeys" => {
                let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)?;
                let name = string_field(receiver, "property")?;
                let axis = string_field(receiver, "axis").unwrap_or_default();
                let layer = self
                    .session
                    .project
                    .items
                    .get(comp_idx)?
                    .layers
                    .get(layer_idx)?;
                let channel = layer.channels.iter().find(|channel| {
                    channel_matches(channel, &canonical_property(&name).0, &axis)
                })?;
                Some(Value::Number(channel.keyframes.len() as f64))
            }
            _ => {
                let _ = ctx;
                None
            }
        }
    }

    pub(super) fn marker_object(
        &self,
        comp_idx: usize,
        layer_idx: Option<usize>,
        index: usize,
    ) -> Option<Value> {
        let comp = self.session.project.items.get(comp_idx)?;
        let marker = if let Some(layer_idx) = layer_idx {
            comp.layers.get(layer_idx)?.markers.get(index)?
        } else {
            comp.markers.get(index)?
        };
        Some(Value::object([
            ("time", Value::Number(marker.time / 1000.0)),
            ("comment", Value::String(marker.comment.clone())),
            ("duration", Value::Number(0.0)),
            ("chapter", Value::String(String::new())),
            ("url", Value::String(String::new())),
            ("frameTarget", Value::String(String::new())),
            ("cuePointName", Value::String(String::new())),
            ("label", Value::Number(0.0)),
        ]))
    }

    pub(super) fn marker_count(&self, receiver: &Value) -> Option<usize> {
        let comp_name = string_field(receiver, "comp")?;
        let comp_idx = self
            .session
            .project
            .items
            .iter()
            .position(|item| item.name == comp_name)?;
        let comp = self.session.project.items.get(comp_idx)?;
        if let Some(layer_pos) = number_field(receiver, "layer_pos") {
            Some(comp.layers.get(layer_pos)?.markers.len())
        } else {
            Some(comp.markers.len())
        }
    }

    pub(super) fn marker_args(&self, receiver: &Value) -> Option<(usize, Option<usize>)> {
        let comp_name = string_field(receiver, "comp")?;
        let comp_idx = self
            .session
            .project
            .items
            .iter()
            .position(|item| item.name == comp_name)?;
        let layer_idx = number_field(receiver, "layer_pos");
        Some((comp_idx, layer_idx))
    }
}

impl ExprHost for AeHost<'_, '_> {
    fn query(&mut self, query: ExprQuery, ctx: &ExprContext) -> Option<Value> {
        match query {
            ExprQuery::Comp { name } => {
                if let Some(name) = name {
                    find_comp(self.session.project, &Value::String(name))
                        .map(|idx| comp_descriptor(&self.session.project.items[idx].name))
                } else {
                    Some(comp_descriptor(&self.comp_name()))
                }
            }
            ExprQuery::Layer { comp, selector } => {
                let comp_idx = match comp {
                    Some(name) => self
                        .session
                        .project
                        .items
                        .iter()
                        .position(|item| item.name == name)?,
                    None => self.comp_idx,
                };
                let comp = self.session.project.items.get(comp_idx)?;
                let pos = find_layer(comp, &selector)?;
                Some(layer_descriptor(&comp.name, pos, &comp.layers[pos]))
            }
            ExprQuery::Property {
                time_seconds,
                pre_expression,
                property,
                ..
            } => self
                .property_value(
                    self.comp_idx,
                    self.layer_idx,
                    &property,
                    &ctx.axis,
                    time_seconds.unwrap_or(ctx.time_seconds),
                    pre_expression,
                )
                .ok()
                .flatten(),
            ExprQuery::Transform {
                time_seconds,
                pre_expression,
                ..
            } => self
                .property_value(
                    self.comp_idx,
                    self.layer_idx,
                    "transform",
                    "",
                    time_seconds.unwrap_or(ctx.time_seconds),
                    pre_expression,
                )
                .ok()
                .flatten(),
            ExprQuery::Rect { time_seconds, .. } => {
                let _ = time_seconds;
                let comp = self.comp()?;
                let layer = self.layer()?;
                let source_id = layer
                    .source_id
                    .or(layer.source_ae_item_id.and_then(|v| u32::try_from(v).ok()));
                let (width, height) = source_id
                    .and_then(|id| self.session.project.items.iter().find(|item| item.id == id))
                    .map(|item| (f64::from(item.width), f64::from(item.height)))
                    .unwrap_or((f64::from(comp.width), f64::from(comp.height)));
                Some(Value::object([
                    ("left", Value::Number(0.0)),
                    ("top", Value::Number(0.0)),
                    ("width", Value::Number(width)),
                    ("height", Value::Number(height)),
                ]))
            }
            ExprQuery::Markers { .. } => {
                Some(markers_descriptor(&self.comp_name(), Some(self.layer_idx)))
            }
            ExprQuery::Footage { selector } => {
                let name = selector.to_string_value();
                self.session
                    .project
                    .items
                    .iter()
                    .find(|item| item.name == name)
                    .map(footage_descriptor)
            }
            ExprQuery::Data { .. } => None,
            ExprQuery::Project => Some(Value::object([
                ("__kind", Value::String("project".into())),
                (
                    "name",
                    Value::String(
                        self.session
                            .project
                            .items
                            .first()
                            .map(|item| item.name.clone())
                            .unwrap_or_default(),
                    ),
                ),
            ])),
            ExprQuery::Source => self.global("source", ctx).ok().flatten(),
        }
    }

    fn global(&mut self, name: &str, _ctx: &ExprContext) -> ExprResult<Option<Value>> {
        Ok(match name {
            "thisComp" => self.comp().map(|comp| comp_descriptor(&comp.name)),
            "thisLayer" => self
                .layer()
                .map(|layer| layer_descriptor(&self.comp_name(), self.layer_idx, layer)),
            "project" => Some(Value::object([
                ("__kind", Value::String("project".into())),
                ("name", Value::String(String::new())),
            ])),
            "thisProperty" => {
                let Some(layer) = self.layer() else {
                    return Ok(None);
                };
                let Some(comp) = self.comp() else {
                    return Ok(None);
                };
                Some(layer_descriptor(&comp.name, self.layer_idx, layer))
            }
            _ => None,
        })
    }

    fn member(
        &mut self,
        receiver: &Value,
        property: &str,
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        let Some(kind) = object_kind(receiver) else {
            return Ok(None);
        };
        if kind == "transform" {
            let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)
                .ok_or_else(|| ExprError::runtime("invalid transform descriptor"))?;
            let comp = self
                .session
                .project
                .items
                .get(comp_idx)
                .ok_or_else(|| ExprError::runtime("composition not found"))?;
            let (property_name, axis) = match property {
                "position" => ("position", ""),
                "anchorPoint" => ("anchorpoint", ""),
                "scale" => ("scale", ""),
                "rotation" | "rotateZ" => ("rotation", ""),
                "opacity" => ("opacity", ""),
                "xPosition" => ("position", "x"),
                "yPosition" => ("position", "y"),
                _ => return Ok(None),
            };
            let Some(value) = self.property_value(
                comp_idx,
                layer_idx,
                property_name,
                axis,
                ctx.time_seconds,
                false,
            )?
            else {
                return Ok(None);
            };
            return Ok(Some(property_descriptor(
                &comp.name,
                layer_idx,
                property_name,
                axis,
                value,
            )));
        }
        Ok(self.member_plain(receiver, kind, property, ctx))
    }

    fn call_method(
        &mut self,
        receiver: &Value,
        method: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        self.call_method_host(receiver, method, args, ctx)
    }

    fn call_global(
        &mut self,
        name: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        self.call_global_host(name, args, ctx)
    }

    fn pre_value(&mut self, property: &str, time_seconds: f64, ctx: &ExprContext) -> Option<Value> {
        self.pre_value_host(property, time_seconds, ctx)
    }

    fn loop_value(
        &mut self,
        kind: &str,
        num_keyframes: usize,
        time_seconds: f64,
        ctx: &ExprContext,
    ) -> Option<Value> {
        self.loop_value_host(kind, num_keyframes, time_seconds, ctx)
    }

    fn limits(&self) -> ExprLimits {
        self.limits_host()
    }
}
