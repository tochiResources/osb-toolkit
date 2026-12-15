package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * A 2D command helper's typed input.
 */
public final class CommandHelperOptions {
    /**
     * The scaling anchor time.
     */
    public final Double anchor;
    /**
     * The split time.
     */
    public final Double at;
    /**
     * The alignment beat duration.
     */
    public final Double beat;
    /**
     * The input commands.
     */
    public final List<StoryboardCommand> commands;
    /**
     * The duplication count.
     */
    public final Integer count;
    /**
     * The shift delta.
     */
    public final Double delta;
    /**
     * The easing function.
     */
    public final Easing easing;
    /**
     * The range end time.
     */
    public final Double end;
    /**
     * The scaling factor.
     */
    public final Double factor;
    /**
     * A command kind filter or target.
     */
    public final StoryboardCommandKind kind;
    /**
     * The randomization maximum.
     */
    public final Double max;
    /**
     * The randomization minimum.
     */
    public final Double min;
    /**
     * The flatten mode.
     */
    public final String mode;
    /**
     * The duplication time offset.
     */
    public final Double offset;
    /**
     * The easing sample count.
     */
    public final Integer samples;
    /**
     * The randomization seed.
     */
    public final Integer seed;
    /**
     * The range start time.
     */
    public final Double start;
    /**
     * The alignment subdivision.
     */
    public final Integer subdivision;
    /**
     * The quantize time step.
     */
    public final Double timeStep;
    /**
     * The merge tolerance.
     */
    public final Double tolerance;
    /**
     * The value offset for mapCommands.
     */
    public final Double valueOffset;
    /**
     * The value scale for mapCommands.
     */
    public final Double valueScale;
    /**
     * The alignment/quantize value step.
     */
    public final Double valueStep;
    /**
     * The cubic-bezier x1 control point.
     */
    public final Double x1;
    /**
     * The cubic-bezier x2 control point.
     */
    public final Double x2;
    /**
     * The cubic-bezier y1 control point.
     */
    public final Double y1;
    /**
     * The cubic-bezier y2 control point.
     */
    public final Double y2;

    private CommandHelperOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.at = builder.at;
        this.beat = builder.beat;
        this.commands = builder.commands;
        this.count = builder.count;
        this.delta = builder.delta;
        this.easing = builder.easing;
        this.end = builder.end;
        this.factor = builder.factor;
        this.kind = builder.kind;
        this.max = builder.max;
        this.min = builder.min;
        this.mode = builder.mode;
        this.offset = builder.offset;
        this.samples = builder.samples;
        this.seed = builder.seed;
        this.start = builder.start;
        this.subdivision = builder.subdivision;
        this.timeStep = builder.timeStep;
        this.tolerance = builder.tolerance;
        this.valueOffset = builder.valueOffset;
        this.valueScale = builder.valueScale;
        this.valueStep = builder.valueStep;
        this.x1 = builder.x1;
        this.x2 = builder.x2;
        this.y1 = builder.y1;
        this.y2 = builder.y2;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Double anchor;
        private Double at;
        private Double beat;
        private List<StoryboardCommand> commands;
        private Integer count;
        private Double delta;
        private Easing easing;
        private Double end;
        private Double factor;
        private StoryboardCommandKind kind;
        private Double max;
        private Double min;
        private String mode;
        private Double offset;
        private Integer samples;
        private Integer seed;
        private Double start;
        private Integer subdivision;
        private Double timeStep;
        private Double tolerance;
        private Double valueOffset;
        private Double valueScale;
        private Double valueStep;
        private Double x1;
        private Double x2;
        private Double y1;
        private Double y2;

        public Builder anchor(Double value) {
            this.anchor = value;
            return this;
        }

        public Builder at(Double value) {
            this.at = value;
            return this;
        }

        public Builder beat(Double value) {
            this.beat = value;
            return this;
        }

        public Builder commands(List<StoryboardCommand> value) {
            this.commands = value;
            return this;
        }

        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        public Builder delta(Double value) {
            this.delta = value;
            return this;
        }

        public Builder easing(Easing value) {
            this.easing = value;
            return this;
        }

        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        public Builder factor(Double value) {
            this.factor = value;
            return this;
        }

        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        public Builder min(Double value) {
            this.min = value;
            return this;
        }

        public Builder mode(String value) {
            this.mode = value;
            return this;
        }

        public Builder offset(Double value) {
            this.offset = value;
            return this;
        }

        public Builder samples(Integer value) {
            this.samples = value;
            return this;
        }

        public Builder seed(Integer value) {
            this.seed = value;
            return this;
        }

        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        public Builder subdivision(Integer value) {
            this.subdivision = value;
            return this;
        }

        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        public Builder valueOffset(Double value) {
            this.valueOffset = value;
            return this;
        }

        public Builder valueScale(Double value) {
            this.valueScale = value;
            return this;
        }

        public Builder valueStep(Double value) {
            this.valueStep = value;
            return this;
        }

        public Builder x1(Double value) {
            this.x1 = value;
            return this;
        }

        public Builder x2(Double value) {
            this.x2 = value;
            return this;
        }

        public Builder y1(Double value) {
            this.y1 = value;
            return this;
        }

        public Builder y2(Double value) {
            this.y2 = value;
            return this;
        }

        public CommandHelperOptions build() {
            java.util.Objects.requireNonNull(commands, "commands");
            return new CommandHelperOptions(this);
        }
    }
}
