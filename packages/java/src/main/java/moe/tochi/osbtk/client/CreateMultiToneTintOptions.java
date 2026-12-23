package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Multi-Tone Tint` Color Correction effect.
 */
public final class CreateMultiToneTintOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blend;
    /**
     * Brights.
     */
    public final Color4 brights;
    /**
     * Darktones.
     */
    public final Color4 darktones;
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
    /**
     * Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
     */
    public final Long tones;

    private CreateMultiToneTintOptions(Builder builder) {
        this.blend = builder.blend;
        this.brights = builder.brights;
        this.darktones = builder.darktones;
        this.highlights = builder.highlights;
        this.midtones = builder.midtones;
        this.shadows = builder.shadows;
        this.tones = builder.tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions() {
        this.blend = null;
        this.brights = null;
        this.darktones = null;
        this.highlights = null;
        this.midtones = null;
        this.shadows = null;
        this.tones = null;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones) {
        this.blend = null;
        this.brights = null;
        this.darktones = null;
        this.highlights = null;
        this.midtones = null;
        this.shadows = null;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights) {
        this.blend = null;
        this.brights = null;
        this.darktones = null;
        this.highlights = highlights;
        this.midtones = null;
        this.shadows = null;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights, Color4 brights) {
        this.blend = null;
        this.brights = brights;
        this.darktones = null;
        this.highlights = highlights;
        this.midtones = null;
        this.shadows = null;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights, Color4 brights, Color4 midtones) {
        this.blend = null;
        this.brights = brights;
        this.darktones = null;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = null;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights, Color4 brights, Color4 midtones, Color4 darktones) {
        this.blend = null;
        this.brights = brights;
        this.darktones = darktones;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = null;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights, Color4 brights, Color4 midtones, Color4 darktones, Color4 shadows) {
        this.blend = null;
        this.brights = brights;
        this.darktones = darktones;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = shadows;
        this.tones = tones;
    }

    /**
     * Creates options for `CreateMultiToneTintOptions` with positional values.
     */
    public CreateMultiToneTintOptions(Long tones, Color4 highlights, Color4 brights, Color4 midtones, Color4 darktones, Color4 shadows, Double blend) {
        this.blend = blend;
        this.brights = brights;
        this.darktones = darktones;
        this.highlights = highlights;
        this.midtones = midtones;
        this.shadows = shadows;
        this.tones = tones;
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
     * Builder for {@link CreateMultiToneTintOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Color4 brights;
        private Color4 darktones;
        private Color4 highlights;
        private Color4 midtones;
        private Color4 shadows;
        private Long tones;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Brights.
         */
        public Builder brights(Color4 value) {
            this.brights = value;
            return this;
        }

        /**
         * Darktones.
         */
        public Builder darktones(Color4 value) {
            this.darktones = value;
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
         * Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
         */
        public Builder tones(Long value) {
            this.tones = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMultiToneTintOptions build() {
            return new CreateMultiToneTintOptions(this);
        }
    }
}
