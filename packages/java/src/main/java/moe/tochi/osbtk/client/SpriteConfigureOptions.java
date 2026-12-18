package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a sprite's (or animation's) static configuration: name, export flags and
 * After Effects-style in/out points. Output clips the commands to the points:
 * commands crossing a point are split there and the state at the in point is
 * held, like a texture switch, so motion stays continuous.
 */
public final class SpriteConfigureOptions {
    /**
     * The command split threshold for `.osb` export.
     */
    public final Double commandSplitThreshold;
    /**
     * Whether the sprite is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The in point (ms); a negative value clears it.
     */
    public final Double inPoint;
    /**
     * The sprite's name.
     */
    public final String name;
    /**
     * The out point (ms); a negative value clears it.
     */
    public final Double outPoint;

    private SpriteConfigureOptions(Builder builder) {
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.exclude = builder.exclude;
        this.inPoint = builder.inPoint;
        this.name = builder.name;
        this.outPoint = builder.outPoint;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions() {
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.inPoint = null;
        this.name = null;
        this.outPoint = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(Double inPoint) {
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.inPoint = inPoint;
        this.name = null;
        this.outPoint = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(Double inPoint, Double outPoint) {
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.inPoint = inPoint;
        this.name = null;
        this.outPoint = outPoint;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(Double inPoint, Double outPoint, Double commandSplitThreshold) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = null;
        this.inPoint = inPoint;
        this.name = null;
        this.outPoint = outPoint;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(Double inPoint, Double outPoint, Double commandSplitThreshold, Boolean exclude) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.name = null;
        this.outPoint = outPoint;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(Double inPoint, Double outPoint, Double commandSplitThreshold, Boolean exclude, String name) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.name = name;
        this.outPoint = outPoint;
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
     * Builder for {@link SpriteConfigureOptions}.
     */
    public static final class Builder {
        private Double commandSplitThreshold;
        private Boolean exclude;
        private Double inPoint;
        private String name;
        private Double outPoint;

        /**
         * The command split threshold for `.osb` export.
         */
        public Builder commandSplitThreshold(Double value) {
            this.commandSplitThreshold = value;
            return this;
        }

        /**
         * Whether the sprite is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The in point (ms); a negative value clears it.
         */
        public Builder inPoint(Double value) {
            this.inPoint = value;
            return this;
        }

        /**
         * The sprite's name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The out point (ms); a negative value clears it.
         */
        public Builder outPoint(Double value) {
            this.outPoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteConfigureOptions build() {
            return new SpriteConfigureOptions(this);
        }
    }
}
