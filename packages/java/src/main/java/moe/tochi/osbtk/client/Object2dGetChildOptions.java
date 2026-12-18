package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up a child of a 2D object by index.
 */
public final class Object2dGetChildOptions {
    /**
     * The zero-based child index.
     */
    public final Integer index;

    private Object2dGetChildOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `Object2dGetChildOptions` with positional values.
     */
    public Object2dGetChildOptions(Integer index) {
        java.util.Objects.requireNonNull(index, "index");
        this.index = index;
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
     * Builder for {@link Object2dGetChildOptions}.
     */
    public static final class Builder {
        private Integer index;

        /**
         * The zero-based child index.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object2dGetChildOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new Object2dGetChildOptions(this);
        }
    }
}
