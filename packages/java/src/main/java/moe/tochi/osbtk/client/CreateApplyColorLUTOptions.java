package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Apply Color LUT` Utility effect.
 */
public final class CreateApplyColorLUTOptions {
    /**
     * LUT.
     */
    public final String lut;

    private CreateApplyColorLUTOptions(Builder builder) {
        this.lut = builder.lut;
    }

    /**
     * Creates options for `CreateApplyColorLUTOptions` with positional values.
     */
    public CreateApplyColorLUTOptions() {
        this.lut = null;
    }

    /**
     * Creates options for `CreateApplyColorLUTOptions` with positional values.
     */
    public CreateApplyColorLUTOptions(String lut) {
        this.lut = lut;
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
     * Builder for {@link CreateApplyColorLUTOptions}.
     */
    public static final class Builder {
        private String lut;

        /**
         * LUT.
         */
        public Builder lut(String value) {
            this.lut = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateApplyColorLUTOptions build() {
            return new CreateApplyColorLUTOptions(this);
        }
    }
}
