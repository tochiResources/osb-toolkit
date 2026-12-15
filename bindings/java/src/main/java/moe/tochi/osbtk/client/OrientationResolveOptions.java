package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import java.util.List;

/**
 * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
 */
public final class OrientationResolveOptions {
    /**
     * The projected sprite context.
     */
    public final ProjectionContextInput context;
    /**
     * The orientation algorithm.
     */
    public final SpriteOrientationInput orientation;

    private OrientationResolveOptions(Builder builder) {
        this.context = builder.context;
        this.orientation = builder.orientation;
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
        private ProjectionContextInput context;
        private SpriteOrientationInput orientation;

        /**
         * The projected sprite context.
         */
        public Builder context(ProjectionContextInput value) {
            this.context = value;
            return this;
        }

        /**
         * The orientation algorithm.
         */
        public Builder orientation(SpriteOrientationInput value) {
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
