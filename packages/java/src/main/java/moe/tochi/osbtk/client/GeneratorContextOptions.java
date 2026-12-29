package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.FilesystemContext;
import java.util.List;
import java.util.Map;

/**
 * Configure generator context paths and metadata.
 */
public class GeneratorContextOptions {
    /**
     * The script base identifier.
     */
    public final String baseName;
    /**
     * The filesystem context (`native` or `memory`; default `native`).
     */
    public final FilesystemContext filesystem;
    /**
     * The storyboard height in pixels (default `480`).
     */
    public final Double height;
    /**
     * The mapset root directory.
     */
    public final String mapsetPath;
    /**
     * Whether the effect is marked multithreaded (default `true`).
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
    public final Long randomSeed;
    /**
     * The storyboard folder name.
     */
    public final String storyboardFolder;
    /**
     * The storyboard width in pixels (default `640`).
     */
    public final Double width;

    /**
     * Creates options from a builder.
     *
     * @param builder the options builder
     */
    protected GeneratorContextOptions(Builder builder) {
        this.baseName = builder.baseName;
        this.filesystem = builder.filesystem;
        this.height = builder.height;
        this.mapsetPath = builder.mapsetPath;
        this.multithreaded = builder.multithreaded;
        this.name = builder.name;
        this.projectPath = builder.projectPath;
        this.randomSeed = builder.randomSeed;
        this.storyboardFolder = builder.storyboardFolder;
        this.width = builder.width;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions() {
        this.baseName = null;
        this.filesystem = null;
        this.height = null;
        this.mapsetPath = null;
        this.multithreaded = null;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName) {
        this.baseName = baseName;
        this.filesystem = null;
        this.height = null;
        this.mapsetPath = null;
        this.multithreaded = null;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = null;
        this.mapsetPath = null;
        this.multithreaded = null;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = null;
        this.multithreaded = null;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = null;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = null;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = name;
        this.projectPath = null;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = name;
        this.projectPath = projectPath;
        this.randomSeed = null;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = name;
        this.projectPath = projectPath;
        this.randomSeed = randomSeed;
        this.storyboardFolder = null;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed, String storyboardFolder) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = name;
        this.projectPath = projectPath;
        this.randomSeed = randomSeed;
        this.storyboardFolder = storyboardFolder;
        this.width = null;
    }

    /**
     * Creates options for `GeneratorContextOptions` with positional values.
     */
    public GeneratorContextOptions(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed, String storyboardFolder, Double width) {
        this.baseName = baseName;
        this.filesystem = filesystem;
        this.height = height;
        this.mapsetPath = mapsetPath;
        this.multithreaded = multithreaded;
        this.name = name;
        this.projectPath = projectPath;
        this.randomSeed = randomSeed;
        this.storyboardFolder = storyboardFolder;
        this.width = width;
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
     * Builder for {@link GeneratorContextOptions}.
     */
    public static class Builder {
        private String baseName;
        private FilesystemContext filesystem;
        private Double height;
        private String mapsetPath;
        private Boolean multithreaded;
        private String name;
        private String projectPath;
        private Long randomSeed;
        private String storyboardFolder;
        private Double width;

        /**
         * The script base identifier.
         */
        public Builder baseName(String value) {
            this.baseName = value;
            return this;
        }

        /**
         * The filesystem context (`native` or `memory`; default `native`).
         */
        public Builder filesystem(FilesystemContext value) {
            this.filesystem = value;
            return this;
        }

        /**
         * The storyboard height in pixels (default `480`).
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * The mapset root directory.
         */
        public Builder mapsetPath(String value) {
            this.mapsetPath = value;
            return this;
        }

        /**
         * Whether the effect is marked multithreaded (default `true`).
         */
        public Builder multithreaded(Boolean value) {
            this.multithreaded = value;
            return this;
        }

        /**
         * The script name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The project root directory.
         */
        public Builder projectPath(String value) {
            this.projectPath = value;
            return this;
        }

        /**
         * Optionally reseed the deterministic RNG.
         */
        public Builder randomSeed(Long value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * The storyboard folder name.
         */
        public Builder storyboardFolder(String value) {
            this.storyboardFolder = value;
            return this;
        }

        /**
         * The storyboard width in pixels (default `640`).
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorContextOptions build() {
            return new GeneratorContextOptions(this);
        }
    }
}
