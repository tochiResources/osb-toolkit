package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AdapterDescriptor;
import java.util.List;
import java.util.Map;

/**
 * `Adapter.register`.
 */
public final class AdapterRegisterOptions {
    /**
     * The adapter to register.
     */
    public final AdapterDescriptor adapter;

    private AdapterRegisterOptions(Builder builder) {
        this.adapter = builder.adapter;
    }

    /**
     * Creates options for `AdapterRegisterOptions` with positional values.
     */
    public AdapterRegisterOptions(AdapterDescriptor adapter) {
        java.util.Objects.requireNonNull(adapter, "adapter");
        this.adapter = adapter;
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
     * Builder for {@link AdapterRegisterOptions}.
     */
    public static final class Builder {
        private AdapterDescriptor adapter;

        /**
         * The adapter to register.
         */
        public Builder adapter(AdapterDescriptor value) {
            this.adapter = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AdapterRegisterOptions build() {
            java.util.Objects.requireNonNull(adapter, "adapter");
            return new AdapterRegisterOptions(this);
        }
    }
}
