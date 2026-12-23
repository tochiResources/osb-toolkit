package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Motion Tile` Stylize effect.
 */
public final class CreateMotionTileOptions {
    /**
     * Horizontal Phase Shift.
     */
    public final Boolean horizontalPhaseShift;
    /**
     * Mirror Edges.
     */
    public final Boolean mirrorEdges;
    /**
     * Output Height [range 1..1000].
     */
    public final Double outputHeight;
    /**
     * Output Width [range 1..1000].
     */
    public final Double outputWidth;
    /**
     * Phase.
     */
    public final Double phase;
    /**
     * Tile Center.
     */
    public final Vector2 tileCenter;
    /**
     * Tile Height [range 1..1000].
     */
    public final Double tileHeight;
    /**
     * Tile Width [range 1..1000].
     */
    public final Double tileWidth;

    private CreateMotionTileOptions(Builder builder) {
        this.horizontalPhaseShift = builder.horizontalPhaseShift;
        this.mirrorEdges = builder.mirrorEdges;
        this.outputHeight = builder.outputHeight;
        this.outputWidth = builder.outputWidth;
        this.phase = builder.phase;
        this.tileCenter = builder.tileCenter;
        this.tileHeight = builder.tileHeight;
        this.tileWidth = builder.tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions() {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = null;
        this.outputWidth = null;
        this.phase = null;
        this.tileCenter = null;
        this.tileHeight = null;
        this.tileWidth = null;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = null;
        this.outputWidth = null;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = null;
        this.tileWidth = null;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = null;
        this.outputWidth = null;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = null;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = null;
        this.outputWidth = null;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = null;
        this.outputWidth = outputWidth;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth, Double outputHeight) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = null;
        this.outputHeight = outputHeight;
        this.outputWidth = outputWidth;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth, Double outputHeight, Boolean mirrorEdges) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = mirrorEdges;
        this.outputHeight = outputHeight;
        this.outputWidth = outputWidth;
        this.phase = null;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth, Double outputHeight, Boolean mirrorEdges, Double phase) {
        this.horizontalPhaseShift = null;
        this.mirrorEdges = mirrorEdges;
        this.outputHeight = outputHeight;
        this.outputWidth = outputWidth;
        this.phase = phase;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
    }

    /**
     * Creates options for `CreateMotionTileOptions` with positional values.
     */
    public CreateMotionTileOptions(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth, Double outputHeight, Boolean mirrorEdges, Double phase, Boolean horizontalPhaseShift) {
        this.horizontalPhaseShift = horizontalPhaseShift;
        this.mirrorEdges = mirrorEdges;
        this.outputHeight = outputHeight;
        this.outputWidth = outputWidth;
        this.phase = phase;
        this.tileCenter = tileCenter;
        this.tileHeight = tileHeight;
        this.tileWidth = tileWidth;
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
     * Builder for {@link CreateMotionTileOptions}.
     */
    public static final class Builder {
        private Boolean horizontalPhaseShift;
        private Boolean mirrorEdges;
        private Double outputHeight;
        private Double outputWidth;
        private Double phase;
        private Vector2 tileCenter;
        private Double tileHeight;
        private Double tileWidth;

        /**
         * Horizontal Phase Shift.
         */
        public Builder horizontalPhaseShift(Boolean value) {
            this.horizontalPhaseShift = value;
            return this;
        }

        /**
         * Mirror Edges.
         */
        public Builder mirrorEdges(Boolean value) {
            this.mirrorEdges = value;
            return this;
        }

        /**
         * Output Height [range 1..1000].
         */
        public Builder outputHeight(Double value) {
            this.outputHeight = value;
            return this;
        }

        /**
         * Output Width [range 1..1000].
         */
        public Builder outputWidth(Double value) {
            this.outputWidth = value;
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
         * Tile Center.
         */
        public Builder tileCenter(Vector2 value) {
            this.tileCenter = value;
            return this;
        }

        /**
         * Tile Height [range 1..1000].
         */
        public Builder tileHeight(Double value) {
            this.tileHeight = value;
            return this;
        }

        /**
         * Tile Width [range 1..1000].
         */
        public Builder tileWidth(Double value) {
            this.tileWidth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMotionTileOptions build() {
            return new CreateMotionTileOptions(this);
        }
    }
}
