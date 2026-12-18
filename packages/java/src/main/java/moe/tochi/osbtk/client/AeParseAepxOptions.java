package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
 */
public final class AeParseAepxOptions {
    /**
     * The `.aepx` file path (used when `text` is absent).
     */
    public final String path;
    /**
     * The `.aepx` document text.
     */
    public final String text;

    private AeParseAepxOptions(Builder builder) {
        this.path = builder.path;
        this.text = builder.text;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions() {
        this.path = null;
        this.text = null;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions(String path) {
        this.path = path;
        this.text = null;
    }

    /**
     * Creates options for `AeParseAepxOptions` with positional values.
     */
    public AeParseAepxOptions(String path, String text) {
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
        private String path;
        private String text;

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
