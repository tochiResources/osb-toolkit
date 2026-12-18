package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.StoryboardCommandKind;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createEasingIntensity`: build an easing intensity.
 */
public final class EasingIntensityCreateOptions {
    /**
     * The easing intensity.
     */
    public final Double intensity;
    /**
     * The command kinds to re-ease (default: every command).
     */
    public final List<StoryboardCommandKind> kinds;

    private EasingIntensityCreateOptions(Builder builder) {
        this.intensity = builder.intensity;
        this.kinds = builder.kinds;
    }

    /**
     * Creates options for `EasingIntensityCreateOptions` with positional values.
     */
    public EasingIntensityCreateOptions(Double intensity) {
        java.util.Objects.requireNonNull(intensity, "intensity");
        this.intensity = intensity;
        this.kinds = null;
    }

    /**
     * Creates options for `EasingIntensityCreateOptions` with positional values.
     */
    public EasingIntensityCreateOptions(Double intensity, List<StoryboardCommandKind> kinds) {
        java.util.Objects.requireNonNull(intensity, "intensity");
        this.intensity = intensity;
        this.kinds = kinds;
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
     * Builder for {@link EasingIntensityCreateOptions}.
     */
    public static final class Builder {
        private Double intensity;
        private List<StoryboardCommandKind> kinds;

        /**
         * The easing intensity.
         */
        public Builder intensity(Double value) {
            this.intensity = value;
            return this;
        }

        /**
         * The command kinds to re-ease (default: every command).
         */
        public Builder kinds(List<StoryboardCommandKind> value) {
            this.kinds = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EasingIntensityCreateOptions build() {
            java.util.Objects.requireNonNull(intensity, "intensity");
            return new EasingIntensityCreateOptions(this);
        }
    }
}
