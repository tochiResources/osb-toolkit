package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.Transform2d;
import shared.Examples;

/** End-to-end storyboard pipeline from beatmap input to validated `.osb` output. */
public final class FullPipeline {
    private FullPipeline() {}

    public static void main(String[] args) throws Exception {
        var easy = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace("Version:Normal", "Version:Easy"));
        var hard = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace("Version:Normal", "Version:Hard").replace("0,500,4", "0,400,4"));

        var timeline = moe.tochi.osbtk.client.libraries.TimelineContext.create(
                TimelineContextCreateOptions.builder()
                        .name("full-pipeline")
                        .startTime(0.0)
                        .endTime(1000.0)
                        .build());
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.assignMapset(
                TimelineContextAssignMapsetOptions.builder()
                        .timeline(timeline)
                        .mapset(new Mapset().name("pipeline-mapset").beatmaps(List.of(easy, hard)))
                        .select(true)
                        .build());
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.selectDifficulty(
                TimelineContextSelectDifficultyOptions.builder()
                        .timeline(timeline)
                        .difficulty("Hard")
                        .build());
        var activeBeatmap = moe.tochi.osbtk.client.libraries.TimelineContext.activeBeatmap(timeline);
        TimelineContextInfo info = moe.tochi.osbtk.client.libraries.TimelineContext.contextInfo(
                TimelineContextTimeOptions.builder().timeline(timeline).time(500.0).build());

        Scene2d scene;
        try (moe.tochi.osbtk.client.runtime.Scene2d sceneClient =
                new moe.tochi.osbtk.client.runtime.Scene2d()) {
            moe.tochi.osbtk.client.runtime.Node2d root =
                    sceneClient.createNode(
                            Node2dCreateOptions.builder()
                                    .name("root")
                                    .layer(OsbLayer.FOREGROUND)
                                    .build());
            moe.tochi.osbtk.client.runtime.Sprite2d backdropClient =
                    sceneClient.createSprite(
                            Sprite2dCreateOptions.builder()
                                    .texturePath("sb/bg.png")
                                    .name("backdrop")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            Node2d backdrop = Examples.asModel(backdropClient.value(), Node2d.class);
            backdrop.transform(
                    new Transform2d()
                            .position(new Channel2d(List.of(
                                    new ChannelKeyframe(0.0, List.of(427.0, 240.0)),
                                    new ChannelKeyframe(1000.0, List.of(427.0, 230.0)))))
                            .scale(new Channel2d(List.of(
                                    new ChannelKeyframe(0.0, List.of(1.05, 1.05)),
                                    new ChannelKeyframe(1000.0, List.of(1.0, 1.0)))))
                            .opacity(new Channel2d(List.of(new ChannelKeyframe(0.0, List.of(1.0))))));
            moe.tochi.osbtk.client.runtime.Sprite2d titleClient =
                    sceneClient.createSprite(
                            Sprite2dCreateOptions.builder()
                                    .texturePath("sb/title.png")
                                    .name("title")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            Node2d title = Examples.asModel(titleClient.value(), Node2d.class);
            title.transform(
                    new Transform2d()
                            .position(new Channel2d(List.of(new ChannelKeyframe(0.0, List.of(427.0, 220.0)))))
                            .opacity(new Channel2d(List.of(
                                    new ChannelKeyframe(0.0, List.of(0.0)),
                                    new ChannelKeyframe(500.0, List.of(1.0))))));
            try (moe.tochi.osbtk.client.runtime.Object2d rootObject =
                    new moe.tochi.osbtk.client.runtime.Object2d(root.value())) {
                moe.tochi.osbtk.client.runtime.Object2d withChildren =
                        rootObject.addChildren(
                                List.of(new Node2dChild(backdrop), new Node2dChild(title)));
                scene =
                        new Scene2d()
                                .root(
                                        Examples.asModel(
                                                withChildren.value(), Node2d.class));
            }
        }
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.addScene(
                TimelineContextAddSceneOptions.builder()
                        .timeline(timeline)
                        .scene(new Scene().scene2d(scene))
                        .build());

        try (Generator generator = new Generator();
                moe.tochi.osbtk.client.runtime.World world =
                        generator.createWorld(
                                WorldCreateOptions.builder()
                                        .name("pipeline-world")
                                        .build())) {
            moe.tochi.osbtk.client.runtime.World withTimeline =
                    world.addTimeline(
                            WorldAddTimelineOptions.builder().timeline(timeline).build());
            Storyboard storyboard =
                    withTimeline.generate(
                            WorldGenerateOptions.builder()
                                    .options(
                                            new BakeOptions()
                                                    .startTime(0.0)
                                                    .endTime(1000.0))
                                    .build());
            var report = moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseStoryboard(storyboard);
            var exported = moe.tochi.osbtk.client.libraries.Optimize.optimizeStoryboard(
                    moe.tochi.osbtk.client.OptimizeStoryboardOptions.builder()
                            .storyboard(storyboard)
                            .options(new moe.tochi.osbtk.model.OptimizeOptions())
                            .exportSettings(new ExportSettings().useFloatForTime(false).numberPrecision(3))
                            .build());
            var parsed = moe.tochi.osbtk.client.core.Parsing.parseOsb(exported.getOsb());

            Path rootDir = Examples.createTempRoot("full-pipeline");
            try {
                Path outputPath = rootDir.resolve("full-pipeline.osb");
                Files.writeString(outputPath, exported.getOsb());
                int sprites = storyboard.getLayers().stream()
                        .mapToInt(layer -> layer.getSprites().size())
                        .sum();
                System.out.println(
                        Examples.map(
                                "difficulty", info.getActiveDifficulty(),
                                "activeBeatmap", activeBeatmap.getBeatmap() != null ? activeBeatmap.getBeatmap().getVersion() : null,
                                "bpm", info.getBpm(),
                                "layers", storyboard.getLayers().size(),
                                "sprites", sprites,
                                "parsedSprites", parsed.getSpriteCount(),
                                "diagnostics", Examples.map(
                                        "errors", report.getErrorCount(),
                                        "warnings", report.getWarningCount()),
                                "commandsBefore", exported.getStats().getCommandsBefore(),
                                "commandsAfter", exported.getStats().getCommandsAfter(),
                                "bytes", Files.size(outputPath)));
            } finally {
                Examples.removeDir(rootDir);
            }
        }
    }
}
