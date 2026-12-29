package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3dChild;
import java.util.List;
import java.util.Map;

/**
 * Append several children to a 3D object.
 */
public final class Object3dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node3dChild> children;

    private Object3dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
    }

    /**
     * Creates options for `Object3dAddChildrenOptions` with positional values.
     */
    public Object3dAddChildrenOptions(List<Node3dChild> children) {
        java.util.Objects.requireNonNull(children, "children");
        this.children = children;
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
     * Builder for {@link Object3dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node3dChild> children;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node3dChild> value) {
            this.children = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            return new Object3dAddChildrenOptions(this);
        }
    }
}
