package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import java.util.List;
import java.util.Map;

/**
 * A `.osb` write request for a 2D object.
 */
public final class Object2dWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettings exportSettings;

    private Object2dWriteOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
    }

    /**
     * Creates options for `Object2dWriteOsbOptions` with positional values.
     */
    public Object2dWriteOsbOptions() {
        this.exportSettings = null;
    }

    /**
     * Creates options for `Object2dWriteOsbOptions` with positional values.
     */
    public Object2dWriteOsbOptions(ExportSettings exportSettings) {
        this.exportSettings = exportSettings;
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
     * Builder for {@link Object2dWriteOsbOptions}.
     */
    public static final class Builder {
        private ExportSettings exportSettings;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object2dWriteOsbOptions build() {
            return new Object2dWriteOsbOptions(this);
        }
    }
}
