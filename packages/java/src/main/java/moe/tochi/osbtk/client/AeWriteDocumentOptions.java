package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeDocument;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
 */
public final class AeWriteDocumentOptions {
    /**
     * Write even when the target format reports losses (default false).
     */
    public final Boolean allowLosses;
    /**
     * The document to serialise.
     */
    public final AeDocument document;
    /**
     * Optional file path to write the bytes to as well.
     */
    public final String path;

    private AeWriteDocumentOptions(Builder builder) {
        this.allowLosses = builder.allowLosses;
        this.document = builder.document;
        this.path = builder.path;
    }

    /**
     * Creates options for `AeWriteDocumentOptions` with positional values.
     */
    public AeWriteDocumentOptions(AeDocument document) {
        java.util.Objects.requireNonNull(document, "document");
        this.allowLosses = null;
        this.document = document;
        this.path = null;
    }

    /**
     * Creates options for `AeWriteDocumentOptions` with positional values.
     */
    public AeWriteDocumentOptions(AeDocument document, Boolean allowLosses) {
        java.util.Objects.requireNonNull(document, "document");
        this.allowLosses = allowLosses;
        this.document = document;
        this.path = null;
    }

    /**
     * Creates options for `AeWriteDocumentOptions` with positional values.
     */
    public AeWriteDocumentOptions(AeDocument document, Boolean allowLosses, String path) {
        java.util.Objects.requireNonNull(document, "document");
        this.allowLosses = allowLosses;
        this.document = document;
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
     * Builder for {@link AeWriteDocumentOptions}.
     */
    public static final class Builder {
        private Boolean allowLosses;
        private AeDocument document;
        private String path;

        /**
         * Write even when the target format reports losses (default false).
         */
        public Builder allowLosses(Boolean value) {
            this.allowLosses = value;
            return this;
        }

        /**
         * The document to serialise.
         */
        public Builder document(AeDocument value) {
            this.document = value;
            return this;
        }

        /**
         * Optional file path to write the bytes to as well.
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
        public AeWriteDocumentOptions build() {
            java.util.Objects.requireNonNull(document, "document");
            return new AeWriteDocumentOptions(this);
        }
    }
}
