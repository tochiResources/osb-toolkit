package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to copy or rename a path.
 */
public final class IoTransferOptions {
    /**
     * The source path.
     */
    public final String from;
    /**
     * The destination path.
     */
    public final String to;

    private IoTransferOptions(Builder builder) {
        this.from = builder.from;
        this.to = builder.to;
    }

    /**
     * Creates options for `IoTransferOptions` with positional values.
     */
    public IoTransferOptions(String from, String to) {
        java.util.Objects.requireNonNull(from, "from");
        java.util.Objects.requireNonNull(to, "to");
        this.from = from;
        this.to = to;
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
     * Builder for {@link IoTransferOptions}.
     */
    public static final class Builder {
        private String from;
        private String to;

        /**
         * The source path.
         */
        public Builder from(String value) {
            this.from = value;
            return this;
        }

        /**
         * The destination path.
         */
        public Builder to(String value) {
            this.to = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoTransferOptions build() {
            java.util.Objects.requireNonNull(from, "from");
            java.util.Objects.requireNonNull(to, "to");
            return new IoTransferOptions(this);
        }
    }
}
