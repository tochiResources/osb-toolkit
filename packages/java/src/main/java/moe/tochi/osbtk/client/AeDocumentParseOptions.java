package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeDocumentFormat;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
 */
public final class AeDocumentParseOptions {
    /**
     * The file bytes.
     */
    public final List<Integer> bytes;
    /**
     * The format; inferred from the path extension or content when absent.
     */
    public final AeDocumentFormat format;
    /**
     * The file path (used when `bytes` is empty).
     */
    public final String path;

    private AeDocumentParseOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.format = builder.format;
        this.path = builder.path;
    }

    /**
     * Creates options for `AeDocumentParseOptions` with positional values.
     */
    public AeDocumentParseOptions() {
        this.bytes = null;
        this.format = null;
        this.path = null;
    }

    /**
     * Creates options for `AeDocumentParseOptions` with positional values.
     */
    public AeDocumentParseOptions(List<Integer> bytes) {
        this.bytes = bytes;
        this.format = null;
        this.path = null;
    }

    /**
     * Creates options for `AeDocumentParseOptions` with positional values.
     */
    public AeDocumentParseOptions(List<Integer> bytes, AeDocumentFormat format) {
        this.bytes = bytes;
        this.format = format;
        this.path = null;
    }

    /**
     * Creates options for `AeDocumentParseOptions` with positional values.
     */
    public AeDocumentParseOptions(List<Integer> bytes, AeDocumentFormat format, String path) {
        this.bytes = bytes;
        this.format = format;
        this.path = path;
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
     * Builder for {@link AeDocumentParseOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;
        private AeDocumentFormat format;
        private String path;

        /**
         * The file bytes.
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * The format; inferred from the path extension or content when absent.
         */
        public Builder format(AeDocumentFormat value) {
            this.format = value;
            return this;
        }

        /**
         * The file path (used when `bytes` is empty).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeDocumentParseOptions build() {
            return new AeDocumentParseOptions(this);
        }
    }
}
