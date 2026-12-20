package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request naming an open stream session.
 */
public final class IoStreamIdOptions {
    /**
     * The stream session id.
     */
    public final String id;

    private IoStreamIdOptions(Builder builder) {
        this.id = builder.id;
    }

    /**
     * Creates options for `IoStreamIdOptions` with positional values.
     */
    public IoStreamIdOptions(String id) {
        java.util.Objects.requireNonNull(id, "id");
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
     * Builder for {@link IoStreamIdOptions}.
     */
    public static final class Builder {
        private String id;

        /**
         * The stream session id.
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
        public IoStreamIdOptions build() {
            java.util.Objects.requireNonNull(id, "id");
            return new IoStreamIdOptions(this);
        }
    }
}
