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
                    runtime -> {
                        Storyboard generated = runtime.generator().generate();
                        int layerHandle = runtime.generator().layerHandle("Foreground");
                        int groupHandle =
                                runtime.generator()
                                        .createGroup(
                                                GeneratorGroupOptions.builder()
                                                        .parent(new LayerHandle().layer(layerHandle))
                                                        .build());
                        int createdLayer = runtime.generator().createLayer("Lyrics", OsbLayer.OVERLAY);
                        int gotLayer = runtime.generator().getLayer("Lyrics");
                        int imported =
                                runtime.generator()
                                        .importOsb(
                                                "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n");
                        Storyboard storyboard = runtime.generator().storyboard();
                        int spriteCount = runtime.generator().spriteCount();
                        double audioDuration = runtime.generator().audioDuration();
                        double generatorFftFrequency = runtime.generator().getFftFrequency(1000.0);
                        Object mapset =
                                Examples.attempt(
                                        "Generator.loadMapset",
                                        () -> runtime.generator().loadMapset(root.toString()));
                        Object mapsetSummary =
                                mapset instanceof BeatmapsResult result
                                        ? Examples.map("count", result.getCount())
                                        : mapset;
                        Object mapsetFile =
                                Examples.attempt(
                                        "Generator.readMapsetFile",
                                        () -> runtime.generator().readMapsetFile("map.osu"));
                        Object mapsetBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getMapsetBitmap",
                                                () -> runtime.generator().getMapsetBitmap("bg.png")));
                        Object projectBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getProjectBitmap",
                                                () ->
                                                        runtime.generator()
                                                                .getProjectBitmap(projectFile.toString())));
                        Object anyBitmap =
                                bitmapSummary(
                                        Examples.attempt(
                                                "Generator.getBitmap",
                                                () ->
                                                        runtime.generator()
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
