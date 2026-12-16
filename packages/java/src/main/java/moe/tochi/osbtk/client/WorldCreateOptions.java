package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.DimensionKind;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Keyframe4;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.TransformTimeline3d;
import moe.tochi.osbtk.model.WorldSpace;
import java.util.List;

/**
 * Wire request for `World.create` / `Generator.createWorld` with its payload fields.
 */
public final class WorldCreateOptions {
    /**
     * Top-level nodes hosted by the world; they inherit the world node transform.
     */
    public final List<Node3d> children;
    /**
     * World-root tint keyframes applied to elements in the world.
     */
    public final List<Keyframe4> color;
    /**
     * Optionally create an initial empty scene of this dimension in the world.
     */
    public final DimensionKind kind;
    /**
     * An optional label for the world.
     */
    public final String name;
    /**
     * World-root opacity keyframes applied to elements in the world.
     */
    public final List<Keyframe1> opacity;
    /**
     * World-root pivot keyframes applied to elements in the world.
     */
    public final List<Keyframe3> pivot;
    /**
     * World-root position keyframes applied to elements in the world.
     */
    public final List<Keyframe3> position;
    /**
     * World-root Euler rotation keyframes in radians applied to elements in the world.
     */
    public final List<Keyframe3> rotation;
    /**
     * World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     */
    public final List<Keyframe4> rotationQuaternion;
    /**
     * World-root X-axis rotation keyframes applied to elements in the world.
     */
    public final List<Keyframe1> rotationX;
    /**
     * World-root Y-axis rotation keyframes applied to elements in the world.
     */
    public final List<Keyframe1> rotationY;
    /**
     * World-root Z-axis rotation keyframes applied to elements in the world.
     */
    public final List<Keyframe1> rotationZ;
    /**
     * World-root scale keyframes applied to elements in the world.
     */
    public final List<Keyframe3> scale;
    /**
     * The world space configuration.
     */
    public final WorldSpace space;
    /**
     * The world node's per-field transform timeline applied to elements in the world.
     */
    public final TransformTimeline3d timeline;
    /**
     * World-root depth-offset keyframes applied to elements in the world.
     */
    public final List<Keyframe1> zDepth;

    private WorldCreateOptions(Builder builder) {
        this.children = builder.children;
        this.color = builder.color;
        this.kind = builder.kind;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.pivot = builder.pivot;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.rotationQuaternion = builder.rotationQuaternion;
        this.rotationX = builder.rotationX;
        this.rotationY = builder.rotationY;
        this.rotationZ = builder.rotationZ;
        this.scale = builder.scale;
        this.space = builder.space;
        this.timeline = builder.timeline;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions() {
        this.children = null;
        this.color = null;
        this.kind = null;
        this.name = null;
        this.opacity = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children) {
        this.children = children;
        this.color = null;
        this.kind = null;
        this.name = null;
        this.opacity = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color) {
        this.children = children;
        this.color = color;
        this.kind = null;
        this.name = null;
        this.opacity = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = null;
        this.opacity = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = null;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = null;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = null;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = null;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.space = null;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.space = space;
        this.timeline = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space, TransformTimeline3d timeline) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.space = space;
        this.timeline = timeline;
        this.zDepth = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe4> rotationQuaternion, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space, TransformTimeline3d timeline, List<Keyframe1> zDepth) {
        this.children = children;
        this.color = color;
        this.kind = kind;
        this.name = name;
        this.opacity = opacity;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationQuaternion = rotationQuaternion;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.space = space;
        this.timeline = timeline;
        this.zDepth = zDepth;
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
     * Builder for {@link WorldCreateOptions}.
     */
    public static final class Builder {
        private List<Node3d> children;
        private List<Keyframe4> color;
        private DimensionKind kind;
        private String name;
        private List<Keyframe1> opacity;
        private List<Keyframe3> pivot;
        private List<Keyframe3> position;
        private List<Keyframe3> rotation;
        private List<Keyframe4> rotationQuaternion;
        private List<Keyframe1> rotationX;
        private List<Keyframe1> rotationY;
        private List<Keyframe1> rotationZ;
        private List<Keyframe3> scale;
        private WorldSpace space;
        private TransformTimeline3d timeline;
        private List<Keyframe1> zDepth;

        /**
         * Top-level nodes hosted by the world; they inherit the world node transform.
         */
        public Builder children(List<Node3d> value) {
            this.children = value;
            return this;
        }

        /**
         * World-root tint keyframes applied to elements in the world.
         */
        public Builder color(List<Keyframe4> value) {
            this.color = value;
            return this;
        }

        /**
         * Optionally create an initial empty scene of this dimension in the world.
         */
        public Builder kind(DimensionKind value) {
            this.kind = value;
            return this;
        }

        /**
         * An optional label for the world.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * World-root opacity keyframes applied to elements in the world.
         */
        public Builder opacity(List<Keyframe1> value) {
            this.opacity = value;
            return this;
        }

        /**
         * World-root pivot keyframes applied to elements in the world.
         */
        public Builder pivot(List<Keyframe3> value) {
            this.pivot = value;
            return this;
        }

        /**
         * World-root position keyframes applied to elements in the world.
         */
        public Builder position(List<Keyframe3> value) {
            this.position = value;
            return this;
        }

        /**
         * World-root Euler rotation keyframes in radians applied to elements in the world.
         */
        public Builder rotation(List<Keyframe3> value) {
            this.rotation = value;
            return this;
        }

        /**
         * World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
         */
        public Builder rotationQuaternion(List<Keyframe4> value) {
            this.rotationQuaternion = value;
            return this;
        }

        /**
         * World-root X-axis rotation keyframes applied to elements in the world.
         */
        public Builder rotationX(List<Keyframe1> value) {
            this.rotationX = value;
            return this;
        }

        /**
         * World-root Y-axis rotation keyframes applied to elements in the world.
         */
        public Builder rotationY(List<Keyframe1> value) {
            this.rotationY = value;
            return this;
        }

        /**
         * World-root Z-axis rotation keyframes applied to elements in the world.
         */
        public Builder rotationZ(List<Keyframe1> value) {
            this.rotationZ = value;
            return this;
        }

        /**
         * World-root scale keyframes applied to elements in the world.
         */
        public Builder scale(List<Keyframe3> value) {
            this.scale = value;
            return this;
        }

        /**
         * The world space configuration.
         */
        public Builder space(WorldSpace value) {
            this.space = value;
            return this;
        }

        /**
         * The world node's per-field transform timeline applied to elements in the world.
         */
        public Builder timeline(TransformTimeline3d value) {
            this.timeline = value;
            return this;
        }

        /**
         * World-root depth-offset keyframes applied to elements in the world.
         */
        public Builder zDepth(List<Keyframe1> value) {
            this.zDepth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldCreateOptions build() {
            return new WorldCreateOptions(this);
        }
    }
}
