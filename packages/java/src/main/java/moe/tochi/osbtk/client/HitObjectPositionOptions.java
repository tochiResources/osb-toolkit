package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.HitObject;
import java.util.List;
import java.util.Map;

/**
 * A position query against one hit object.
 */
public final class HitObjectPositionOptions {
    /**
     * The hit object to sample (only this object is sent, not its beatmap).
     */
    public final HitObject hitObject;
    /**
     * The query time in milliseconds.
     */
    public final Double time;

    private HitObjectPositionOptions(Builder builder) {
        this.hitObject = builder.hitObject;
        this.time = builder.time;
    }

    /**
     * Creates options for `HitObjectPositionOptions` with positional values.
     */
    public HitObjectPositionOptions(HitObject hitObject, Double time) {
        java.util.Objects.requireNonNull(hitObject, "hitObject");
        java.util.Objects.requireNonNull(time, "time");
        this.hitObject = hitObject;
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
     * Builder for {@link HitObjectPositionOptions}.
     */
    public static final class Builder {
        private HitObject hitObject;
        private Double time;

        /**
         * The hit object to sample (only this object is sent, not its beatmap).
         */
        public Builder hitObject(HitObject value) {
            this.hitObject = value;
            return this;
        }

        /**
         * The query time in milliseconds.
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
        public HitObjectPositionOptions build() {
            java.util.Objects.requireNonNull(hitObject, "hitObject");
            java.util.Objects.requireNonNull(time, "time");
            return new HitObjectPositionOptions(this);
        }
    }
}
