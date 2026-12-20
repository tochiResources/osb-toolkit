package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove several children from a 3D object by index.
 */
public final class Object3dRemoveChildrenOptions {
    /**
     * The zero-based child indexes.
     */
    public final List<Integer> indexes;

    private Object3dRemoveChildrenOptions(Builder builder) {
        this.indexes = builder.indexes;
    }

    /**
     * Creates options for `Object3dRemoveChildrenOptions` with positional values.
     */
    public Object3dRemoveChildrenOptions(List<Integer> indexes) {
        java.util.Objects.requireNonNull(indexes, "indexes");
        this.indexes = indexes;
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
     * Builder for {@link Object3dRemoveChildrenOptions}.
     */
    public static final class Builder {
        private List<Integer> indexes;

        /**
         * The zero-based child indexes.
         */
        public Builder indexes(List<Integer> value) {
            this.indexes = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dRemoveChildrenOptions build() {
            java.util.Objects.requireNonNull(indexes, "indexes");
            return new Object3dRemoveChildrenOptions(this);
        }
    }
}
