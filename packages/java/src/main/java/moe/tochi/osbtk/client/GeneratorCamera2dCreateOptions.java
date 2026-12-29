package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create a 2D camera value for a generator runtime.
 */
public final class GeneratorCamera2dCreateOptions {
    /**
     * An optional camera selection index.
     */
    public final Long index;
    /**
     * An optional camera name for generator lookups.
     */
    public final String name;

    private GeneratorCamera2dCreateOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `GeneratorCamera2dCreateOptions` with positional values.
     */
    public GeneratorCamera2dCreateOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorCamera2dCreateOptions` with positional values.
     */
    public GeneratorCamera2dCreateOptions(Long index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `GeneratorCamera2dCreateOptions` with positional values.
     */
    public GeneratorCamera2dCreateOptions(Long index, String name) {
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
     * Builder for {@link GeneratorCamera2dCreateOptions}.
     */
    public static final class Builder {
        private Long index;
        private String name;

        /**
         * An optional camera selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * An optional camera name for generator lookups.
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
        public GeneratorCamera2dCreateOptions build() {
            return new GeneratorCamera2dCreateOptions(this);
        }
    }
}
