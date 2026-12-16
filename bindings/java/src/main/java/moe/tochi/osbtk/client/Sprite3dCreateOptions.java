package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Create a 3D sprite node value.
 */
public final class Sprite3dCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    public final Boolean additive;
    /**
     * An optional sprite node name for generator lookups.
     */
    public final String name;
    /**
     * The 3D anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private Sprite3dCreateOptions(Builder builder) {
        this.additive = builder.additive;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Sprite3dCreateOptions` with positional values.
     */
    public Sprite3dCreateOptions(String texturePath) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = null;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Sprite3dCreateOptions` with positional values.
     */
    public Sprite3dCreateOptions(String texturePath, Boolean additive) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Sprite3dCreateOptions` with positional values.
     */
    public Sprite3dCreateOptions(String texturePath, Boolean additive, String name) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.name = name;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Sprite3dCreateOptions` with positional values.
     */
    public Sprite3dCreateOptions(String texturePath, Boolean additive, String name, Integer origin) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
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
        private String name;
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
         * An optional sprite node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The 3D anchor origin id (`0..8`).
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
