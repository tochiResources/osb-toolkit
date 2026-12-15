package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Resolve (or create) a layer by name.
 */
public final class LayerHandleOptions {
    /**
     * The layer name.
     */
    public final String name;

    private LayerHandleOptions(Builder builder) {
        this.name = builder.name;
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
     * Builder for {@link LayerHandleOptions}.
     */
    public static final class Builder {
        private String name;

        /**
         * The layer name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LayerHandleOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new LayerHandleOptions(this);
        }
    }
}
