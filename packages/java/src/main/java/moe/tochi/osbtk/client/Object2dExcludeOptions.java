package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 2D object exclusion mutation request.
 */
public final class Object2dExcludeOptions {
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;

    private Object2dExcludeOptions(Builder builder) {
        this.exclude = builder.exclude;
    }

    /**
     * Creates options for `Object2dExcludeOptions` with positional values.
     */
    public Object2dExcludeOptions(Boolean exclude) {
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
     * Builder for {@link Object2dExcludeOptions}.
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
        public Object2dExcludeOptions build() {
            java.util.Objects.requireNonNull(exclude, "exclude");
            return new Object2dExcludeOptions(this);
        }
    }
}
