package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectManifest;
import java.util.List;
import java.util.Map;

/**
 * A manifest.
 */
public final class ProjectManifestOptions {
    /**
     * The manifest.
     */
    public final ProjectManifest manifest;

    private ProjectManifestOptions(Builder builder) {
        this.manifest = builder.manifest;
    }

    /**
     * Creates options for `ProjectManifestOptions` with positional values.
     */
    public ProjectManifestOptions(ProjectManifest manifest) {
        java.util.Objects.requireNonNull(manifest, "manifest");
        this.manifest = manifest;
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
     * Builder for {@link ProjectManifestOptions}.
     */
    public static final class Builder {
        private ProjectManifest manifest;

        /**
         * The manifest.
         */
        public Builder manifest(ProjectManifest value) {
            this.manifest = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectManifestOptions build() {
            java.util.Objects.requireNonNull(manifest, "manifest");
            return new ProjectManifestOptions(this);
        }
    }
}
