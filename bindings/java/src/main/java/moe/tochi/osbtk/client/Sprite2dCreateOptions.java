package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;

/**
 * Create a 2D sprite node value.
 */
public final class Sprite2dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    public final Boolean additive;
    /**
     * An optional sprite node name for generator lookups.
     */
    public final String name;
    /**
     * The 2D anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private Sprite2dCreateOptions(Builder builder) {
        this.additive = builder.additive;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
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
     * Builder for {@link Sprite2dCreateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private String name;
        private OsbOrigin origin;
        private String texturePath;

        /**
         * Whether the sprite composites additively.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * An optional sprite node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The 2D anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Sprite2dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Sprite2dCreateOptions(this);
        }
    }
}
