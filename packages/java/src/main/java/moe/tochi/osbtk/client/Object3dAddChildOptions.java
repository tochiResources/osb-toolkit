package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * Append a child to a 3D object.
 */
public final class Object3dAddChildOptions {
    /**
     * The child node, storyboard sprite or storyboard layer/group to append.
     */
    public final Node3dChild child;

    private Object3dAddChildOptions(Builder builder) {
        this.child = builder.child;
    }

    /**
     * Creates options for `Object3dAddChildOptions` with positional values.
     */
    public Object3dAddChildOptions(Node3dChild child) {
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
     * Builder for {@link Object3dAddChildOptions}.
     */
    public static final class Builder {
        private Node3dChild child;

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3dChild value) {
            this.child = value;
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardSprite value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(StoryboardLayer value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * The child node, storyboard sprite or storyboard layer/group to append.
         */
        public Builder child(Node3d value) {
            this.child = new Node3dChild(value);
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dAddChildOptions build() {
            java.util.Objects.requireNonNull(child, "child");
            return new Object3dAddChildOptions(this);
        }
    }
}
