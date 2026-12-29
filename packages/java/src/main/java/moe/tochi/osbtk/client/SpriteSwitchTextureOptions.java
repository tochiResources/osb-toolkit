package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to switch a sprite to another texture at a time with a hard cut.
 */
public final class SpriteSwitchTextureOptions {
    /**
     * How long the old sprite keeps drawing after `time`, in milliseconds.
     */
    public final Double overlap;
    /**
     * The new texture path (relative to the mapset).
     */
    public final String texturePath;
    /**
     * The switch time in milliseconds.
     */
    public final Double time;

    private SpriteSwitchTextureOptions(Builder builder) {
        this.overlap = builder.overlap;
        this.texturePath = builder.texturePath;
        this.time = builder.time;
    }

    /**
     * Creates options for `SpriteSwitchTextureOptions` with positional values.
     */
    public SpriteSwitchTextureOptions(Double time, String texturePath) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.overlap = null;
        this.texturePath = texturePath;
        this.time = time;
    }

    /**
     * Creates options for `SpriteSwitchTextureOptions` with positional values.
     */
    public SpriteSwitchTextureOptions(Double time, String texturePath, Double overlap) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.overlap = overlap;
        this.texturePath = texturePath;
        this.time = time;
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
     * Builder for {@link SpriteSwitchTextureOptions}.
     */
    public static final class Builder {
        private Double overlap;
        private String texturePath;
        private Double time;

        /**
         * How long the old sprite keeps drawing after `time`, in milliseconds.
         */
        public Builder overlap(Double value) {
            this.overlap = value;
            return this;
        }

        /**
         * The new texture path (relative to the mapset).
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * The switch time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteSwitchTextureOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            java.util.Objects.requireNonNull(time, "time");
            return new SpriteSwitchTextureOptions(this);
        }
    }
}
