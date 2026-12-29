package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up a child of a 3D object by index.
 */
public final class Object3dGetChildOptions {
    /**
     * The zero-based child index.
     */
    public final Integer index;

    private Object3dGetChildOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `Object3dGetChildOptions` with positional values.
     */
    public Object3dGetChildOptions(Integer index) {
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
     * Builder for {@link Object3dGetChildOptions}.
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
        public Object3dGetChildOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new Object3dGetChildOptions(this);
        }
    }
}
