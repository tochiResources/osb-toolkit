package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ProjectManifest;
import java.util.List;
import java.util.Map;

/**
 * `Project.setExtension`.
 */
public final class ProjectSetExtensionOptions {
    /**
     * The adapter id.
     */
    public final String adapterId;
    /**
     * The manifest.
     */
    public final ProjectManifest manifest;
    /**
     * The adapter's data (`null` removes it).
     */
    public final Object value;

    private ProjectSetExtensionOptions(Builder builder) {
        this.adapterId = builder.adapterId;
        this.manifest = builder.manifest;
        this.value = builder.value;
    }

    /**
     * Creates options for `ProjectSetExtensionOptions` with positional values.
     */
    public ProjectSetExtensionOptions(ProjectManifest manifest, String adapterId, Object value) {
        java.util.Objects.requireNonNull(manifest, "manifest");
        java.util.Objects.requireNonNull(adapterId, "adapterId");
        java.util.Objects.requireNonNull(value, "value");
        this.adapterId = adapterId;
        this.manifest = manifest;
        this.value = value;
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
     * Builder for {@link ProjectSetExtensionOptions}.
     */
    public static final class Builder {
        private String adapterId;
        private ProjectManifest manifest;
        private Object value;

        /**
         * The adapter id.
         */
        public Builder adapterId(String value) {
            this.adapterId = value;
            return this;
        }

        /**
         * The manifest.
         */
        public Builder manifest(ProjectManifest value) {
            this.manifest = value;
            return this;
        }

        /**
         * The adapter's data (`null` removes it).
         */
        public Builder value(Object value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ProjectSetExtensionOptions build() {
            java.util.Objects.requireNonNull(adapterId, "adapterId");
            java.util.Objects.requireNonNull(manifest, "manifest");
            java.util.Objects.requireNonNull(value, "value");
            return new ProjectSetExtensionOptions(this);
        }
    }
}
