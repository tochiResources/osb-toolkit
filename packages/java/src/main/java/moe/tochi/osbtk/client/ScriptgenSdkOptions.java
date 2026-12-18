package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.SdkLanguage;
import java.util.List;
import java.util.Map;

/**
 * `Scriptgen.sdk`.
 */
public final class ScriptgenSdkOptions {
    /**
     * The language to emit.
     */
    public final SdkLanguage language;
    /**
     * The module (class/constant) name (`AeProject` by default).
     */
    public final String module;
    /**
     * The After Effects project.
     */
    public final AeProject project;

    private ScriptgenSdkOptions(Builder builder) {
        this.language = builder.language;
        this.module = builder.module;
        this.project = builder.project;
    }

    /**
     * Creates options for `ScriptgenSdkOptions` with positional values.
     */
    public ScriptgenSdkOptions(AeProject project) {
        java.util.Objects.requireNonNull(project, "project");
        this.language = null;
        this.module = null;
        this.project = project;
    }

    /**
     * Creates options for `ScriptgenSdkOptions` with positional values.
     */
    public ScriptgenSdkOptions(AeProject project, SdkLanguage language) {
        java.util.Objects.requireNonNull(project, "project");
        this.language = language;
        this.module = null;
        this.project = project;
    }

    /**
     * Creates options for `ScriptgenSdkOptions` with positional values.
     */
    public ScriptgenSdkOptions(AeProject project, SdkLanguage language, String module) {
        java.util.Objects.requireNonNull(project, "project");
        this.language = language;
        this.module = module;
        this.project = project;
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
     * Builder for {@link ScriptgenSdkOptions}.
     */
    public static final class Builder {
        private SdkLanguage language;
        private String module;
        private AeProject project;

        /**
         * The language to emit.
         */
        public Builder language(SdkLanguage value) {
            this.language = value;
            return this;
        }

        /**
         * The module (class/constant) name (`AeProject` by default).
         */
        public Builder module(String value) {
            this.module = value;
            return this;
        }

        /**
         * The After Effects project.
         */
        public Builder project(AeProject value) {
            this.project = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ScriptgenSdkOptions build() {
            java.util.Objects.requireNonNull(project, "project");
            return new ScriptgenSdkOptions(this);
        }
    }
}
