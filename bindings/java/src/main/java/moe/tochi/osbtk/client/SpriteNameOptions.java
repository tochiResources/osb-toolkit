package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public SpriteNameOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new SpriteNameOptions(this);
        }
    }
}
