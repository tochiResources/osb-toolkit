package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A position query against a beatmap's hit objects.
 */
public final class HitObjectPositionOptions {
    /**
     * The zero-based index in the beatmap's hit-object list.
     */
    public final Integer index;
    /**
     * The query time in milliseconds.
     */
    public final Double time;

    private HitObjectPositionOptions(Builder builder) {
        this.index = builder.index;
        this.time = builder.time;
    }

    /**
     * Creates options for `HitObjectPositionOptions` with positional values.
     */
    public HitObjectPositionOptions(Integer index, Double time) {
        java.util.Objects.requireNonNull(index, "index");
        java.util.Objects.requireNonNull(time, "time");
        this.index = index;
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
        private Integer index;
        private Double time;

        /**
         * The zero-based index in the beatmap's hit-object list.
         */
        public Builder index(Integer value) {
            this.index = value;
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
            java.util.Objects.requireNonNull(index, "index");
            java.util.Objects.requireNonNull(time, "time");
            return new HitObjectPositionOptions(this);
        }
    }
}
