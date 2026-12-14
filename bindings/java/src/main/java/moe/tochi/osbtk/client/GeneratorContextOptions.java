package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Configure generator context paths and metadata.
 */
public final class GeneratorContextOptions {
    /**
     * The script base identifier.
     */
    public final String baseName;
    /**
     * The mapset root directory.
     */
    public final String mapsetPath;
    /**
     * Whether the effect is marked multithreaded.
     */
    public final Boolean multithreaded;
    /**
     * The script name.
     */
    public final String name;
    /**
     * The project root directory.
     */
    public final String projectPath;
    /**
     * Optionally reseed the deterministic RNG.
     */
    public final Integer randomSeed;
    /**
     * The storyboard folder name.
     */
    public final String storyboardFolder;

    private GeneratorContextOptions(Builder builder) {
        this.baseName = builder.baseName;
        this.mapsetPath = builder.mapsetPath;
        this.multithreaded = builder.multithreaded;
        this.name = builder.name;
        this.projectPath = builder.projectPath;
        this.randomSeed = builder.randomSeed;
        this.storyboardFolder = builder.storyboardFolder;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String baseName;
        private String mapsetPath;
        private Boolean multithreaded;
        private String name;
        private String projectPath;
        private Integer randomSeed;
        private String storyboardFolder;

        public Builder baseName(String value) {
            this.baseName = value;
            return this;
        }

        public Builder mapsetPath(String value) {
            this.mapsetPath = value;
            return this;
        }

        public Builder multithreaded(Boolean value) {
            this.multithreaded = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder projectPath(String value) {
            this.projectPath = value;
            return this;
        }

        public Builder randomSeed(Integer value) {
            this.randomSeed = value;
            return this;
        }

        public Builder storyboardFolder(String value) {
            this.storyboardFolder = value;
            return this;
        }

        public GeneratorContextOptions build() {
            return new GeneratorContextOptions(this);
        }
    }
}
