package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.GameplayOptions;
import java.util.List;
import java.util.Map;

/**
 * Create the beatmap's hit objects on a 2D layer as one node of sprite children.
 */
public final class Layer2dHitobjectsCreateOptions {
    /**
     * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     */
    public final Beatmap beatmap;
    /**
     * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     */
    public final String directory;
    /**
     * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     */
    public final GameplayOptions gameplay;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    public final List<String> mods;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    public final String name;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    public final String skinPath;

    private Layer2dHitobjectsCreateOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.directory = builder.directory;
        this.gameplay = builder.gameplay;
        this.mods = builder.mods;
        this.name = builder.name;
        this.skinPath = builder.skinPath;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions() {
        this.beatmap = null;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap, GameplayOptions gameplay) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = null;
        this.name = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap, GameplayOptions gameplay, List<String> mods) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.skinPath = skinPath;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) {
        this.beatmap = beatmap;
        this.directory = directory;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.skinPath = skinPath;
    }

    /**
     * Creates options for `Layer2dHitobjectsCreateOptions` with positional values.
     */
    public Layer2dHitobjectsCreateOptions(Beatmap beatmap, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) {
        this.beatmap = beatmap;
        this.directory = directory;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = name;
        this.skinPath = skinPath;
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
     * Builder for {@link Layer2dHitobjectsCreateOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;
        private String directory;
        private GameplayOptions gameplay;
        private List<String> mods;
        private String name;
        private String skinPath;

        /**
         * The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        /**
         * The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
         */
        public Builder directory(String value) {
            this.directory = value;
            return this;
        }

        /**
         * Gameplay appearance options shared with `Media.exportStoryboardVideo`.
         */
        public Builder gameplay(GameplayOptions value) {
            this.gameplay = value;
            return this;
        }

        /**
         * Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
         * Omitting them uses NoMod for layer operations.
         */
        public Builder mods(List<String> value) {
            this.mods = value;
            return this;
        }

        /**
         * An optional group/node label for `Layer2d`/`Layer3d` operations.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
         */
        public Builder skinPath(String value) {
            this.skinPath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Layer2dHitobjectsCreateOptions build() {
            return new Layer2dHitobjectsCreateOptions(this);
        }
    }
}
