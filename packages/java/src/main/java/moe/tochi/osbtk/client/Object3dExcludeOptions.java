package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D object exclusion mutation request.
 */
public final class Object3dExcludeOptions {
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;

    private Object3dExcludeOptions(Builder builder) {
        this.exclude = builder.exclude;
    }

    /**
     * Creates options for `Object3dExcludeOptions` with positional values.
     */
    public Object3dExcludeOptions(Boolean exclude) {
        java.util.Objects.requireNonNull(exclude, "exclude");
        this.exclude = exclude;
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
     * Builder for {@link Object3dExcludeOptions}.
     */
    public static final class Builder {
        private Boolean exclude;

        /**
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new Object3dExcludeOptions(this);
        }
    }
}
