package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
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
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them). Either point of a pair may be left
     * open: it then runs to the first or last command. Pairs are resolved into
     * ordered, merged timespans.
     */
    public final List<ActiveSpan> activeSpans;
    /**
     * The command split threshold for `.osb` export.
     */
    public final Double commandSplitThreshold;
    /**
     * Whether the sprite is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The sprite's name.
     */
    public final String name;

    private SpriteConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.exclude = builder.exclude;
        this.name = builder.name;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions() {
        this.activeSpans = null;
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.name = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.name = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = null;
        this.name = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.name = null;
    }

    /**
     * Creates options for `SpriteConfigureOptions` with positional values.
     */
    public SpriteConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean exclude, String name) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.name = name;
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
        private List<ActiveSpan> activeSpans;
        private Double commandSplitThreshold;
        private Boolean exclude;
        private String name;

        /**
         * The in/out point pairs the object is active in, replacing the current
         * ones (an empty list clears them). Either point of a pair may be left
         * open: it then runs to the first or last command. Pairs are resolved into
         * ordered, merged timespans.
         */
        public Builder activeSpans(List<ActiveSpan> value) {
            this.activeSpans = value;
            return this;
        }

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
         * The sprite's name.
         */
        public Builder name(String value) {
            this.name = value;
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
