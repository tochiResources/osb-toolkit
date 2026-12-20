package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createGenerateFilter`: build an include or exclude filter.
 */
public final class GenerateFilterCreateOptions {
    /**
     * Stored object ids.
     */
    public final List<Long> ids;
    /**
     * Command kinds.
     */
    public final List<StoryboardCommandKind> kinds;
    /**
     * Storyboard layer identifiers.
     */
    public final List<String> layers;
    /**
     * Sprite or object names.
     */
    public final List<String> names;
    /**
     * Sprite texture paths.
     */
    public final List<String> texturePaths;

    private GenerateFilterCreateOptions(Builder builder) {
        this.ids = builder.ids;
        this.kinds = builder.kinds;
        this.layers = builder.layers;
        this.names = builder.names;
        this.texturePaths = builder.texturePaths;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions() {
        this.ids = null;
        this.kinds = null;
        this.layers = null;
        this.names = null;
        this.texturePaths = null;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions(List<String> names) {
        this.ids = null;
        this.kinds = null;
        this.layers = null;
        this.names = names;
        this.texturePaths = null;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions(List<String> names, List<Long> ids) {
        this.ids = ids;
        this.kinds = null;
        this.layers = null;
        this.names = names;
        this.texturePaths = null;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions(List<String> names, List<Long> ids, List<StoryboardCommandKind> kinds) {
        this.ids = ids;
        this.kinds = kinds;
        this.layers = null;
        this.names = names;
        this.texturePaths = null;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions(List<String> names, List<Long> ids, List<StoryboardCommandKind> kinds, List<String> layers) {
        this.ids = ids;
        this.kinds = kinds;
        this.layers = layers;
        this.names = names;
        this.texturePaths = null;
    }

    /**
     * Creates options for `GenerateFilterCreateOptions` with positional values.
     */
    public GenerateFilterCreateOptions(List<String> names, List<Long> ids, List<StoryboardCommandKind> kinds, List<String> layers, List<String> texturePaths) {
        this.ids = ids;
        this.kinds = kinds;
        this.layers = layers;
        this.names = names;
        this.texturePaths = texturePaths;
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
     * Builder for {@link GenerateFilterCreateOptions}.
     */
    public static final class Builder {
        private List<Long> ids;
        private List<StoryboardCommandKind> kinds;
        private List<String> layers;
        private List<String> names;
        private List<String> texturePaths;

        /**
         * Stored object ids.
         */
        public Builder ids(List<Long> value) {
            this.ids = value;
            return this;
        }

        /**
         * Command kinds.
         */
        public Builder kinds(List<StoryboardCommandKind> value) {
            this.kinds = value;
            return this;
        }

        /**
         * Storyboard layer identifiers.
         */
        public Builder layers(List<String> value) {
            this.layers = value;
            return this;
        }

        /**
         * Sprite or object names.
         */
        public Builder names(List<String> value) {
            this.names = value;
            return this;
        }

        /**
         * Sprite texture paths.
         */
        public Builder texturePaths(List<String> value) {
            this.texturePaths = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GenerateFilterCreateOptions build() {
            return new GenerateFilterCreateOptions(this);
        }
    }
}
