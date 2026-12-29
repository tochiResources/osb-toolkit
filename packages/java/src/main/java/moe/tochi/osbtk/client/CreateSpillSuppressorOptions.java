package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Spill Suppressor` Obsolete effect.
 */
public final class CreateSpillSuppressorOptions {
    /**
     * Color Accuracy (0: Faster, 1: Better).
     */
    public final Long colorAccuracy;
    /**
     * Color To Suppress.
     */
    public final Color4 colorToSuppress;
    /**
     * Suppression [range 0..200].
     */
    public final Double suppression;

    private CreateSpillSuppressorOptions(Builder builder) {
        this.colorAccuracy = builder.colorAccuracy;
        this.colorToSuppress = builder.colorToSuppress;
        this.suppression = builder.suppression;
    }

    /**
     * Creates options for `CreateSpillSuppressorOptions` with positional values.
     */
    public CreateSpillSuppressorOptions() {
        this.colorAccuracy = null;
        this.colorToSuppress = null;
        this.suppression = null;
    }

    /**
     * Creates options for `CreateSpillSuppressorOptions` with positional values.
     */
    public CreateSpillSuppressorOptions(Color4 colorToSuppress) {
        this.colorAccuracy = null;
        this.colorToSuppress = colorToSuppress;
        this.suppression = null;
    }

    /**
     * Creates options for `CreateSpillSuppressorOptions` with positional values.
     */
    public CreateSpillSuppressorOptions(Color4 colorToSuppress, Long colorAccuracy) {
        this.colorAccuracy = colorAccuracy;
        this.colorToSuppress = colorToSuppress;
        this.suppression = null;
    }

    /**
     * Creates options for `CreateSpillSuppressorOptions` with positional values.
     */
    public CreateSpillSuppressorOptions(Color4 colorToSuppress, Long colorAccuracy, Double suppression) {
        this.colorAccuracy = colorAccuracy;
        this.colorToSuppress = colorToSuppress;
        this.suppression = suppression;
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
     * Builder for {@link CreateSpillSuppressorOptions}.
     */
    public static final class Builder {
        private Long colorAccuracy;
        private Color4 colorToSuppress;
        private Double suppression;

        /**
         * Color Accuracy (0: Faster, 1: Better).
         */
        public Builder colorAccuracy(Long value) {
            this.colorAccuracy = value;
            return this;
        }

        /**
         * Color To Suppress.
         */
        public Builder colorToSuppress(Color4 value) {
            this.colorToSuppress = value;
            return this;
        }

        /**
         * Suppression [range 0..200].
         */
        public Builder suppression(Double value) {
            this.suppression = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSpillSuppressorOptions build() {
            return new CreateSpillSuppressorOptions(this);
        }
    }
}
