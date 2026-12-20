package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Remove several children from a 2D object by index.
 */
public final class Object2dRemoveChildrenOptions {
    /**
     * The zero-based child indexes.
     */
    public final List<Integer> indexes;

    private Object2dRemoveChildrenOptions(Builder builder) {
        this.indexes = builder.indexes;
    }

    /**
     * Creates options for `Object2dRemoveChildrenOptions` with positional values.
     */
    public Object2dRemoveChildrenOptions(List<Integer> indexes) {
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
     * Builder for {@link Object2dRemoveChildrenOptions}.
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
        public Object2dRemoveChildrenOptions build() {
            java.util.Objects.requireNonNull(indexes, "indexes");
            return new Object2dRemoveChildrenOptions(this);
        }
    }
}
