package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a sprite's excluded flag.
 */
public final class SpriteExcludeOptions {
    /**
     * Whether the sprite is excluded from output.
     */
    public final Boolean exclude;

    private SpriteExcludeOptions(Builder builder) {
        this.exclude = builder.exclude;
    }

    /**
     * Creates options for `SpriteExcludeOptions` with positional values.
     */
    public SpriteExcludeOptions(Boolean exclude) {
        java.util.Objects.requireNonNull(exclude, "exclude");
        this.exclude = exclude;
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
     * Builder for {@link SpriteExcludeOptions}.
     */
    public static final class Builder {
        private Boolean exclude;

        /**
         * Whether the sprite is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new SpriteExcludeOptions(this);
        }
    }
}
