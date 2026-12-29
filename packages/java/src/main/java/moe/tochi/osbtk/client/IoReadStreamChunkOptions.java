package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to read the next chunk of an open read stream.
 */
public final class IoReadStreamChunkOptions {
    /**
     * The stream session id returned by `IO.openReadStream`.
     */
    public final String id;
    /**
     * The maximum number of bytes to return (default 65536).
     */
    public final Double maxBytes;

    private IoReadStreamChunkOptions(Builder builder) {
        this.id = builder.id;
        this.maxBytes = builder.maxBytes;
    }

    /**
     * Creates options for `IoReadStreamChunkOptions` with positional values.
     */
    public IoReadStreamChunkOptions(String id) {
        java.util.Objects.requireNonNull(id, "id");
        this.id = id;
        this.maxBytes = null;
    }

    /**
     * Creates options for `IoReadStreamChunkOptions` with positional values.
     */
    public IoReadStreamChunkOptions(String id, Double maxBytes) {
        java.util.Objects.requireNonNull(id, "id");
        this.id = id;
        this.maxBytes = maxBytes;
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
     * Builder for {@link IoReadStreamChunkOptions}.
     */
    public static final class Builder {
        private String id;
        private Double maxBytes;

        /**
         * The stream session id returned by `IO.openReadStream`.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * The maximum number of bytes to return (default 65536).
         */
        public Builder maxBytes(Double value) {
            this.maxBytes = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoReadStreamChunkOptions build() {
            java.util.Objects.requireNonNull(id, "id");
            return new IoReadStreamChunkOptions(this);
        }
    }
}
