//! Project expression host method/property/call implementations.

use super::project_host::{
    canonical_property, channel_matches, channel_value_at, evaluate_property, is_vector_property,
    vector_axis_order,
};
use super::project_host_descriptors::*;
use super::project_host_ops::AeHost;
use super::value::Value;
use super::{ExprContext, ExprError, ExprLimits, ExprResult};

impl AeHost<'_, '_> {
    pub(super) fn member_plain(
        &mut self,
        receiver: &Value,
        kind: &str,
        property: &str,
        ctx: &ExprContext,
    ) -> Option<Value> {
        match kind {
            "comp" => {
                let name = string_field(receiver, "name")?;
                let comp_idx = self
                    .session
                    .project
                    .items
                    .iter()
                    .position(|item| item.name == name)?;
                let comp = self.session.project.items.get(comp_idx)?;
                match property {
                    "name" => Some(Value::String(comp.name.clone())),
                    "width" => Some(Value::Number(f64::from(comp.width))),
                    "height" => Some(Value::Number(f64::from(comp.height))),
                    "duration" => Some(Value::Number(comp.duration / 1000.0)),
                    "frameRate" => Some(Value::Number(comp.frame_rate)),
                    "numLayers" => Some(Value::Number(comp.layers.len() as f64)),
                    "marker" => Some(markers_descriptor(&comp.name, None)),
                    "layer" => Some(Value::Undefined),
                    _ => None,
                }
            }
            "layer" => self.layer_member(receiver, property, ctx),
            "property" => self.property_member(receiver, property, ctx),
            "markers" => match property {
                "numKeys" => Some(Value::Number(self.marker_count(receiver)? as f64)),
                _ => None,
            },
            "textSource" => match property {
                "style" => {
                    let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)?;
                    let layer = self
                        .session
                        .project
                        .items
                        .get(comp_idx)?
                        .layers
                        .get(layer_idx)?;
                    let text = layer.text.as_ref()?;
                    Some(Value::object([
                        ("__kind", Value::String("textStyle".into())),
                        ("fontSize", Value::Number(text.font_size.unwrap_or(72.0))),
                        (
                            "fillColor",
                            Value::Array(vec![
                                Value::Number(1.0),
                                Value::Number(1.0),
                                Value::Number(1.0),
                            ]),
                        ),
                        ("applyFill", Value::Bool(text.has_color_fill)),
                        ("applyStroke", Value::Bool(text.has_stroke)),
                        (
                            "strokeColor",
                            Value::Array(vec![
                                Value::Number(1.0),
                                Value::Number(1.0),
                                Value::Number(1.0),
                            ]),
                        ),
                        (
                            "strokeWidth",
                            Value::Number(text.stroke_thickness.unwrap_or(1.0)),
                        ),
                        ("tracking", Value::Number(text.tracking.unwrap_or(0.0))),
                        ("fauxBold", Value::Bool(text.faux_bold)),
                        ("fauxItalic", Value::Bool(text.faux_italic)),
                    ]))
                }
                _ => None,
            },
            "text" => match property {
                "sourceText" => {
                    let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)?;
                    let layer = self
                        .session
                        .project
                        .items
                        .get(comp_idx)?
                        .layers
                        .get(layer_idx)?;
                    Some(source_text_descriptor(
                        &string_field(receiver, "comp")?,
                        layer_idx,
                        layer
                            .text
                            .as_ref()
                            .map(|text| text.input.clone())
                            .unwrap_or_default(),
                    ))
                }
                "style" => None,
                _ => None,
            },
            "footage" | "project" => object_field(receiver, property).cloned(),
            _ => None,
        }
    }

    pub(super) fn call_method_host(
        &mut self,
        receiver: &Value,
        method: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        let Some(kind) = object_kind(receiver) else {
            return Ok(None);
        };
        match kind {
            "comp" => {
                let name = string_field(receiver, "name").unwrap_or_default();
                let comp_idx = self
                    .session
                    .project
                    .items
                    .iter()
                    .position(|item| item.name == name)
                    .ok_or_else(|| ExprError::UnknownIdentifier(format!("comp `{name}`")))?;
                let comp = &self.session.project.items[comp_idx];
                match method {
                    "layer" => {
                        let selector = args.first().cloned().unwrap_or(Value::Undefined);
                        let pos = find_layer(comp, &selector)
                            .ok_or_else(|| ExprError::runtime("layer not found"))?;
                        Ok(Some(layer_descriptor(&comp.name, pos, &comp.layers[pos])))
                    }
                    "marker" => Ok(Some(markers_descriptor(&comp.name, None))),
                    _ => Ok(None),
                }
            }
            "layer" => {
                let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)
                    .ok_or_else(|| ExprError::runtime("invalid layer descriptor"))?;
                let comp = &self.session.project.items[comp_idx];
                let layer = &comp.layers[layer_idx];
                match method {
                    "property" => {
                        let name = args
                            .first()
                            .map(Value::to_string_value)
                            .ok_or_else(|| ExprError::runtime("property name required"))?;
                        let (canonical, axis_hint) = canonical_property(&name);
                        let axis = axis_hint.unwrap_or_default();
                        let value = self
                            .property_value(
                                comp_idx,
                                layer_idx,
                                &canonical,
                                &axis,
                                ctx.time_seconds,
                                false,
                            )?
                            .unwrap_or(Value::Undefined);
                        Ok(Some(property_descriptor(
                            &comp.name, layer_idx, &canonical, &axis, value,
                        )))
                    }
                    "sourceRectAtTime" => {
                        let source_id = layer
                            .source_id
                            .or(layer.source_ae_item_id.and_then(|v| u32::try_from(v).ok()));
                        let (width, height) = source_id
                            .and_then(|id| {
                                self.session.project.items.iter().find(|item| item.id == id)
                            })
                            .map(|item| (f64::from(item.width), f64::from(item.height)))
                            .unwrap_or((f64::from(comp.width), f64::from(comp.height)));
                        Ok(Some(Value::object([
                            ("left", Value::Number(0.0)),
                            ("top", Value::Number(0.0)),
                            ("width", Value::Number(width)),
                            ("height", Value::Number(height)),
                        ])))
                    }
                    "marker" => Ok(Some(markers_descriptor(&comp.name, Some(layer_idx)))),
                    _ => Ok(None),
                }
            }
            "property" => {
                let (comp_idx, layer_idx) = descriptor_comp_layer(self.session, receiver)
                    .ok_or_else(|| ExprError::runtime("invalid property descriptor"))?;
                let property = string_field(receiver, "property").unwrap_or_default();
                let axis = string_field(receiver, "axis").unwrap_or_default();
                match method {
                    "valueAtTime" => {
                        let time = args
                            .first()
                            .map(Value::to_number)
                            .unwrap_or(ctx.time_seconds);
                        let pre = args.get(1).is_none_or(Value::truthy);
                        Ok(self.property_value(comp_idx, layer_idx, &property, &axis, time, pre)?)
                    }
                    "nearestKey" => {
                        let _ = args;
                        Ok(Some(Value::Undefined))
                    }
                    _ => Ok(None),
                }
            }
            "markers" => {
                let (comp_idx, layer_idx) = self
                    .marker_args(receiver)
                    .ok_or_else(|| ExprError::runtime("invalid marker descriptor"))?;
                match method {
                    "key" => {
                        let index = args
                            .first()
                            .map(Value::to_number)
                            .unwrap_or(1.0)
                            .round()
                            .max(1.0) as usize
                            - 1;
                        Ok(Some(
                            self.marker_object(comp_idx, layer_idx, index)
                                .unwrap_or(Value::Undefined),
                        ))
                    }
                    "nearestKey" => {
                        let target = args.first().map(Value::to_number).unwrap_or(0.0) * 1000.0;
                        let comp = &self.session.project.items[comp_idx];
                        let markers = match layer_idx {
                            Some(pos) => &comp.layers[pos].markers,
                            None => &comp.markers,
                        };
                        let nearest = markers
                            .iter()
                            .enumerate()
                            .min_by(|(_, a), (_, b)| {
                                (a.time - target).abs().total_cmp(&(b.time - target).abs())
                            })
                            .map(|(index, _)| index);
                        Ok(Some(
                            nearest
                                .and_then(|index| self.marker_object(comp_idx, layer_idx, index))
                                .unwrap_or(Value::Undefined),
                        ))
                    }
                    _ => Ok(None),
                }
            }
            "textSource" | "text" => match method {
                "toString" => Ok(Some(Value::String(receiver.to_string_value()))),
                _ => Ok(None),
            },
            "textStyle" => {
                let mut style = receiver.clone();
                if let Value::Object(map) = &mut style {
                    match method {
                        "setFontSize" => {
                            map.insert(
                                "fontSize".into(),
                                args.first().cloned().unwrap_or(Value::Number(72.0)),
                            );
                        }
                        "setFillColor" => {
                            map.insert(
                                "fillColor".into(),
                                args.first().cloned().unwrap_or(Value::Array(vec![
                                    Value::Number(1.0),
                                    Value::Number(1.0),
                                    Value::Number(1.0),
                                ])),
                            );
                        }
                        "setApplyFill" => {
                            map.insert(
                                "applyFill".into(),
                                args.first().cloned().unwrap_or(Value::Bool(true)),
                            );
                        }
                        "setApplyStroke" => {
                            map.insert(
                                "applyStroke".into(),
                                args.first().cloned().unwrap_or(Value::Bool(false)),
                            );
                        }
                        "setStrokeColor" => {
                            map.insert(
                                "strokeColor".into(),
                                args.first().cloned().unwrap_or(Value::Array(vec![
                                    Value::Number(1.0),
                                    Value::Number(1.0),
                                    Value::Number(1.0),
                                ])),
                            );
                        }
                        "setStrokeWidth" => {
                            map.insert(
                                "strokeWidth".into(),
                                args.first().cloned().unwrap_or(Value::Number(1.0)),
                            );
                        }
                        "setTracking" => {
                            map.insert(
                                "tracking".into(),
                                args.first().cloned().unwrap_or(Value::Number(0.0)),
                            );
                        }
                        "setFauxBold" => {
                            map.insert(
                                "fauxBold".into(),
                                args.first().cloned().unwrap_or(Value::Bool(false)),
                            );
                        }
                        "setFauxItalic" => {
                            map.insert(
                                "fauxItalic".into(),
                                args.first().cloned().unwrap_or(Value::Bool(false)),
                            );
                        }
                        _ => return Ok(None),
                    }
                }
                Ok(Some(style))
            }
            _ => Ok(None),
        }
    }

    pub(super) fn call_global_host(
        &mut self,
        name: &str,
        args: &[Value],
        ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        match name {
            "comp" => {
                let selector = args.first().cloned().unwrap_or(Value::Undefined);
                let index = find_comp(self.session.project, &selector)
                    .ok_or_else(|| ExprError::runtime("composition not found"))?;
                Ok(Some(comp_descriptor(
                    &self.session.project.items[index].name,
                )))
            }
            "footage" => {
                let selector = args.first().cloned().unwrap_or(Value::Undefined);
                let name = selector.to_string_value();
                let item = self.session.project.items.iter().find(|item| {
                    item.name == name
                        || item.path.as_deref() == Some(name.as_str())
                        || (item.kind == crate::after_effects::AeItemKind::Footage
                            && item.id.to_string() == name)
                });
                Ok(Some(
                    item.map(footage_descriptor).unwrap_or(Value::Undefined),
                ))
            }
            "effect" => {
                let name = args.first().map(Value::to_string_value).unwrap_or_default();
                let layer = self.layer();
                let index = layer.and_then(|layer| {
                    layer.effects.iter().position(|effect| {
                        effect.match_name == name
                            || effect.display_name.as_deref() == Some(name.as_str())
                    })
                });
                Ok(index.map(|index| {
                    Value::object([
                        ("__kind", Value::String("effect".into())),
                        ("comp", Value::String(self.comp_name())),
                        ("layer_pos", Value::Number((self.layer_idx + 1) as f64)),
                        ("effect_index", Value::Number((index + 1) as f64)),
                        ("name", Value::String(name)),
                    ])
                }))
            }
            "thisComp" => Ok(Some(comp_descriptor(&self.comp_name()))),
            _ => {
                let _ = ctx;
                Ok(None)
            }
        }
    }

    pub(super) fn pre_value_host(
        &mut self,
        property: &str,
        time_seconds: f64,
        ctx: &ExprContext,
    ) -> Option<Value> {
        evaluate_property(
            self.session,
            self.comp_idx,
            self.layer_idx,
            property,
            &ctx.axis,
            time_seconds,
            true,
        )
        .ok()
        .flatten()
    }

    pub(super) fn loop_value_host(
        &mut self,
        kind: &str,
        num_keyframes: usize,
        time_seconds: f64,
        ctx: &ExprContext,
    ) -> Option<Value> {
        let layer = self.layer()?;
        let (canonical, axis_hint) = canonical_property(&ctx.property);
        let axis = if ctx.axis.is_empty() {
            axis_hint.unwrap_or_default()
        } else {
            ctx.axis.clone()
        };
        if is_vector_property(&canonical) && axis.is_empty() {
            let mut values = Vec::new();
            for dim in vector_axis_order(Some(layer)) {
                let value = self.loop_value_host(
                    kind,
                    num_keyframes,
                    time_seconds,
                    &ExprContext {
                        axis: dim.to_string(),
                        ..ctx.clone()
                    },
                );
                if let Some(value) = value {
                    values.push(value);
                }
            }
            return (!values.is_empty()).then_some(Value::Array(values));
        }
        let channel = layer
            .channels
            .iter()
            .find(|channel| channel_matches(channel, &canonical, &axis))?;
        let keys = &channel.keyframes;
        if keys.len() < 2 {
            return channel_value_at(channel, time_seconds * 1000.0);
        }
        let (direction, loop_type) = kind.split_once('-').unwrap_or(("out", kind));
        let first = keys.first()?.time;
        let last = keys.last()?.time;
        let count = if num_keyframes == 0 {
            keys.len()
        } else {
            (num_keyframes + 1).min(keys.len())
        };
        let slice = &keys[keys.len() - count..];
        if slice.len() < 2 {
            return channel_value_at(channel, time_seconds * 1000.0);
        }
        let mut range_start = slice.first()?.time;
        let mut range_end = slice.last()?.time;
        if direction == "in" {
            range_start = keys[0].time;
            range_end = keys[count - 1].time;
        }
        let span = (range_end - range_start).abs();
        if span <= 1e-9 {
            return channel_value_at(channel, time_seconds * 1000.0);
        }
        let time_ms = time_seconds * 1000.0;
        if (direction == "out" && time_ms <= last) || (direction == "in" && time_ms >= first) {
            return channel_value_at(channel, time_ms);
        }
        let offset = if direction == "out" {
            time_ms - range_end
        } else {
            range_start - time_ms
        };
        let cycle = offset / span;
        let fract = offset.rem_euclid(span);
        let mapped = match loop_type {
            "pingpong" => {
                let period = fract.rem_euclid(2.0 * span);
                if period <= span {
                    range_start + period
                } else {
                    range_end - (period - span)
                }
            }
            _ => range_start + fract,
        };
        let _ = cycle;
        channel_value_at(channel, mapped)
    }

    pub(super) fn limits_host(&self) -> ExprLimits {
        self.session.limits
    }
}
