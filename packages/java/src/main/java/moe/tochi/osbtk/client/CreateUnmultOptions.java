package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Unmult` Keying effect.
 */
public final class CreateUnmultOptions {
    /**
     * Background Color (0: Black, 1: White).
     */
    public final Long backgroundColor;
    /**
     * Black Level [range 0..100].
     */
    public final Double blackLevel;
    /**
     * Clip HDR Results.
     */
    public final Boolean clipHdrResults;
    /**
     * Remove Color Matting.
     */
    public final Boolean removeColorMatting;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
    /**
     * White Level [range 0..100].
     */
    public final Double whiteLevel;

    private CreateUnmultOptions(Builder builder) {
        this.backgroundColor = builder.backgroundColor;
        this.blackLevel = builder.blackLevel;
        this.clipHdrResults = builder.clipHdrResults;
        this.removeColorMatting = builder.removeColorMatting;
        this.softness = builder.softness;
        this.whiteLevel = builder.whiteLevel;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions() {
        this.backgroundColor = null;
        this.blackLevel = null;
        this.clipHdrResults = null;
        this.removeColorMatting = null;
        this.softness = null;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = null;
        this.clipHdrResults = null;
        this.removeColorMatting = null;
        this.softness = null;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor, Double blackLevel) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = blackLevel;
        this.clipHdrResults = null;
        this.removeColorMatting = null;
        this.softness = null;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor, Double blackLevel, Double whiteLevel) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = blackLevel;
        this.clipHdrResults = null;
        this.removeColorMatting = null;
        this.softness = null;
        this.whiteLevel = whiteLevel;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor, Double blackLevel, Double whiteLevel, Double softness) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = blackLevel;
        this.clipHdrResults = null;
        this.removeColorMatting = null;
        this.softness = softness;
        this.whiteLevel = whiteLevel;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor, Double blackLevel, Double whiteLevel, Double softness, Boolean removeColorMatting) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = blackLevel;
        this.clipHdrResults = null;
        this.removeColorMatting = removeColorMatting;
        this.softness = softness;
        this.whiteLevel = whiteLevel;
    }

    /**
     * Creates options for `CreateUnmultOptions` with positional values.
     */
    public CreateUnmultOptions(Long backgroundColor, Double blackLevel, Double whiteLevel, Double softness, Boolean removeColorMatting, Boolean clipHdrResults) {
        this.backgroundColor = backgroundColor;
        this.blackLevel = blackLevel;
        this.clipHdrResults = clipHdrResults;
        this.removeColorMatting = removeColorMatting;
        this.softness = softness;
        this.whiteLevel = whiteLevel;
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
     * Builder for {@link CreateUnmultOptions}.
     */
    public static final class Builder {
        private Long backgroundColor;
        private Double blackLevel;
        private Boolean clipHdrResults;
        private Boolean removeColorMatting;
        private Double softness;
        private Double whiteLevel;

        /**
         * Background Color (0: Black, 1: White).
         */
        public Builder backgroundColor(Long value) {
            this.backgroundColor = value;
            return this;
        }

        /**
         * Black Level [range 0..100].
         */
        public Builder blackLevel(Double value) {
            this.blackLevel = value;
            return this;
        }

        /**
         * Clip HDR Results.
         */
        public Builder clipHdrResults(Boolean value) {
            this.clipHdrResults = value;
            return this;
        }

        /**
         * Remove Color Matting.
         */
        public Builder removeColorMatting(Boolean value) {
            this.removeColorMatting = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * White Level [range 0..100].
         */
        public Builder whiteLevel(Double value) {
            this.whiteLevel = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateUnmultOptions build() {
            return new CreateUnmultOptions(this);
        }
    }
}
