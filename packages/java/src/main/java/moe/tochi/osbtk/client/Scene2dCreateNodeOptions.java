package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

/**
 * A `Scene2d.createNode` request: an empty group node.
 */
public final class Scene2dCreateNodeOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    public final OsbLayer layer;
    /**
     * A label for debugging.
     */
    public final String name;

    private Scene2dCreateNodeOptions(Builder builder) {
        this.layer = builder.layer;
        this.name = builder.name;
    }

    /**
     * Creates options for `Scene2dCreateNodeOptions` with positional values.
     */
    public Scene2dCreateNodeOptions() {
        this.layer = null;
        this.name = null;
    }

    /**
     * Creates options for `Scene2dCreateNodeOptions` with positional values.
     */
    public Scene2dCreateNodeOptions(OsbLayer layer) {
        this.layer = layer;
        this.name = null;
    }

    /**
     * Creates options for `Scene2dCreateNodeOptions` with positional values.
     */
    public Scene2dCreateNodeOptions(OsbLayer layer, String name) {
        this.layer = layer;
        this.name = name;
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
     * Builder for {@link Scene2dCreateNodeOptions}.
     */
    public static final class Builder {
        private OsbLayer layer;
        private String name;

        /**
         * The target layer: an osu! layer assignment or a storyboard layer handle.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public Scene2dCreateNodeOptions build() {
            return new Scene2dCreateNodeOptions(this);
        }
    }
}
