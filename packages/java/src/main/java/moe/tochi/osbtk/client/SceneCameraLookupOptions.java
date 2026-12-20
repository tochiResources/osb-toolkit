package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A scene camera lookup request.
 */
public final class SceneCameraLookupOptions {
    /**
     * The camera index to look up.
     */
    public final Integer index;
    /**
     * The camera name to look up.
     */
    public final String name;

    private SceneCameraLookupOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `SceneCameraLookupOptions` with positional values.
     */
    public SceneCameraLookupOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `SceneCameraLookupOptions` with positional values.
     */
    public SceneCameraLookupOptions(Integer index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `SceneCameraLookupOptions` with positional values.
     */
    public SceneCameraLookupOptions(Integer index, String name) {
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
     * Builder for {@link SceneCameraLookupOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;

        /**
         * The camera index to look up.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The camera name to look up.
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
        public SceneCameraLookupOptions build() {
            return new SceneCameraLookupOptions(this);
        }
    }
}
