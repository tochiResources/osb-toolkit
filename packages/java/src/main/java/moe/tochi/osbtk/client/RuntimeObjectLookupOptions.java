package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A generic object lookup request against a scene or the generator runtime.
 */
public final class RuntimeObjectLookupOptions {
    /**
     * The object index to look up.
     */
    public final Integer index;
    /**
     * The object name to look up.
     */
    public final String name;

    private RuntimeObjectLookupOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `RuntimeObjectLookupOptions` with positional values.
     */
    public RuntimeObjectLookupOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `RuntimeObjectLookupOptions` with positional values.
     */
    public RuntimeObjectLookupOptions(Integer index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `RuntimeObjectLookupOptions` with positional values.
     */
    public RuntimeObjectLookupOptions(Integer index, String name) {
        this.index = index;
        this.name = name;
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
     * Builder for {@link RuntimeObjectLookupOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;

        /**
         * The object index to look up.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The object name to look up.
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
        public RuntimeObjectLookupOptions build() {
            return new RuntimeObjectLookupOptions(this);
        }
    }
}
