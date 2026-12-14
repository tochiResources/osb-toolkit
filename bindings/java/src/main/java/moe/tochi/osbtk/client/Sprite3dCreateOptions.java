package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A `Sprite3d.create` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean additive;
        private Integer origin;
        private String texturePath;

        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        public Builder origin(Integer value) {
            this.origin = value;
            return this;
        }

        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        public Sprite3dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Sprite3dCreateOptions(this);
        }
    }
}
