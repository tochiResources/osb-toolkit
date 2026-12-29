package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Page Curl` Distort effect.
 */
public final class CreatePageCurlOptions {
    /**
     * Back Page.
     */
    public final Integer backPage;
    /**
     * Back Opacity [range 0..100].
     */
    public final Double backPageOpacity;
    /**
     * Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
     */
    public final Long controls;
    /**
     * Fold Direction.
     */
    public final Double foldDirection;
    /**
     * Fold Position.
     */
    public final Vector2 foldPosition;
    /**
     * Fold Radius [range 0..1000].
     */
    public final Double foldRadius;
    /**
     * Light Direction.
     */
    public final Double lightDirection;
    /**
     * Paper Color.
     */
    public final Color4 paperColor;
    /**
     * Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
     */
    public final Long render;

    private CreatePageCurlOptions(Builder builder) {
        this.backPage = builder.backPage;
        this.backPageOpacity = builder.backPageOpacity;
        this.controls = builder.controls;
        this.foldDirection = builder.foldDirection;
        this.foldPosition = builder.foldPosition;
        this.foldRadius = builder.foldRadius;
        this.lightDirection = builder.lightDirection;
        this.paperColor = builder.paperColor;
        this.render = builder.render;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions() {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = null;
        this.foldDirection = null;
        this.foldPosition = null;
        this.foldRadius = null;
        this.lightDirection = null;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = null;
        this.foldPosition = null;
        this.foldRadius = null;
        this.lightDirection = null;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = null;
        this.foldPosition = foldPosition;
        this.foldRadius = null;
        this.lightDirection = null;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = null;
        this.lightDirection = null;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = null;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = lightDirection;
        this.paperColor = null;
        this.render = null;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection, Long render) {
        this.backPage = null;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = lightDirection;
        this.paperColor = null;
        this.render = render;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection, Long render, Integer backPage) {
        this.backPage = backPage;
        this.backPageOpacity = null;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = lightDirection;
        this.paperColor = null;
        this.render = render;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection, Long render, Integer backPage, Double backPageOpacity) {
        this.backPage = backPage;
        this.backPageOpacity = backPageOpacity;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = lightDirection;
        this.paperColor = null;
        this.render = render;
    }

    /**
     * Creates options for `CreatePageCurlOptions` with positional values.
     */
    public CreatePageCurlOptions(Long controls, Vector2 foldPosition, Double foldDirection, Double foldRadius, Double lightDirection, Long render, Integer backPage, Double backPageOpacity, Color4 paperColor) {
        this.backPage = backPage;
        this.backPageOpacity = backPageOpacity;
        this.controls = controls;
        this.foldDirection = foldDirection;
        this.foldPosition = foldPosition;
        this.foldRadius = foldRadius;
        this.lightDirection = lightDirection;
        this.paperColor = paperColor;
        this.render = render;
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
     * Builder for {@link CreatePageCurlOptions}.
     */
    public static final class Builder {
        private Integer backPage;
        private Double backPageOpacity;
        private Long controls;
        private Double foldDirection;
        private Vector2 foldPosition;
        private Double foldRadius;
        private Double lightDirection;
        private Color4 paperColor;
        private Long render;

        /**
         * Back Page.
         */
        public Builder backPage(Integer value) {
            this.backPage = value;
            return this;
        }

        /**
         * Back Opacity [range 0..100].
         */
        public Builder backPageOpacity(Double value) {
            this.backPageOpacity = value;
            return this;
        }

        /**
         * Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
         */
        public Builder controls(Long value) {
            this.controls = value;
            return this;
        }

        /**
         * Fold Direction.
         */
        public Builder foldDirection(Double value) {
            this.foldDirection = value;
            return this;
        }

        /**
         * Fold Position.
         */
        public Builder foldPosition(Vector2 value) {
            this.foldPosition = value;
            return this;
        }

        /**
         * Fold Radius [range 0..1000].
         */
        public Builder foldRadius(Double value) {
            this.foldRadius = value;
            return this;
        }

        /**
         * Light Direction.
         */
        public Builder lightDirection(Double value) {
            this.lightDirection = value;
            return this;
        }

        /**
         * Paper Color.
         */
        public Builder paperColor(Color4 value) {
            this.paperColor = value;
            return this;
        }

        /**
         * Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePageCurlOptions build() {
            return new CreatePageCurlOptions(this);
        }
    }
}
