package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2dChild;
import java.util.List;
import java.util.Map;

/**
 * Append several children to a 2D object.
 */
public final class Object2dAddChildrenOptions {
    /**
     * The child nodes, storyboard sprites and storyboard layers/groups to append.
     */
    public final List<Node2dChild> children;

    private Object2dAddChildrenOptions(Builder builder) {
        this.children = builder.children;
    }

    /**
     * Creates options for `Object2dAddChildrenOptions` with positional values.
     */
    public Object2dAddChildrenOptions(List<Node2dChild> children) {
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
     * Builder for {@link Object2dAddChildrenOptions}.
     */
    public static final class Builder {
        private List<Node2dChild> children;

        /**
         * The child nodes, storyboard sprites and storyboard layers/groups to append.
         */
        public Builder children(List<Node2dChild> value) {
            this.children = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object2dAddChildrenOptions build() {
            java.util.Objects.requireNonNull(children, "children");
            return new Object2dAddChildrenOptions(this);
        }
    }
}
