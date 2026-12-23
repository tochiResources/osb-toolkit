package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Point Control` Expression Controls effect.
 */
public final class CreatePointControlOptions {
    /**
     * Point.
     */
    public final Vector2 point;

    private CreatePointControlOptions(Builder builder) {
        this.point = builder.point;
    }

    /**
     * Creates options for `CreatePointControlOptions` with positional values.
     */
    public CreatePointControlOptions() {
        this.point = null;
    }

    /**
     * Creates options for `CreatePointControlOptions` with positional values.
     */
    public CreatePointControlOptions(Vector2 point) {
        this.point = point;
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
     * Builder for {@link CreatePointControlOptions}.
     */
    public static final class Builder {
        private Vector2 point;

        /**
         * Point.
         */
        public Builder point(Vector2 value) {
            this.point = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePointControlOptions build() {
            return new CreatePointControlOptions(this);
        }
    }
}
