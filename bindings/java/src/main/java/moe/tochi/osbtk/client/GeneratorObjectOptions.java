package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Locate a generator layer, sprite, node, scene or camera by index or name.
 */
public final class GeneratorObjectOptions {
    /**
     * The object index to look up.
     */
    public final Integer index;
    /**
     * The object name to look up. Objects without a name never match.
     */
    public final String name;

    private GeneratorObjectOptions(Builder builder) {
        this.index = builder.index;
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
     * Builder for {@link GeneratorObjectOptions}.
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
         * The object name to look up. Objects without a name never match.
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
        public GeneratorObjectOptions build() {
            return new GeneratorObjectOptions(this);
        }
    }
}
