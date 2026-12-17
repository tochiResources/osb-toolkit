package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.SpriteOrientation;
import java.util.List;
import java.util.Map;

/**
 * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
 */
public final class OrientationResolveOptions {
    /**
     * The projected sprite context.
     */
    public final ProjectionContext context;
    /**
     * The orientation algorithm.
     */
    public final SpriteOrientation orientation;

    private OrientationResolveOptions(Builder builder) {
        this.context = builder.context;
        this.orientation = builder.orientation;
    }

    /**
     * Creates options for `OrientationResolveOptions` with positional values.
     */
    public OrientationResolveOptions(ProjectionContext context, SpriteOrientation orientation) {
        java.util.Objects.requireNonNull(context, "context");
        java.util.Objects.requireNonNull(orientation, "orientation");
        this.context = context;
        this.orientation = orientation;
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
     * Builder for {@link OrientationResolveOptions}.
     */
    public static final class Builder {
        private ProjectionContext context;
        private SpriteOrientation orientation;

        /**
         * The projected sprite context.
         */
        public Builder context(ProjectionContext value) {
            this.context = value;
            return this;
        }

        /**
         * The orientation algorithm.
         */
        public Builder orientation(SpriteOrientation value) {
            this.orientation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OrientationResolveOptions build() {
            java.util.Objects.requireNonNull(context, "context");
            java.util.Objects.requireNonNull(orientation, "orientation");
            return new OrientationResolveOptions(this);
        }
    }
}
