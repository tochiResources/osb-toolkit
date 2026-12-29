package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.IoBlob;
import java.util.List;
import java.util.Map;

/**
 * A request to write or append a blob to a file.
 */
public final class IoWriteBlobOptions {
    /**
     * The blob to write.
     */
    public final IoBlob blob;
    /**
     * The destination file path.
     */
    public final String path;

    private IoWriteBlobOptions(Builder builder) {
        this.blob = builder.blob;
        this.path = builder.path;
    }

    /**
     * Creates options for `IoWriteBlobOptions` with positional values.
     */
    public IoWriteBlobOptions(String path, IoBlob blob) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(blob, "blob");
        this.blob = blob;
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
     * Builder for {@link IoWriteBlobOptions}.
     */
    public static final class Builder {
        private IoBlob blob;
        private String path;

        /**
         * The blob to write.
         */
        public Builder blob(IoBlob value) {
            this.blob = value;
            return this;
        }

        /**
         * The destination file path.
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
        public IoWriteBlobOptions build() {
            java.util.Objects.requireNonNull(blob, "blob");
            java.util.Objects.requireNonNull(path, "path");
            return new IoWriteBlobOptions(this);
        }
    }
}
