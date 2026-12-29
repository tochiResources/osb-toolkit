package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Wave Warp` Distort effect.
 */
public final class CreateWaveWarpOptions {
    /**
     * Antialiasing (Best Quality) (0: Low, 1: High).
     */
    public final Long antialiasing;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Wave Height [range -1000..1000].
     */
    public final Double height;
    /**
     * Phase.
     */
    public final Double phase;
    /**
     * Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
     */
    public final Long pinning;
    /**
     * Wave Speed [range -100..100].
     */
    public final Double speed;
    /**
     * Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
     */
    public final Long waveType;
    /**
     * Wave Width [range 1..10000].
     */
    public final Double width;

    private CreateWaveWarpOptions(Builder builder) {
        this.antialiasing = builder.antialiasing;
        this.direction = builder.direction;
        this.height = builder.height;
        this.phase = builder.phase;
        this.pinning = builder.pinning;
        this.speed = builder.speed;
        this.waveType = builder.waveType;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions() {
        this.antialiasing = null;
        this.direction = null;
        this.height = null;
        this.phase = null;
        this.pinning = null;
        this.speed = null;
        this.waveType = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType) {
        this.antialiasing = null;
        this.direction = null;
        this.height = null;
        this.phase = null;
        this.pinning = null;
        this.speed = null;
        this.waveType = waveType;
        this.width = null;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height) {
        this.antialiasing = null;
        this.direction = null;
        this.height = height;
        this.phase = null;
        this.pinning = null;
        this.speed = null;
        this.waveType = waveType;
        this.width = null;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width) {
        this.antialiasing = null;
        this.direction = null;
        this.height = height;
        this.phase = null;
        this.pinning = null;
        this.speed = null;
        this.waveType = waveType;
        this.width = width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width, Double direction) {
        this.antialiasing = null;
        this.direction = direction;
        this.height = height;
        this.phase = null;
        this.pinning = null;
        this.speed = null;
        this.waveType = waveType;
        this.width = width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width, Double direction, Double speed) {
        this.antialiasing = null;
        this.direction = direction;
        this.height = height;
        this.phase = null;
        this.pinning = null;
        this.speed = speed;
        this.waveType = waveType;
        this.width = width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width, Double direction, Double speed, Long pinning) {
        this.antialiasing = null;
        this.direction = direction;
        this.height = height;
        this.phase = null;
        this.pinning = pinning;
        this.speed = speed;
        this.waveType = waveType;
        this.width = width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width, Double direction, Double speed, Long pinning, Double phase) {
        this.antialiasing = null;
        this.direction = direction;
        this.height = height;
        this.phase = phase;
        this.pinning = pinning;
        this.speed = speed;
        this.waveType = waveType;
        this.width = width;
    }

    /**
     * Creates options for `CreateWaveWarpOptions` with positional values.
     */
    public CreateWaveWarpOptions(Long waveType, Double height, Double width, Double direction, Double speed, Long pinning, Double phase, Long antialiasing) {
        this.antialiasing = antialiasing;
        this.direction = direction;
        this.height = height;
        this.phase = phase;
        this.pinning = pinning;
        this.speed = speed;
        this.waveType = waveType;
        this.width = width;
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
     * Builder for {@link CreateWaveWarpOptions}.
     */
    public static final class Builder {
        private Long antialiasing;
        private Double direction;
        private Double height;
        private Double phase;
        private Long pinning;
        private Double speed;
        private Long waveType;
        private Double width;

        /**
         * Antialiasing (Best Quality) (0: Low, 1: High).
         */
        public Builder antialiasing(Long value) {
            this.antialiasing = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Wave Height [range -1000..1000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
         */
        public Builder pinning(Long value) {
            this.pinning = value;
            return this;
        }

        /**
         * Wave Speed [range -100..100].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
         */
        public Builder waveType(Long value) {
            this.waveType = value;
            return this;
        }

        /**
         * Wave Width [range 1..10000].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWaveWarpOptions build() {
            return new CreateWaveWarpOptions(this);
        }
    }
}
