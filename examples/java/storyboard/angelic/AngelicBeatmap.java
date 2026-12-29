package storyboard.angelic;

import java.nio.file.Path;

/** Fixture mapset location for the Angelic Layer pipeline. */
final class AngelicBeatmap {
    private AngelicBeatmap() {}

    static final String MAPSET_DIRECTORY =
            Path.of("fixtures", "storyboards", "2301567").toAbsolutePath().normalize().toString();
}
