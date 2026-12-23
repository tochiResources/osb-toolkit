package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Kaleidoscope` Stylize effect.
 */
public final class CreateKaleidoscopeOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Floating Center.
     */
    public final Boolean floatingCenter;
    /**
     * Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
     */
    public final Long mirroring;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Size [range 1..1000].
     */
    public final Double size;

    private CreateKaleidoscopeOptions(Builder builder) {
        this.center = builder.center;
        this.floatingCenter = builder.floatingCenter;
        this.mirroring = builder.mirroring;
        this.rotation = builder.rotation;
        this.size = builder.size;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions() {
        this.center = null;
        this.floatingCenter = null;
        this.mirroring = null;
        this.rotation = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions(Vector2 center) {
        this.center = center;
        this.floatingCenter = null;
        this.mirroring = null;
        this.rotation = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions(Vector2 center, Double size) {
        this.center = center;
        this.floatingCenter = null;
        this.mirroring = null;
        this.rotation = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions(Vector2 center, Double size, Long mirroring) {
        this.center = center;
        this.floatingCenter = null;
        this.mirroring = mirroring;
        this.rotation = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions(Vector2 center, Double size, Long mirroring, Double rotation) {
        this.center = center;
        this.floatingCenter = null;
        this.mirroring = mirroring;
        this.rotation = rotation;
        this.size = size;
    }

    /**
     * Creates options for `CreateKaleidoscopeOptions` with positional values.
     */
    public CreateKaleidoscopeOptions(Vector2 center, Double size, Long mirroring, Double rotation, Boolean floatingCenter) {
        this.center = center;
        this.floatingCenter = floatingCenter;
        this.mirroring = mirroring;
        this.rotation = rotation;
        this.size = size;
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
     * Builder for {@link CreateKaleidoscopeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Boolean floatingCenter;
        private Long mirroring;
        private Double rotation;
        private Double size;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Floating Center.
         */
        public Builder floatingCenter(Boolean value) {
            this.floatingCenter = value;
            return this;
        }

        /**
         * Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
         */
        public Builder mirroring(Long value) {
            this.mirroring = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Size [range 1..1000].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateKaleidoscopeOptions build() {
            return new CreateKaleidoscopeOptions(this);
        }
    }
}
