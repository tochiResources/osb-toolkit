package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to append a chunk to an open write stream.
 */
public final class IoWriteStreamChunkOptions {
    /**
     * The bytes to append to the stream.
     */
    public final List<Integer> content;
    /**
     * The stream session id returned by `IO.openWriteStream`.
     */
    public final String id;

    private IoWriteStreamChunkOptions(Builder builder) {
        this.content = builder.content;
        this.id = builder.id;
    }

    /**
     * Creates options for `IoWriteStreamChunkOptions` with positional values.
     */
    public IoWriteStreamChunkOptions(String id, List<Integer> content) {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(content, "content");
        this.content = content;
        this.id = id;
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
     * Builder for {@link IoWriteStreamChunkOptions}.
     */
    public static final class Builder {
        private List<Integer> content;
        private String id;

        /**
         * The bytes to append to the stream.
         */
        public Builder content(List<Integer> value) {
            this.content = value;
            return this;
        }

        /**
         * The stream session id returned by `IO.openWriteStream`.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoWriteStreamChunkOptions build() {
            java.util.Objects.requireNonNull(content, "content");
            java.util.Objects.requireNonNull(id, "id");
            return new IoWriteStreamChunkOptions(this);
        }
    }
}
