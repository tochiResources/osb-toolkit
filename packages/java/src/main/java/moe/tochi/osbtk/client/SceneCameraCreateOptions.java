package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 2D scene camera factory request.
 */
public final class SceneCameraCreateOptions {
    /**
     * An optional camera selection index.
     */
    public final Long index;
    /**
     * An optional camera name.
     */
    public final String name;

    private SceneCameraCreateOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `SceneCameraCreateOptions` with positional values.
     */
    public SceneCameraCreateOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `SceneCameraCreateOptions` with positional values.
     */
    public SceneCameraCreateOptions(Long index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `SceneCameraCreateOptions` with positional values.
     */
    public SceneCameraCreateOptions(Long index, String name) {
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
     * Builder for {@link SceneCameraCreateOptions}.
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
         * An optional camera name.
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
        public SceneCameraCreateOptions build() {
            return new SceneCameraCreateOptions(this);
        }
    }
}
