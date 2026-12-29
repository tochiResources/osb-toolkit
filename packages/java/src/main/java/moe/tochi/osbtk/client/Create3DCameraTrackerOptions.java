package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `3D Camera Tracker` Perspective effect.
 */
public final class Create3DCameraTrackerOptions {
    /**
     * Auto-delete Points Across Time.
     */
    public final Boolean advancedAutoDeletePoints;
    /**
     * Detailed Analysis.
     */
    public final Boolean advancedDetailedAnalysis;
    /**
     * Hide Warning Banner.
     */
    public final Boolean advancedHideWarningBanner;
    /**
     * Solve Lens Distortion.
     */
    public final Boolean advancedLensDistortion;
    /**
     * Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
     */
    public final Long advancedSolveMethod;
    /**
     * Undistort Footage.
     */
    public final Boolean advancedUndistort;
    /**
     * Horizontal Angle of View [range 1..170].
     */
    public final Double horizontalAngleOfView;
    /**
     * Render Track Points.
     */
    public final Boolean renderTrackPoints;
    /**
     * Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
     */
    public final Long shotType;
    /**
     * Show Track Points (0: 2D Source, 1: 3D Solved).
     */
    public final Long showTrackPoints;
    /**
     * Target Size [range 1..1000].
     */
    public final Double targetSize;
    /**
     * Track Point Size [range 0..1000].
     */
    public final Double trackPointSize;

    private Create3DCameraTrackerOptions(Builder builder) {
        this.advancedAutoDeletePoints = builder.advancedAutoDeletePoints;
        this.advancedDetailedAnalysis = builder.advancedDetailedAnalysis;
        this.advancedHideWarningBanner = builder.advancedHideWarningBanner;
        this.advancedLensDistortion = builder.advancedLensDistortion;
        this.advancedSolveMethod = builder.advancedSolveMethod;
        this.advancedUndistort = builder.advancedUndistort;
        this.horizontalAngleOfView = builder.horizontalAngleOfView;
        this.renderTrackPoints = builder.renderTrackPoints;
        this.shotType = builder.shotType;
        this.showTrackPoints = builder.showTrackPoints;
        this.targetSize = builder.targetSize;
        this.trackPointSize = builder.trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions() {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = null;
        this.renderTrackPoints = null;
        this.shotType = null;
        this.showTrackPoints = null;
        this.targetSize = null;
        this.trackPointSize = null;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = null;
        this.renderTrackPoints = null;
        this.shotType = shotType;
        this.showTrackPoints = null;
        this.targetSize = null;
        this.trackPointSize = null;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = null;
        this.shotType = shotType;
        this.showTrackPoints = null;
        this.targetSize = null;
        this.trackPointSize = null;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = null;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = null;
        this.trackPointSize = null;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = null;
        this.trackPointSize = null;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = null;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = null;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = null;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = null;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis, Boolean advancedLensDistortion) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = advancedLensDistortion;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = null;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis, Boolean advancedLensDistortion, Boolean advancedUndistort) {
        this.advancedAutoDeletePoints = null;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = advancedLensDistortion;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = advancedUndistort;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis, Boolean advancedLensDistortion, Boolean advancedUndistort, Boolean advancedAutoDeletePoints) {
        this.advancedAutoDeletePoints = advancedAutoDeletePoints;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedHideWarningBanner = null;
        this.advancedLensDistortion = advancedLensDistortion;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = advancedUndistort;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
    }

    /**
     * Creates options for `Create3DCameraTrackerOptions` with positional values.
     */
    public Create3DCameraTrackerOptions(Long shotType, Double horizontalAngleOfView, Long showTrackPoints, Boolean renderTrackPoints, Double trackPointSize, Double targetSize, Long advancedSolveMethod, Boolean advancedDetailedAnalysis, Boolean advancedLensDistortion, Boolean advancedUndistort, Boolean advancedAutoDeletePoints, Boolean advancedHideWarningBanner) {
        this.advancedAutoDeletePoints = advancedAutoDeletePoints;
        this.advancedDetailedAnalysis = advancedDetailedAnalysis;
        this.advancedHideWarningBanner = advancedHideWarningBanner;
        this.advancedLensDistortion = advancedLensDistortion;
        this.advancedSolveMethod = advancedSolveMethod;
        this.advancedUndistort = advancedUndistort;
        this.horizontalAngleOfView = horizontalAngleOfView;
        this.renderTrackPoints = renderTrackPoints;
        this.shotType = shotType;
        this.showTrackPoints = showTrackPoints;
        this.targetSize = targetSize;
        this.trackPointSize = trackPointSize;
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
     * Builder for {@link Create3DCameraTrackerOptions}.
     */
    public static final class Builder {
        private Boolean advancedAutoDeletePoints;
        private Boolean advancedDetailedAnalysis;
        private Boolean advancedHideWarningBanner;
        private Boolean advancedLensDistortion;
        private Long advancedSolveMethod;
        private Boolean advancedUndistort;
        private Double horizontalAngleOfView;
        private Boolean renderTrackPoints;
        private Long shotType;
        private Long showTrackPoints;
        private Double targetSize;
        private Double trackPointSize;

        /**
         * Auto-delete Points Across Time.
         */
        public Builder advancedAutoDeletePoints(Boolean value) {
            this.advancedAutoDeletePoints = value;
            return this;
        }

        /**
         * Detailed Analysis.
         */
        public Builder advancedDetailedAnalysis(Boolean value) {
            this.advancedDetailedAnalysis = value;
            return this;
        }

        /**
         * Hide Warning Banner.
         */
        public Builder advancedHideWarningBanner(Boolean value) {
            this.advancedHideWarningBanner = value;
            return this;
        }

        /**
         * Solve Lens Distortion.
         */
        public Builder advancedLensDistortion(Boolean value) {
            this.advancedLensDistortion = value;
            return this;
        }

        /**
         * Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
         */
        public Builder advancedSolveMethod(Long value) {
            this.advancedSolveMethod = value;
            return this;
        }

        /**
         * Undistort Footage.
         */
        public Builder advancedUndistort(Boolean value) {
            this.advancedUndistort = value;
            return this;
        }

        /**
         * Horizontal Angle of View [range 1..170].
         */
        public Builder horizontalAngleOfView(Double value) {
            this.horizontalAngleOfView = value;
            return this;
        }

        /**
         * Render Track Points.
         */
        public Builder renderTrackPoints(Boolean value) {
            this.renderTrackPoints = value;
            return this;
        }

        /**
         * Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
         */
        public Builder shotType(Long value) {
            this.shotType = value;
            return this;
        }

        /**
         * Show Track Points (0: 2D Source, 1: 3D Solved).
         */
        public Builder showTrackPoints(Long value) {
            this.showTrackPoints = value;
            return this;
        }

        /**
         * Target Size [range 1..1000].
         */
        public Builder targetSize(Double value) {
            this.targetSize = value;
            return this;
        }

        /**
         * Track Point Size [range 0..1000].
         */
        public Builder trackPointSize(Double value) {
            this.trackPointSize = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create3DCameraTrackerOptions build() {
            return new Create3DCameraTrackerOptions(this);
        }
    }
}
