package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `OCIO Display Transform` Color Correction effect.
 */
public final class CreateOCIODisplayTransformOptions {
    /**
     * Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
     */
    public final Long config;
    /**
     * Config File (.ocio).
     */
    public final String configFile;
    /**
     * Direction (0: Forward, 1: Inverse).
     */
    public final Long direction;
    /**
     * Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
     */
    public final Long display;
    /**
     * Display (config name).
     */
    public final String displayName;
    /**
     * Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     */
    public final Long source;
    /**
     * Source (config name).
     */
    public final String sourceName;
    /**
     * View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
     */
    public final Long view;
    /**
     * View (config name).
     */
    public final String viewName;

    private CreateOCIODisplayTransformOptions(Builder builder) {
        this.config = builder.config;
        this.configFile = builder.configFile;
        this.direction = builder.direction;
        this.display = builder.display;
        this.displayName = builder.displayName;
        this.source = builder.source;
        this.sourceName = builder.sourceName;
        this.view = builder.view;
        this.viewName = builder.viewName;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions() {
        this.config = null;
        this.configFile = null;
        this.direction = null;
        this.display = null;
        this.displayName = null;
        this.source = null;
        this.sourceName = null;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config) {
        this.config = config;
        this.configFile = null;
        this.direction = null;
        this.display = null;
        this.displayName = null;
        this.source = null;
        this.sourceName = null;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = null;
        this.displayName = null;
        this.source = null;
        this.sourceName = null;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = null;
        this.displayName = null;
        this.source = source;
        this.sourceName = null;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = null;
        this.displayName = null;
        this.source = source;
        this.sourceName = sourceName;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName, Long display) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = display;
        this.displayName = null;
        this.source = source;
        this.sourceName = sourceName;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName, Long display, String displayName) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = display;
        this.displayName = displayName;
        this.source = source;
        this.sourceName = sourceName;
        this.view = null;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName, Long display, String displayName, Long view) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = display;
        this.displayName = displayName;
        this.source = source;
        this.sourceName = sourceName;
        this.view = view;
        this.viewName = null;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName, Long display, String displayName, Long view, String viewName) {
        this.config = config;
        this.configFile = configFile;
        this.direction = null;
        this.display = display;
        this.displayName = displayName;
        this.source = source;
        this.sourceName = sourceName;
        this.view = view;
        this.viewName = viewName;
    }

    /**
     * Creates options for `CreateOCIODisplayTransformOptions` with positional values.
     */
    public CreateOCIODisplayTransformOptions(Long config, String configFile, Long source, String sourceName, Long display, String displayName, Long view, String viewName, Long direction) {
        this.config = config;
        this.configFile = configFile;
        this.direction = direction;
        this.display = display;
        this.displayName = displayName;
        this.source = source;
        this.sourceName = sourceName;
        this.view = view;
        this.viewName = viewName;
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
     * Builder for {@link CreateOCIODisplayTransformOptions}.
     */
    public static final class Builder {
        private Long config;
        private String configFile;
        private Long direction;
        private Long display;
        private String displayName;
        private Long source;
        private String sourceName;
        private Long view;
        private String viewName;

        /**
         * Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
         */
        public Builder config(Long value) {
            this.config = value;
            return this;
        }

        /**
         * Config File (.ocio).
         */
        public Builder configFile(String value) {
            this.configFile = value;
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
         * Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
         */
        public Builder display(Long value) {
            this.display = value;
            return this;
        }

        /**
         * Display (config name).
         */
        public Builder displayName(String value) {
            this.displayName = value;
            return this;
        }

        /**
         * Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
         */
        public Builder source(Long value) {
            this.source = value;
            return this;
        }

        /**
         * Source (config name).
         */
        public Builder sourceName(String value) {
            this.sourceName = value;
            return this;
        }

        /**
         * View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * View (config name).
         */
        public Builder viewName(String value) {
            this.viewName = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOCIODisplayTransformOptions build() {
            return new CreateOCIODisplayTransformOptions(this);
        }
    }
}
