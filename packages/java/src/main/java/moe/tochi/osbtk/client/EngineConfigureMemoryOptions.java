package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `Engine.configureMemory`: the limits to change; absent fields keep their value.
 */
public final class EngineConfigureMemoryOptions {
    /**
     * The most bytes the in-memory caches keep (`0` disables them).
     */
    public final Long cacheBytes;
    /**
     * Release memory once an idle runtime retains at least this many bytes
     * (`0` = never).
     */
    public final Long recycleBytes;
    /**
     * How long the runtime must be idle before that release, in milliseconds
     * (`0` = never).
     */
    public final Long recycleIdleMs;

    private EngineConfigureMemoryOptions(Builder builder) {
        this.cacheBytes = builder.cacheBytes;
        this.recycleBytes = builder.recycleBytes;
        this.recycleIdleMs = builder.recycleIdleMs;
    }

    /**
     * Creates options for `EngineConfigureMemoryOptions` with positional values.
     */
    public EngineConfigureMemoryOptions() {
        this.cacheBytes = null;
        this.recycleBytes = null;
        this.recycleIdleMs = null;
    }

    /**
     * Creates options for `EngineConfigureMemoryOptions` with positional values.
     */
    public EngineConfigureMemoryOptions(Long cacheBytes) {
        this.cacheBytes = cacheBytes;
        this.recycleBytes = null;
        this.recycleIdleMs = null;
    }

    /**
     * Creates options for `EngineConfigureMemoryOptions` with positional values.
     */
    public EngineConfigureMemoryOptions(Long cacheBytes, Long recycleBytes) {
        this.cacheBytes = cacheBytes;
        this.recycleBytes = recycleBytes;
        this.recycleIdleMs = null;
    }

    /**
     * Creates options for `EngineConfigureMemoryOptions` with positional values.
     */
    public EngineConfigureMemoryOptions(Long cacheBytes, Long recycleBytes, Long recycleIdleMs) {
        this.cacheBytes = cacheBytes;
        this.recycleBytes = recycleBytes;
        this.recycleIdleMs = recycleIdleMs;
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
     * Builder for {@link EngineConfigureMemoryOptions}.
     */
    public static final class Builder {
        private Long cacheBytes;
        private Long recycleBytes;
        private Long recycleIdleMs;

        /**
         * The most bytes the in-memory caches keep (`0` disables them).
         */
        public Builder cacheBytes(Long value) {
            this.cacheBytes = value;
            return this;
        }

        /**
         * Release memory once an idle runtime retains at least this many bytes
         * (`0` = never).
         */
        public Builder recycleBytes(Long value) {
            this.recycleBytes = value;
            return this;
        }

        /**
         * How long the runtime must be idle before that release, in milliseconds
         * (`0` = never).
         */
        public Builder recycleIdleMs(Long value) {
            this.recycleIdleMs = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EngineConfigureMemoryOptions build() {
            return new EngineConfigureMemoryOptions(this);
        }
    }
}
