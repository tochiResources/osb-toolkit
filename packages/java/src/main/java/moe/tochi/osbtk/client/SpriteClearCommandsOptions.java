package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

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

    /**
     * Creates options for `SpriteClearCommandsOptions` with positional values.
     */
    public SpriteClearCommandsOptions(StoryboardCommandKind kind) {
        java.util.Objects.requireNonNull(kind, "kind");
        this.cleanCut = null;
        this.fromTime = null;
        this.kind = kind;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearCommandsOptions` with positional values.
     */
    public SpriteClearCommandsOptions(StoryboardCommandKind kind, Boolean cleanCut) {
        java.util.Objects.requireNonNull(kind, "kind");
        this.cleanCut = cleanCut;
        this.fromTime = null;
        this.kind = kind;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearCommandsOptions` with positional values.
     */
    public SpriteClearCommandsOptions(StoryboardCommandKind kind, Boolean cleanCut, Double fromTime) {
        java.util.Objects.requireNonNull(kind, "kind");
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.kind = kind;
        this.toTime = null;
    }

    /**
     * Creates options for `SpriteClearCommandsOptions` with positional values.
     */
    public SpriteClearCommandsOptions(StoryboardCommandKind kind, Boolean cleanCut, Double fromTime, Double toTime) {
        java.util.Objects.requireNonNull(kind, "kind");
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.kind = kind;
        this.toTime = toTime;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link SpriteClearCommandsOptions}.
     */
    public static final class Builder {
        private Boolean cleanCut;
        private Double fromTime;
        private StoryboardCommandKind kind;
        private Double toTime;

        /**
         * Split/trim overlapping commands at the cut boundaries (default `true`).
         */
        public Builder cleanCut(Boolean value) {
            this.cleanCut = value;
            return this;
        }

        /**
         * The range start in milliseconds (unbounded when omitted).
         */
        public Builder fromTime(Double value) {
            this.fromTime = value;
            return this;
        }

        /**
         * The command kind to clear.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The range end in milliseconds (unbounded when omitted).
         */
        public Builder toTime(Double value) {
            this.toTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteClearCommandsOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            return new SpriteClearCommandsOptions(this);
        }
    }
}
