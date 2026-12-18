package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Set a 2D mesh's static configuration and geometry.
 */
public final class Mesh2dConfigureOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * The command split threshold for `.osb` export.
     */
    public final Double commandSplitThreshold;
    /**
     * Whether depth-of-field processing is disabled.
     */
    public final Boolean dofDisabled;
    /**
     * The active depth-of-field level.
     */
    public final Integer dofLevel;
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The mesh faces.
     */
    public final List<MeshFace> faces;
    /**
     * The in point (ms): sprites start exactly there, like an After Effects
     * layer. Children inherit it.
     */
    public final Double inPoint;
    /**
     * The osu! layer assignment.
     */
    public final OsbLayer layer;
    /**
     * Whether level-of-detail processing is disabled.
     */
    public final Boolean lodDisabled;
    /**
     * The active level-of-detail level.
     */
    public final Integer lodLevel;
    /**
     * Material name to sprite path.
     */
    public final Map<String, String> materials;
    /**
     * A label for debugging.
     */
    public final String name;
    /**
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The out point (ms): sprites end exactly there. Children inherit it.
     */
    public final Double outPoint;
    /**
     * The mesh point channels.
     */
    public final List<Channel2d> points;
    /**
     * The sprite texture path.
     */
    public final String texturePath;
    /**
     * The mesh vertices.
     */
    public final List<Vector2> vertices;

    private Mesh2dConfigureOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.exclude = builder.exclude;
        this.faces = builder.faces;
        this.inPoint = builder.inPoint;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.materials = builder.materials;
        this.name = builder.name;
        this.origin = builder.origin;
        this.outPoint = builder.outPoint;
        this.points = builder.points;
        this.texturePath = builder.texturePath;
        this.vertices = builder.vertices;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions() {
        this.bitmapSize = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.exclude = null;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = null;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = null;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, OsbOrigin origin) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.outPoint = null;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, OsbOrigin origin, Double outPoint) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.points = null;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, OsbOrigin origin, Double outPoint, List<Channel2d> points) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.points = points;
        this.texturePath = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, OsbOrigin origin, Double outPoint, List<Channel2d> points, String texturePath) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.points = points;
        this.texturePath = texturePath;
        this.vertices = null;
    }

    /**
     * Creates options for `Mesh2dConfigureOptions` with positional values.
     */
    public Mesh2dConfigureOptions(List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, List<MeshFace> faces, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, OsbOrigin origin, Double outPoint, List<Channel2d> points, String texturePath, List<Vector2> vertices) {
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.faces = faces;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.points = points;
        this.texturePath = texturePath;
        this.vertices = vertices;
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
     * Builder for {@link Mesh2dConfigureOptions}.
     */
    public static final class Builder {
        private List<Double> bitmapSize;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Boolean exclude;
        private List<MeshFace> faces;
        private Double inPoint;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private Map<String, String> materials;
        private String name;
        private OsbOrigin origin;
        private Double outPoint;
        private List<Channel2d> points;
        private String texturePath;
        private List<Vector2> vertices;

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * The command split threshold for `.osb` export.
         */
        public Builder commandSplitThreshold(Double value) {
            this.commandSplitThreshold = value;
            return this;
        }

        /**
         * Whether depth-of-field processing is disabled.
         */
        public Builder dofDisabled(Boolean value) {
            this.dofDisabled = value;
            return this;
        }

        /**
         * The active depth-of-field level.
         */
        public Builder dofLevel(Integer value) {
            this.dofLevel = value;
            return this;
        }

        /**
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The mesh faces.
         */
        public Builder faces(List<MeshFace> value) {
            this.faces = value;
            return this;
        }

        /**
         * The in point (ms): sprites start exactly there, like an After Effects
         * layer. Children inherit it.
         */
        public Builder inPoint(Double value) {
            this.inPoint = value;
            return this;
        }

        /**
         * The osu! layer assignment.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        /**
         * Whether level-of-detail processing is disabled.
         */
        public Builder lodDisabled(Boolean value) {
            this.lodDisabled = value;
            return this;
        }

        /**
         * The active level-of-detail level.
         */
        public Builder lodLevel(Integer value) {
            this.lodLevel = value;
            return this;
        }

        /**
         * Material name to sprite path.
         */
        public Builder materials(Map<String, String> value) {
            this.materials = value;
            return this;
        }

        /**
         * A label for debugging.
         */
        public Builder name(String value) {
            this.name = value;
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
         * The out point (ms): sprites end exactly there. Children inherit it.
         */
        public Builder outPoint(Double value) {
            this.outPoint = value;
            return this;
        }

        /**
         * The mesh point channels.
         */
        public Builder points(List<Channel2d> value) {
            this.points = value;
            return this;
        }

        /**
         * The sprite texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * The mesh vertices.
         */
        public Builder vertices(List<Vector2> value) {
            this.vertices = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Mesh2dConfigureOptions build() {
            return new Mesh2dConfigureOptions(this);
        }
    }
}
