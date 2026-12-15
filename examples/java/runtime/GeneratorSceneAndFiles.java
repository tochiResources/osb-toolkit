package runtime;

import java.nio.file.Files;
import java.nio.file.Path;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.GeneratorGroupOptions;
import moe.tochi.osbtk.model.BeatmapsResult;
import moe.tochi.osbtk.model.BitmapInfo;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Storyboard;
import shared.Examples;

/** Live generator scene operations and file-backed mapset/project queries. */
public final class GeneratorSceneAndFiles {
    private GeneratorSceneAndFiles() {}

    private static Object bitmapSummary(Object result) {
        if (result instanceof BitmapInfo info) {
            return Examples.map(
                    "found", info.getFound(),
                    "width", info.getWidth(),
                    "height", info.getHeight());
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("runtime-generator");
        try {
            Files.writeString(root.resolve("map.osu"), Examples.OSU);
            Path projectFile = root.resolve("project.txt");
            Files.writeString(projectFile, "project metadata");

            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    sb -> {
                        Storyboard generated = sb.generate();
                        int layerHandle = sb.getLayer("Foreground").handle();
                        int groupHandle =
                                sb
                                        .createGroup(
                                                GeneratorGroupOptions.builder()
                                                        .parent(new LayerHandle().layer(layerHandle))
                                                        .build())
                                        .handle();
                        int createdLayer = sb.getLayer("Lyrics", OsbLayer.OVERLAY).handle();
                        int gotLayer = sb.getLayer(createdLayer).handle();
                        int imported =
                                sb
                                        .importOsb(
                                                "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n");
                        Storyboard storyboard = sb.storyboard();
                        int spriteCount = sb.spriteCount();
                        double audioDuration = sb.audioDuration();
                        double generatorFftFrequency = sb.getFftFrequency(1000.0);
                        Object mapset =
                                Examples.attempt(
                                        "Generator.loadMapset",
                                        () -> sb.loadMapset(root.toString()));
                        Object mapsetSummary =
                                mapset instanceof BeatmapsResult result
                                        ? Examples.map("count", result.getCount())
                                        : mapset;
                        Object mapsetFile =
                                Examples.attempt(
                                        "Generator.readMapsetFile",
                                        () -> sb.readMapsetFile("map.osu"));
                        Object mapsetBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getMapsetBitmap",
                                                () -> sb.getMapsetBitmap("bg.png")));
                        Object projectBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getProjectBitmap",
                                                () ->
                                                        sb
                                                                .getProjectBitmap(projectFile.toString())));
                        Object anyBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getBitmap",
                                                () ->
                                                        sb
                                                                .getBitmap(projectFile.toString())));

                        System.out.println(
                                Examples.map(
                                        "generated", generated.getLayers().size(),
                                        "groupHandle", groupHandle,
                                        "layerHandle", layerHandle,
                                        "createdLayer", createdLayer,
                                        "gotLayer", gotLayer,
                                        "imported", imported,
                                        "storyboard", storyboard.getLayers().size(),
                                        "spriteCount", spriteCount,
                                        "audioDuration", audioDuration,
                                        "generatorFftFrequency", generatorFftFrequency,
                                        "mapset", mapsetSummary,
                                        "mapsetFile", mapsetFile,
                                        "mapsetBitmap", mapsetBitmap,
                                        "projectBitmap", projectBitmap,
                                        "anyBitmap", anyBitmap));
            });
        } finally {
            Examples.removeDir(root);
        }
    }
}
