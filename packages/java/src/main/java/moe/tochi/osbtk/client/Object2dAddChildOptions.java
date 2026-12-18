package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * Append a child to a 2D object.
 */
public final class Object2dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node2dChild child;

    private Object2dAddChildOptions(Builder builder) {
        this.child = builder.child;
    }

    /**
     * Creates options for `Object2dAddChildOptions` with positional values.
     */
    public Object2dAddChildOptions(Node2dChild child) {
        java.util.Objects.requireNonNull(child, "child");
        this.child = child;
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
     * Builder for {@link Object2dAddChildOptions}.
     */
    public static final class Builder {
        private Node2dChild child;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node2d value) {
            this.child = new Node2dChild(value);
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object2dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            return new Object2dAddChildOptions(this);
        }
    }
}
