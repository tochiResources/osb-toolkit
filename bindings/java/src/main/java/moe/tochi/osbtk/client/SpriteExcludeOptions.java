package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean exclude;

        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        public SpriteExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new SpriteExcludeOptions(this);
        }
    }
}
