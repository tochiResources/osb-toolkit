package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.GameplayOptions;
import moe.tochi.osbtk.model.ReplayMode;
import java.util.List;
import java.util.Map;

/**
 * Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
 */
public final class Layer3dAutopilotCursorCreateOptions {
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
     * Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
     * Omitting them uses NoMod for layer operations.
     */
    public final List<String> mods;
    /**
     * An optional group/node label for `Layer2d`/`Layer3d` operations.
     */
    public final String name;
    /**
     * How the cursor replay is produced when no `replayPath` is given
     * (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     */
    public final ReplayMode replayMode;
    /**
     * An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     */
    public final String replayPath;
    /**
     * A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    public final String skinPath;

    private Layer3dAutopilotCursorCreateOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.directory = builder.directory;
        this.gameplay = builder.gameplay;
        this.mods = builder.mods;
        this.name = builder.name;
        this.replayMode = builder.replayMode;
        this.replayPath = builder.replayPath;
        this.skinPath = builder.skinPath;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions() {
        this.beatmap = null;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.replayMode = null;
        this.replayPath = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.replayMode = null;
        this.replayPath = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.replayMode = null;
        this.replayPath = replayPath;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = null;
        this.mods = null;
        this.name = null;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = null;
        this.name = null;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.skinPath = null;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath) {
        this.beatmap = beatmap;
        this.directory = null;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.skinPath = skinPath;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory) {
        this.beatmap = beatmap;
        this.directory = directory;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = null;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.skinPath = skinPath;
    }

    /**
     * Creates options for `Layer3dAutopilotCursorCreateOptions` with positional values.
     */
    public Layer3dAutopilotCursorCreateOptions(Beatmap beatmap, String replayPath, ReplayMode replayMode, GameplayOptions gameplay, List<String> mods, String skinPath, String directory, String name) {
        this.beatmap = beatmap;
        this.directory = directory;
        this.gameplay = gameplay;
        this.mods = mods;
        this.name = name;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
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
     * Builder for {@link Layer3dAutopilotCursorCreateOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;
        private String directory;
        private GameplayOptions gameplay;
        private List<String> mods;
        private String name;
        private ReplayMode replayMode;
        private String replayPath;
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
         * Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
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
         * How the cursor replay is produced when no `replayPath` is given
         * (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
         */
        public Builder replayMode(ReplayMode value) {
            this.replayMode = value;
            return this;
        }

        /**
         * An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
         */
        public Builder replayPath(String value) {
            this.replayPath = value;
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
        public Layer3dAutopilotCursorCreateOptions build() {
            return new Layer3dAutopilotCursorCreateOptions(this);
        }
    }
}
