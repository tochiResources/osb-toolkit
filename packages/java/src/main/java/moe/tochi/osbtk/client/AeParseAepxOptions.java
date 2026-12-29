package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeParseOptions;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
 */
public final class AeParseAepxOptions {
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    public final AeParseOptions options;
    /**
     * The `.aepx` file path (used when `text` is absent).
     */
    public final String path;
    /**
     * The `.aepx` document text.
     */
    public final String text;

    private AeParseAepxOptions(Builder builder) {
        this.options = builder.options;
        this.path = builder.path;
        this.text = builder.text;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions() {
        this.options = null;
        this.path = null;
        this.text = null;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions(AeParseOptions options) {
        this.options = options;
        this.path = null;
        this.text = null;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions(AeParseOptions options, String path) {
        this.options = options;
        this.path = path;
        this.text = null;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions(AeParseOptions options, String path, String text) {
        this.options = options;
        this.path = path;
        this.text = text;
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
     * Builder for {@link AeParseAepxOptions}.
     */
    public static final class Builder {
        private AeParseOptions options;
        private String path;
        private String text;

        /**
         * How keyframes are parsed (custom easing intensity, ...).
         */
        public Builder options(AeParseOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The `.aepx` file path (used when `text` is absent).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * The `.aepx` document text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeParseAepxOptions build() {
            return new AeParseAepxOptions(this);
        }
    }
}
