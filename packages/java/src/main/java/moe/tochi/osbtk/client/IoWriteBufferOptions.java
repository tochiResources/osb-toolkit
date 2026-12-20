package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.IoBuffer;
import java.util.List;
import java.util.Map;

/**
 * A request to write or append a byte buffer to a file.
 */
public final class IoWriteBufferOptions {
    /**
     * The buffer to write.
     */
    public final IoBuffer buffer;
    /**
     * The destination file path.
     */
    public final String path;

    private IoWriteBufferOptions(Builder builder) {
        this.buffer = builder.buffer;
        this.path = builder.path;
    }

    /**
     * Creates options for `IoWriteBufferOptions` with positional values.
     */
    public IoWriteBufferOptions(String path, IoBuffer buffer) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(buffer, "buffer");
        this.buffer = buffer;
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
     * Builder for {@link IoWriteBufferOptions}.
     */
    public static final class Builder {
        private IoBuffer buffer;
        private String path;

        /**
         * The buffer to write.
         */
        public Builder buffer(IoBuffer value) {
            this.buffer = value;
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
        public IoWriteBufferOptions build() {
            java.util.Objects.requireNonNull(buffer, "buffer");
            java.util.Objects.requireNonNull(path, "path");
            return new IoWriteBufferOptions(this);
        }
    }
}
