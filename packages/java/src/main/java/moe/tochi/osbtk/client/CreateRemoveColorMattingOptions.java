package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Remove Color Matting` Channel effect.
 */
public final class CreateRemoveColorMattingOptions {
    /**
     * Background Color.
     */
    public final Color4 backgroundColor;
    /**
     * Clip HDR Values.
     */
    public final Boolean clipHdr;

    private CreateRemoveColorMattingOptions(Builder builder) {
        this.backgroundColor = builder.backgroundColor;
        this.clipHdr = builder.clipHdr;
    }

    /**
     * Creates options for `CreateRemoveColorMattingOptions` with positional values.
     */
    public CreateRemoveColorMattingOptions() {
        this.backgroundColor = null;
        this.clipHdr = null;
    }

    /**
     * Creates options for `CreateRemoveColorMattingOptions` with positional values.
     */
    public CreateRemoveColorMattingOptions(Color4 backgroundColor) {
        this.backgroundColor = backgroundColor;
        this.clipHdr = null;
    }

    /**
     * Creates options for `CreateRemoveColorMattingOptions` with positional values.
     */
    public CreateRemoveColorMattingOptions(Color4 backgroundColor, Boolean clipHdr) {
        this.backgroundColor = backgroundColor;
        this.clipHdr = clipHdr;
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
     * Builder for {@link CreateRemoveColorMattingOptions}.
     */
    public static final class Builder {
        private Color4 backgroundColor;
        private Boolean clipHdr;

        /**
         * Background Color.
         */
        public Builder backgroundColor(Color4 value) {
            this.backgroundColor = value;
            return this;
        }

        /**
         * Clip HDR Values.
         */
        public Builder clipHdr(Boolean value) {
            this.clipHdr = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRemoveColorMattingOptions build() {
            return new CreateRemoveColorMattingOptions(this);
        }
    }
}
