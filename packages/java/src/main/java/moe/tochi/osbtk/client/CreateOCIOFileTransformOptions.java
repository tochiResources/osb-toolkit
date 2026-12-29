package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `OCIO File Transform` Color Correction effect.
 */
public final class CreateOCIOFileTransformOptions {
    /**
     * CCC ID.
     */
    public final String cccId;
    /**
     * Direction (0: Forward, 1: Inverse).
     */
    public final Long direction;
    /**
     * File.
     */
    public final String file;
    /**
     * Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
     */
    public final Long interpolation;

    private CreateOCIOFileTransformOptions(Builder builder) {
        this.cccId = builder.cccId;
        this.direction = builder.direction;
        this.file = builder.file;
        this.interpolation = builder.interpolation;
    }

    /**
     * Creates options for `CreateOCIOFileTransformOptions` with positional values.
     */
    public CreateOCIOFileTransformOptions() {
        this.cccId = null;
        this.direction = null;
        this.file = null;
        this.interpolation = null;
    }

    /**
     * Creates options for `CreateOCIOFileTransformOptions` with positional values.
     */
    public CreateOCIOFileTransformOptions(String file) {
        this.cccId = null;
        this.direction = null;
        this.file = file;
        this.interpolation = null;
    }

    /**
     * Creates options for `CreateOCIOFileTransformOptions` with positional values.
     */
    public CreateOCIOFileTransformOptions(String file, String cccId) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.interpolation = null;
    }

    /**
     * Creates options for `CreateOCIOFileTransformOptions` with positional values.
     */
    public CreateOCIOFileTransformOptions(String file, String cccId, Long interpolation) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.interpolation = interpolation;
    }

    /**
     * Creates options for `CreateOCIOFileTransformOptions` with positional values.
     */
    public CreateOCIOFileTransformOptions(String file, String cccId, Long interpolation, Long direction) {
        this.cccId = cccId;
        this.direction = direction;
        this.file = file;
        this.interpolation = interpolation;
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
     * Builder for {@link CreateOCIOFileTransformOptions}.
     */
    public static final class Builder {
        private String cccId;
        private Long direction;
        private String file;
        private Long interpolation;

        /**
         * CCC ID.
         */
        public Builder cccId(String value) {
            this.cccId = value;
            return this;
        }

        /**
         * Direction (0: Forward, 1: Inverse).
         */
        public Builder direction(Long value) {
            this.direction = value;
            return this;
        }

        /**
         * File.
         */
        public Builder file(String value) {
            this.file = value;
            return this;
        }

        /**
         * Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
         */
        public Builder interpolation(Long value) {
            this.interpolation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOCIOFileTransformOptions build() {
            return new CreateOCIOFileTransformOptions(this);
        }
    }
}
