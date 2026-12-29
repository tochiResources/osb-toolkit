package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request for a unique path inside the temporary directory.
 */
public final class IoTempPathOptions {
    /**
     * The file-name prefix (default `osbtk`).
     */
    public final String prefix;

    private IoTempPathOptions(Builder builder) {
        this.prefix = builder.prefix;
    }

    /**
     * Creates options for `IoTempPathOptions` with positional values.
     */
    public IoTempPathOptions() {
        this.prefix = null;
    }

    /**
     * Creates options for `IoTempPathOptions` with positional values.
     */
    public IoTempPathOptions(String prefix) {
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
     * Builder for {@link IoTempPathOptions}.
     */
    public static final class Builder {
        private String prefix;

        /**
         * The file-name prefix (default `osbtk`).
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
        public IoTempPathOptions build() {
            return new IoTempPathOptions(this);
        }
    }
}
