package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Create a 3D sprite node with a texture path, origin and optional additive flag.
 */
public final class Sprite3dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    public final Boolean additive;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private Sprite3dCreateOptions(Builder builder) {
        this.additive = builder.additive;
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
     * Builder for {@link Sprite3dCreateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private Integer origin;
        private String texturePath;

        /**
         * Whether the sprite composites additively.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * The sprite anchor origin id (`0..8`).
         */
        public Builder origin(Integer value) {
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
        public Sprite3dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Sprite3dCreateOptions(this);
        }
    }
}
