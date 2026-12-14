package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import java.util.List;

/**
 * An `Orientation.resolve` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ProjectionContextInput context;
        private SpriteOrientationInput orientation;

        public Builder context(ProjectionContextInput value) {
            this.context = value;
            return this;
        }

        public Builder orientation(SpriteOrientationInput value) {
            this.orientation = value;
            return this;
        }

        public OrientationResolveOptions build() {
            java.util.Objects.requireNonNull(context, "context");
            java.util.Objects.requireNonNull(orientation, "orientation");
            return new OrientationResolveOptions(this);
        }
    }
}
