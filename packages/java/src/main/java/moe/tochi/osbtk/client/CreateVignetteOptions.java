package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Vignette` Stylize effect.
 */
public final class CreateVignetteOptions {
    /**
     * Amount [range -100..100].
     */
    public final Double amount;
    /**
     * Angle of View [range 0..179].
     */
    public final Double angleOfView;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Pin Highlights [range 0..100].
     */
    public final Double pinHighlights;

    private CreateVignetteOptions(Builder builder) {
        this.amount = builder.amount;
        this.angleOfView = builder.angleOfView;
        this.center = builder.center;
        this.pinHighlights = builder.pinHighlights;
    }

    /**
     * Creates options for `CreateVignetteOptions` with positional values.
     */
    public CreateVignetteOptions() {
        this.amount = null;
        this.angleOfView = null;
        this.center = null;
        this.pinHighlights = null;
    }

    /**
     * Creates options for `CreateVignetteOptions` with positional values.
     */
    public CreateVignetteOptions(Double amount) {
        this.amount = amount;
        this.angleOfView = null;
        this.center = null;
        this.pinHighlights = null;
    }

    /**
     * Creates options for `CreateVignetteOptions` with positional values.
     */
    public CreateVignetteOptions(Double amount, Double angleOfView) {
        this.amount = amount;
        this.angleOfView = angleOfView;
        this.center = null;
        this.pinHighlights = null;
    }

    /**
     * Creates options for `CreateVignetteOptions` with positional values.
     */
    public CreateVignetteOptions(Double amount, Double angleOfView, Vector2 center) {
        this.amount = amount;
        this.angleOfView = angleOfView;
        this.center = center;
        this.pinHighlights = null;
    }

    /**
     * Creates options for `CreateVignetteOptions` with positional values.
     */
    public CreateVignetteOptions(Double amount, Double angleOfView, Vector2 center, Double pinHighlights) {
        this.amount = amount;
        this.angleOfView = angleOfView;
        this.center = center;
        this.pinHighlights = pinHighlights;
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
     * Builder for {@link CreateVignetteOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Double angleOfView;
        private Vector2 center;
        private Double pinHighlights;

        /**
         * Amount [range -100..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Angle of View [range 0..179].
         */
        public Builder angleOfView(Double value) {
            this.angleOfView = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Pin Highlights [range 0..100].
         */
        public Builder pinHighlights(Double value) {
            this.pinHighlights = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVignetteOptions build() {
            return new CreateVignetteOptions(this);
        }
    }
}
