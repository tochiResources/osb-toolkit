package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;

/**
 * Clear commands of one kind on a sprite, optionally within a time range.
 */
public final class SpriteClearCommandsOptions {
    /**
     * Split/trim overlapping commands at the cut boundaries (default `true`).
     */
    public final Boolean cleanCut;
    /**
     * The range start in milliseconds (unbounded when omitted).
     */
    public final Double fromTime;
    /**
     * The command kind to clear.
     */
    public final StoryboardCommandKind kind;
    /**
     * The range end in milliseconds (unbounded when omitted).
     */
    public final Double toTime;

    private SpriteClearCommandsOptions(Builder builder) {
        this.cleanCut = builder.cleanCut;
        this.fromTime = builder.fromTime;
        this.kind = builder.kind;
        this.toTime = builder.toTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean cleanCut;
        private Double fromTime;
        private StoryboardCommandKind kind;
        private Double toTime;

        public Builder cleanCut(Boolean value) {
            this.cleanCut = value;
            return this;
        }

        public Builder fromTime(Double value) {
            this.fromTime = value;
            return this;
        }

        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        public Builder toTime(Double value) {
            this.toTime = value;
            return this;
        }

        public SpriteClearCommandsOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            return new SpriteClearCommandsOptions(this);
        }
    }
}
