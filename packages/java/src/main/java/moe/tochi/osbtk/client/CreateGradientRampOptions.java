package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gradient Ramp` Generate effect.
 */
public final class CreateGradientRampOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * End of Ramp.
     */
    public final Vector2 end;
    /**
     * End Color.
     */
    public final Color4 endColor;
    /**
     * Ramp Scatter [range 0..512].
     */
    public final Double scatter;
    /**
     * Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
     */
    public final Long shape;
    /**
     * Start of Ramp.
     */
    public final Vector2 start;
    /**
     * Start Color.
     */
    public final Color4 startColor;

    private CreateGradientRampOptions(Builder builder) {
        this.blend = builder.blend;
        this.end = builder.end;
        this.endColor = builder.endColor;
        this.scatter = builder.scatter;
        this.shape = builder.shape;
        this.start = builder.start;
        this.startColor = builder.startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions() {
        this.blend = null;
        this.end = null;
        this.endColor = null;
        this.scatter = null;
        this.shape = null;
        this.start = null;
        this.startColor = null;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start) {
        this.blend = null;
        this.end = null;
        this.endColor = null;
        this.scatter = null;
        this.shape = null;
        this.start = start;
        this.startColor = null;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor) {
        this.blend = null;
        this.end = null;
        this.endColor = null;
        this.scatter = null;
        this.shape = null;
        this.start = start;
        this.startColor = startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor, Vector2 end) {
        this.blend = null;
        this.end = end;
        this.endColor = null;
        this.scatter = null;
        this.shape = null;
        this.start = start;
        this.startColor = startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor, Vector2 end, Color4 endColor) {
        this.blend = null;
        this.end = end;
        this.endColor = endColor;
        this.scatter = null;
        this.shape = null;
        this.start = start;
        this.startColor = startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor, Vector2 end, Color4 endColor, Long shape) {
        this.blend = null;
        this.end = end;
        this.endColor = endColor;
        this.scatter = null;
        this.shape = shape;
        this.start = start;
        this.startColor = startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor, Vector2 end, Color4 endColor, Long shape, Double scatter) {
        this.blend = null;
        this.end = end;
        this.endColor = endColor;
        this.scatter = scatter;
        this.shape = shape;
        this.start = start;
        this.startColor = startColor;
    }

    /**
     * Creates options for `CreateGradientRampOptions` with positional values.
     */
    public CreateGradientRampOptions(Vector2 start, Color4 startColor, Vector2 end, Color4 endColor, Long shape, Double scatter, Double blend) {
        this.blend = blend;
        this.end = end;
        this.endColor = endColor;
        this.scatter = scatter;
        this.shape = shape;
        this.start = start;
        this.startColor = startColor;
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
     * Builder for {@link CreateGradientRampOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Vector2 end;
        private Color4 endColor;
        private Double scatter;
        private Long shape;
        private Vector2 start;
        private Color4 startColor;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * End of Ramp.
         */
        public Builder end(Vector2 value) {
            this.end = value;
            return this;
        }

        /**
         * End Color.
         */
        public Builder endColor(Color4 value) {
            this.endColor = value;
            return this;
        }

        /**
         * Ramp Scatter [range 0..512].
         */
        public Builder scatter(Double value) {
            this.scatter = value;
            return this;
        }

        /**
         * Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Start of Ramp.
         */
        public Builder start(Vector2 value) {
            this.start = value;
            return this;
        }

        /**
         * Start Color.
         */
        public Builder startColor(Color4 value) {
            this.startColor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGradientRampOptions build() {
            return new CreateGradientRampOptions(this);
        }
    }
}
