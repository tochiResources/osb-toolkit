package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Mesh Warp` Distort effect.
 */
public final class CreateMeshWarpOptions {
    /**
     * Columns [range 1..31].
     */
    public final Double columns;
    /**
     * Quality [range 1..10].
     */
    public final Double quality;
    /**
     * Rows [range 1..31].
     */
    public final Double rows;

    private CreateMeshWarpOptions(Builder builder) {
        this.columns = builder.columns;
        this.quality = builder.quality;
        this.rows = builder.rows;
    }

    /**
     * Creates options for `CreateMeshWarpOptions` with positional values.
     */
    public CreateMeshWarpOptions() {
        this.columns = null;
        this.quality = null;
        this.rows = null;
    }

    /**
     * Creates options for `CreateMeshWarpOptions` with positional values.
     */
    public CreateMeshWarpOptions(Double rows) {
        this.columns = null;
        this.quality = null;
        this.rows = rows;
    }

    /**
     * Creates options for `CreateMeshWarpOptions` with positional values.
     */
    public CreateMeshWarpOptions(Double rows, Double columns) {
        this.columns = columns;
        this.quality = null;
        this.rows = rows;
    }

    /**
     * Creates options for `CreateMeshWarpOptions` with positional values.
     */
    public CreateMeshWarpOptions(Double rows, Double columns, Double quality) {
        this.columns = columns;
        this.quality = quality;
        this.rows = rows;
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
     * Builder for {@link CreateMeshWarpOptions}.
     */
    public static final class Builder {
        private Double columns;
        private Double quality;
        private Double rows;

        /**
         * Columns [range 1..31].
         */
        public Builder columns(Double value) {
            this.columns = value;
            return this;
        }

        /**
         * Quality [range 1..10].
         */
        public Builder quality(Double value) {
            this.quality = value;
            return this;
        }

        /**
         * Rows [range 1..31].
         */
        public Builder rows(Double value) {
            this.rows = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMeshWarpOptions build() {
            return new CreateMeshWarpOptions(this);
        }
    }
}
