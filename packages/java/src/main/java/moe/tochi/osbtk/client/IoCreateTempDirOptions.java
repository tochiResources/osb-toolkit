package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to create a unique temporary directory.
 */
public final class IoCreateTempDirOptions {
    /**
     * The directory-name prefix (default `osbtk`).
     */
    public final String prefix;

    private IoCreateTempDirOptions(Builder builder) {
        this.prefix = builder.prefix;
    }

    /**
     * Creates options for `IoCreateTempDirOptions` with positional values.
     */
    public IoCreateTempDirOptions() {
        this.prefix = null;
    }

    /**
     * Creates options for `IoCreateTempDirOptions` with positional values.
     */
    public IoCreateTempDirOptions(String prefix) {
        this.prefix = prefix;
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
     * Builder for {@link IoCreateTempDirOptions}.
     */
    public static final class Builder {
        private String prefix;

        /**
         * The directory-name prefix (default `osbtk`).
         */
        public Builder prefix(String value) {
            this.prefix = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoCreateTempDirOptions build() {
            return new IoCreateTempDirOptions(this);
        }
    }
}
