//! Factory requests that build a single [`StoryboardCommand`] from plain values,
//! mirroring OsbSprite's command overloads (`moveX(time, x)`,
//! `moveX(startTime, endTime, startX, endX)`, `moveX(easing, ...)`).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{EasingValue, ParameterType};
use crate::math::{Color4, Vector2};
use crate::storyboard::{CommandValue, ParameterValue, StoryboardCommand, StoryboardCommandKind};

/// A request to build a command of any kind from typed endpoint values.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandCreateRequest {
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds; defaults to `startTime`.
    #[serde(default)]
    pub end_time: Option<f64>,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The value at the start time.
    pub start: CommandValue,
    /// The value at the end time; defaults to `start`.
    #[serde(default)]
    pub end: Option<CommandValue>,
}

macro_rules! typed_create_request {
    ($(#[$doc:meta])* $name:ident, $value:ty, $what:literal) => {
        $(#[$doc])*
        #[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
        #[serde(rename_all = "camelCase")]
        pub struct $name {
            /// The command start time in milliseconds.
            pub start_time: f64,
            /// The command end time in milliseconds; defaults to `startTime`.
            #[serde(default)]
            pub end_time: Option<f64>,
            /// The easing function.
            #[serde(default)]
            pub easing: EasingValue,
            #[doc = concat!("The ", $what, " at the start time.")]
            pub start: $value,
            #[doc = concat!("The ", $what, " at the end time; defaults to `start`.")]
            #[serde(default)]
            pub end: Option<$value>,
        }
    };
}

typed_create_request!(
    /// A request to build a scalar command (moveX, moveY, scale, rotate, fade).
    CommandScalarCreateRequest,
    f64,
    "scalar value"
);
typed_create_request!(
    /// A request to build a vector command (move, scaleVec, anchor).
    CommandVectorCreateRequest,
    Vector2,
    "vector value"
);
typed_create_request!(
    /// A request to build a color command (color, colorHsb).
    CommandColorCreateRequest,
    Color4,
    "color value"
);

/// A request to build a parameter command (additive, flipH, flipV).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandParameterCreateRequest {
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds; defaults to `startTime`.
    #[serde(default)]
    pub end_time: Option<f64>,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The parameter to apply.
    pub parameter: ParameterType,
}

fn command(
    kind: StoryboardCommandKind,
    start_time: f64,
    end_time: Option<f64>,
    easing: EasingValue,
    start: CommandValue,
    end: Option<CommandValue>,
) -> StoryboardCommand {
    StoryboardCommand {
        kind,
        start_time,
        end_time: end_time.unwrap_or(start_time),
        easing,
        end: end.unwrap_or(start),
        start,
    }
}

impl CommandCreateRequest {
    /// Builds the command.
    pub fn build(self) -> StoryboardCommand {
        command(
            self.kind,
            self.start_time,
            self.end_time,
            self.easing,
            self.start,
            self.end,
        )
    }
}

impl CommandScalarCreateRequest {
    /// Builds a command of `kind` with scalar endpoints.
    pub fn build(self, kind: StoryboardCommandKind) -> StoryboardCommand {
        let wrap = CommandValue::Scalar;
        command(
            kind,
            self.start_time,
            self.end_time,
            self.easing,
            wrap(self.start),
            self.end.map(wrap),
        )
    }
}

impl CommandVectorCreateRequest {
    /// Builds a command of `kind` with vector endpoints.
    pub fn build(self, kind: StoryboardCommandKind) -> StoryboardCommand {
        let wrap = CommandValue::Vector2;
        command(
            kind,
            self.start_time,
            self.end_time,
            self.easing,
            wrap(self.start),
            self.end.map(wrap),
        )
    }
}

impl CommandColorCreateRequest {
    /// Builds a command of `kind` with color endpoints.
    pub fn build(self, kind: StoryboardCommandKind) -> StoryboardCommand {
        let wrap = CommandValue::Color;
        command(
            kind,
            self.start_time,
            self.end_time,
            self.easing,
            wrap(self.start),
            self.end.map(wrap),
        )
    }
}

impl CommandParameterCreateRequest {
    /// Builds the parameter command.
    pub fn build(self) -> StoryboardCommand {
        let value = CommandValue::Parameter(match self.parameter {
            ParameterType::FlipHorizontal => ParameterValue::FlipHorizontal(1.0),
            ParameterType::FlipVertical => ParameterValue::FlipVertical(1.0),
            ParameterType::Additive => ParameterValue::Additive(1.0),
        });
        command(
            StoryboardCommandKind::Parameter,
            self.start_time,
            self.end_time,
            self.easing,
            value,
            None,
        )
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn instant_commands_end_where_they_start() {
        let request: CommandScalarCreateRequest =
            serde_json::from_value(serde_json::json!({ "startTime": 500, "start": 0.5 })).unwrap();
        let command = request.build(StoryboardCommandKind::Fade);
        assert_eq!(command.end_time, 500.0);
        assert_eq!(command.end, CommandValue::Scalar(0.5));
    }

    #[test]
    fn parameter_commands_carry_their_parameter() {
        let request: CommandParameterCreateRequest = serde_json::from_value(
            serde_json::json!({ "startTime": 0, "endTime": 1000, "parameter": "Additive" }),
        )
        .unwrap();
        let command = request.build();
        assert_eq!(command.kind, StoryboardCommandKind::Parameter);
        assert_eq!(
            command.start,
            CommandValue::Parameter(ParameterValue::Additive(1.0))
        );
    }
}
