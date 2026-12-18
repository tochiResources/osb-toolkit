package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Create an animation sprite.
 */
public final class CreateAnimationOptions {
    /**
     * Delay between frames, in milliseconds.
     */
    public final Double frameDelay;
    /**
     * The number of frames.
     */
    public final Integer frames;
    /**
     * The target layer name.
     */
    public final String layer;
    /**
     * How the animation loops.
     */
    public final OsbLoopType loopType;
    /**
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The texture path (relative to the mapset).
     */
    public final String path;
    /**
     * The initial position.
     */
    public final Vector2 position;

    private CreateAnimationOptions(Builder builder) {
        this.frameDelay = builder.frameDelay;
        this.frames = builder.frames;
        this.layer = builder.layer;
        this.loopType = builder.loopType;
        this.origin = builder.origin;
        this.path = builder.path;
        this.position = builder.position;
    }

    /**
     * Creates options for `CreateAnimationOptions` with positional values.
     */
    public CreateAnimationOptions(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(frames, "frames");
        java.util.Objects.requireNonNull(frameDelay, "frameDelay");
        java.util.Objects.requireNonNull(loopType, "loopType");
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(position, "position");
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.layer = null;
        this.loopType = loopType;
        this.origin = origin;
        this.path = path;
        this.position = position;
    }

    /**
     * Creates options for `CreateAnimationOptions` with positional values.
     */
    public CreateAnimationOptions(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position, String layer) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(frames, "frames");
        java.util.Objects.requireNonNull(frameDelay, "frameDelay");
        java.util.Objects.requireNonNull(loopType, "loopType");
        java.util.Objects.requireNonNull(origin, "origin");
        java.util.Objects.requireNonNull(position, "position");
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.layer = layer;
        this.loopType = loopType;
        this.origin = origin;
        this.path = path;
        this.position = position;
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
     * Builder for {@link CreateAnimationOptions}.
     */
    public static final class Builder {
        private Double frameDelay;
        private Integer frames;
        private String layer;
        private OsbLoopType loopType;
        private OsbOrigin origin;
        private String path;
        private Vector2 position;

        /**
         * Delay between frames, in milliseconds.
         */
        public Builder frameDelay(Double value) {
            this.frameDelay = value;
            return this;
        }

        /**
         * The number of frames.
         */
        public Builder frames(Integer value) {
            this.frames = value;
            return this;
        }

        /**
         * The target layer name.
         */
        public Builder layer(String value) {
            this.layer = value;
            return this;
        }

        /**
         * How the animation loops.
         */
        public Builder loopType(OsbLoopType value) {
            this.loopType = value;
            return this;
        }

        /**
         * The sprite anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The texture path (relative to the mapset).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * The initial position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAnimationOptions build() {
            java.util.Objects.requireNonNull(frameDelay, "frameDelay");
            java.util.Objects.requireNonNull(frames, "frames");
            java.util.Objects.requireNonNull(loopType, "loopType");
            java.util.Objects.requireNonNull(origin, "origin");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(position, "position");
            return new CreateAnimationOptions(this);
        }
    }
}
