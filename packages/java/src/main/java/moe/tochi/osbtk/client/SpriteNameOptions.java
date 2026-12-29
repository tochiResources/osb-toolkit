package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Set a sprite's name.
 */
public final class SpriteNameOptions {
    /**
     * The new sprite name.
     */
    public final String name;

    private SpriteNameOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `SpriteNameOptions` with positional values.
     */
    public SpriteNameOptions(String name) {
        java.util.Objects.requireNonNull(name, "name");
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
     * Builder for {@link SpriteNameOptions}.
     */
    public static final class Builder {
        private String name;

        /**
         * The new sprite name.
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
        public SpriteNameOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new SpriteNameOptions(this);
        }
    }
}
