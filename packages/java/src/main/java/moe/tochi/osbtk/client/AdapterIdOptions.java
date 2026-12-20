package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `Adapter.get` / `Adapter.unregister`.
 */
public final class AdapterIdOptions {
    /**
     * The adapter id.
     */
    public final String id;

    private AdapterIdOptions(Builder builder) {
        this.id = builder.id;
    }

    /**
     * Creates options for `AdapterIdOptions` with positional values.
     */
    public AdapterIdOptions(String id) {
        java.util.Objects.requireNonNull(id, "id");
        this.id = id;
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
     * Builder for {@link AdapterIdOptions}.
     */
    public static final class Builder {
        private String id;

        /**
         * The adapter id.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AdapterIdOptions build() {
            java.util.Objects.requireNonNull(id, "id");
            return new AdapterIdOptions(this);
        }
    }
}
