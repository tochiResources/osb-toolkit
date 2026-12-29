package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Tritone` Color Correction effect.
 */
public final class CreateTritoneOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Highlights.
     */
    public final Color4 highlights;
    /**
     * Midtones.
     */
    public final Color4 midtones;
    /**
     * Shadows.
     */
    public final Color4 shadows;

    private CreateTritoneOptions(Builder builder) {
        this.blend = builder.blend;
        this.highlights = builder.highlights;
        this.midtones = builder.midtones;
        this.shadows = builder.shadows;
    }

    /**
     * Creates options for `CreateTritoneOptions` with positional values.
     */
    public CreateTritoneOptions() {
        this.blend = null;
        this.highlights = null;
        this.midtones = null;
        this.shadows = null;
    }

    /**
     * Creates options for `CreateTritoneOptions` with positional values.
     */
    public CreateTritoneOptions(Color4 highlights) {
        this.blend = null;
        this.highlights = highlights;
        this.midtones = null;
        this.shadows = null;
    }

    /**
     * Creates options for `CreateTritoneOptions` with positional values.
     */
    public CreateTritoneOptions(Color4 highlights, Color4 midtones) {
        this.blend = null;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = null;
    }

    /**
     * Creates options for `CreateTritoneOptions` with positional values.
     */
    public CreateTritoneOptions(Color4 highlights, Color4 midtones, Color4 shadows) {
        this.blend = null;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = shadows;
    }

    /**
     * Creates options for `CreateTritoneOptions` with positional values.
     */
    public CreateTritoneOptions(Color4 highlights, Color4 midtones, Color4 shadows, Double blend) {
        this.blend = blend;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = shadows;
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
     * Builder for {@link CreateTritoneOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Color4 highlights;
        private Color4 midtones;
        private Color4 shadows;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Highlights.
         */
        public Builder highlights(Color4 value) {
            this.highlights = value;
            return this;
        }

        /**
         * Midtones.
         */
        public Builder midtones(Color4 value) {
            this.midtones = value;
            return this;
        }

        /**
         * Shadows.
         */
        public Builder shadows(Color4 value) {
            this.shadows = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTritoneOptions build() {
            return new CreateTritoneOptions(this);
        }
    }
}
