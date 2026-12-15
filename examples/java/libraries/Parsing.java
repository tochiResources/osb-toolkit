package libraries;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.ExportOsuResult;
import moe.tochi.osbtk.model.OszManifest;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. */
public final class Parsing {
    private Parsing() {}

    private static Object archiveSummary(Object result) {
        if (result instanceof OszManifest manifest) {
            return manifest.getFiles();
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-parsing");
        try {
            Path osuPath = root.resolve("map.osu");
            Files.writeString(osuPath, Examples.OSU);
            Path oszPath = root.resolve("map.osz");
            Path oszDir = root.resolve("osz");
            Files.createDirectories(oszDir);

            Beatmap beatmap = moe.tochi.osbtk.client.core.Parsing.parseOsu(Examples.OSU);
            Object parsedFile =
                    Examples.attempt(
                            "Parsing.parseOsuFile",
                            () -> {
                                Beatmap parsed = moe.tochi.osbtk.client.core.Parsing.parseOsuFile(osuPath.toString());
                                return parsed.getTitle();
                            });
            ParseOsbResult parsedOsb = moe.tochi.osbtk.client.core.Parsing.parseOsb(Examples.OSB);
            PointListResult simplified =
                    moe.tochi.osbtk.client.core.Parsing.simplify(
                            List.of(
                                    new Vector2().x(0.0).y(0.0),
                                    new Vector2().x(1.0).y(0.05),
                                    new Vector2().x(2.0).y(0.0)),
                            0.1);
            ExportOsuResult exportedOsu = moe.tochi.osbtk.client.core.Parsing.exportOsu(beatmap);
            Object exportArchive =
                    archiveSummary(
                            Examples.attempt(
                                    "Parsing.exportOsz",
                                    () ->
                                            moe.tochi.osbtk.client.core.Parsing.exportOsz(
                                                    List.of(osuPath.toString()),
                                                    oszPath.toString())));
            Object importArchive =
                    archiveSummary(
                            Examples.attempt(
                                    "Parsing.importOsz",
                                    () ->
                                            moe.tochi.osbtk.client.core.Parsing.importOsz(
                                                    oszDir.toString(), oszPath.toString())));

            System.out.println(
                    Examples.map(
                            "audio", beatmap.getAudioFilename(),
                            "parsedFile", parsedFile,
                            "parsedOsb", parsedOsb.getSpriteCount(),
                            "simplified", simplified.getPoints().size(),
                            "exportedOsu", exportedOsu.getText().length(),
                            "importArchive", importArchive,
                            "exportArchive", exportArchive));
        } finally {
            Examples.removeDir(root);
        }
    }
}
