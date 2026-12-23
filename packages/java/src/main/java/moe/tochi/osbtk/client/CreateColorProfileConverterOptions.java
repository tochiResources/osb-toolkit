package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Profile Converter` Utility effect.
 */
public final class CreateColorProfileConverterOptions {
    /**
     * Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     */
    public final Long inputProfile;
    /**
     * Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
     */
    public final Long intent;
    /**
     * Linearize Input Profile.
     */
    public final Boolean linearizeInputProfile;
    /**
     * Linearize Output Profile.
     */
    public final Boolean linearizeOutputProfile;
    /**
     * Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     */
    public final Long outputProfile;
    /**
     * Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
     */
    public final Long sceneRefCompensation;
    /**
     * Use Black Point Compensation.
     */
    public final Boolean useBlackPointCompensation;

    private CreateColorProfileConverterOptions(Builder builder) {
        this.inputProfile = builder.inputProfile;
        this.intent = builder.intent;
        this.linearizeInputProfile = builder.linearizeInputProfile;
        this.linearizeOutputProfile = builder.linearizeOutputProfile;
        this.outputProfile = builder.outputProfile;
        this.sceneRefCompensation = builder.sceneRefCompensation;
        this.useBlackPointCompensation = builder.useBlackPointCompensation;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions() {
        this.inputProfile = null;
        this.intent = null;
        this.linearizeInputProfile = null;
        this.linearizeOutputProfile = null;
        this.outputProfile = null;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile) {
        this.inputProfile = inputProfile;
        this.intent = null;
        this.linearizeInputProfile = null;
        this.linearizeOutputProfile = null;
        this.outputProfile = null;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile) {
        this.inputProfile = inputProfile;
        this.intent = null;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = null;
        this.outputProfile = null;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile) {
        this.inputProfile = inputProfile;
        this.intent = null;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = null;
        this.outputProfile = outputProfile;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile, Boolean linearizeOutputProfile) {
        this.inputProfile = inputProfile;
        this.intent = null;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = linearizeOutputProfile;
        this.outputProfile = outputProfile;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile, Boolean linearizeOutputProfile, Long intent) {
        this.inputProfile = inputProfile;
        this.intent = intent;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = linearizeOutputProfile;
        this.outputProfile = outputProfile;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = null;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile, Boolean linearizeOutputProfile, Long intent, Boolean useBlackPointCompensation) {
        this.inputProfile = inputProfile;
        this.intent = intent;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = linearizeOutputProfile;
        this.outputProfile = outputProfile;
        this.sceneRefCompensation = null;
        this.useBlackPointCompensation = useBlackPointCompensation;
    }

    /**
     * Creates options for `CreateColorProfileConverterOptions` with positional values.
     */
    public CreateColorProfileConverterOptions(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile, Boolean linearizeOutputProfile, Long intent, Boolean useBlackPointCompensation, Long sceneRefCompensation) {
        this.inputProfile = inputProfile;
        this.intent = intent;
        this.linearizeInputProfile = linearizeInputProfile;
        this.linearizeOutputProfile = linearizeOutputProfile;
        this.outputProfile = outputProfile;
        this.sceneRefCompensation = sceneRefCompensation;
        this.useBlackPointCompensation = useBlackPointCompensation;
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
     * Builder for {@link CreateColorProfileConverterOptions}.
     */
    public static final class Builder {
        private Long inputProfile;
        private Long intent;
        private Boolean linearizeInputProfile;
        private Boolean linearizeOutputProfile;
        private Long outputProfile;
        private Long sceneRefCompensation;
        private Boolean useBlackPointCompensation;

        /**
         * Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
         */
        public Builder inputProfile(Long value) {
            this.inputProfile = value;
            return this;
        }

        /**
         * Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
         */
        public Builder intent(Long value) {
            this.intent = value;
            return this;
        }

        /**
         * Linearize Input Profile.
         */
        public Builder linearizeInputProfile(Boolean value) {
            this.linearizeInputProfile = value;
            return this;
        }

        /**
         * Linearize Output Profile.
         */
        public Builder linearizeOutputProfile(Boolean value) {
            this.linearizeOutputProfile = value;
            return this;
        }

        /**
         * Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
         */
        public Builder outputProfile(Long value) {
            this.outputProfile = value;
            return this;
        }

        /**
         * Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
         */
        public Builder sceneRefCompensation(Long value) {
            this.sceneRefCompensation = value;
            return this;
        }

        /**
         * Use Black Point Compensation.
         */
        public Builder useBlackPointCompensation(Boolean value) {
            this.useBlackPointCompensation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorProfileConverterOptions build() {
            return new CreateColorProfileConverterOptions(this);
        }
    }
}
