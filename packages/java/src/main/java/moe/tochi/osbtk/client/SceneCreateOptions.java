package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
 */
public final class SceneCreateOptions {
    /**
     * An optional scene selection index.
     */
    public final Long index;
    /**
     * An optional scene name for generator lookups.
     */
    public final String name;

    private SceneCreateOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `SceneCreateOptions` with positional values.
     */
    public SceneCreateOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `SceneCreateOptions` with positional values.
     */
    public SceneCreateOptions(Long index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `SceneCreateOptions` with positional values.
     */
    public SceneCreateOptions(Long index, String name) {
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
     * Builder for {@link SceneCreateOptions}.
     */
    public static final class Builder {
        private Long index;
        private String name;

        /**
         * An optional scene selection index.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * An optional scene name for generator lookups.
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
        public SceneCreateOptions build() {
            return new SceneCreateOptions(this);
        }
    }
}
