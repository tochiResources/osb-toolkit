package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * A 3D node command-clear request.
 */
public final class Node3dClearOptions {
    /**
     * Whether overlapping commands are trimmed.
     */
    public final Boolean cleanCut;
    /**
     * The range start in milliseconds.
     */
    public final Double fromTime;
    /**
     * The optional command kind to clear.
     */
    public final StoryboardCommandKind kind;
    /**
     * The range end in milliseconds.
     */
    public final Double toTime;

    private Node3dClearOptions(Builder builder) {
        this.cleanCut = builder.cleanCut;
        this.fromTime = builder.fromTime;
        this.kind = builder.kind;
        this.toTime = builder.toTime;
    }

    /**
     * Creates options for `Node3dClearOptions` with positional values.
     */
    public Node3dClearOptions() {
        this.cleanCut = null;
        this.fromTime = null;
        this.kind = null;
        this.toTime = null;
    }

    /**
     * Creates options for `Node3dClearOptions` with positional values.
     */
    public Node3dClearOptions(Boolean cleanCut) {
        this.cleanCut = cleanCut;
        this.fromTime = null;
        this.kind = null;
        this.toTime = null;
    }

    /**
     * Creates options for `Node3dClearOptions` with positional values.
     */
    public Node3dClearOptions(Boolean cleanCut, Double fromTime) {
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.kind = null;
        this.toTime = null;
    }

    /**
     * Creates options for `Node3dClearOptions` with positional values.
     */
    public Node3dClearOptions(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind) {
        this.cleanCut = cleanCut;
        this.fromTime = fromTime;
        this.kind = kind;
        this.toTime = null;
    }

    /**
     * Creates options for `Node3dClearOptions` with positional values.
     */
    public Node3dClearOptions(Boolean cleanCut, Double fromTime, StoryboardCommandKind kind, Double toTime) {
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
     * Builder for {@link Node3dClearOptions}.
     */
    public static final class Builder {
        private Boolean cleanCut;
        private Double fromTime;
        private StoryboardCommandKind kind;
        private Double toTime;

        /**
         * Whether overlapping commands are trimmed.
         */
        public Builder cleanCut(Boolean value) {
            this.cleanCut = value;
            return this;
        }

        /**
         * The range start in milliseconds.
         */
        public Builder fromTime(Double value) {
            this.fromTime = value;
            return this;
        }

        /**
         * The optional command kind to clear.
         */
        public Builder kind(StoryboardCommandKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The range end in milliseconds.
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
        public Node3dClearOptions build() {
            return new Node3dClearOptions(this);
        }
    }
}
