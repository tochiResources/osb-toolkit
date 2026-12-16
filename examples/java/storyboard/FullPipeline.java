package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.client.Scene2dAddChildrenOptions;
import moe.tochi.osbtk.client.Scene2dCreateNodeOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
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
import moe.tochi.osbtk.model.World;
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

        Node2d root = moe.tochi.osbtk.client.libraries.Scene2d.createNode(
                Scene2dCreateNodeOptions.builder().name("root").layer(OsbLayer.FOREGROUND).build());
        Node2d backdrop = moe.tochi.osbtk.client.libraries.Scene2d.createSprite(
                Sprite2dCreateOptions.builder()
                        .texturePath("sb/bg.png")
                        .name("backdrop")
                        .origin(OsbOrigin.CENTRE)
                        .build());
        backdrop.transform(
                new Transform2d()
                        .position(new Channel2d(List.of(
                                new ChannelKeyframe(0.0, List.of(427.0, 240.0)),
                                new ChannelKeyframe(1000.0, List.of(427.0, 230.0)))))
                        .scale(new Channel2d(List.of(
                                new ChannelKeyframe(0.0, List.of(1.05, 1.05)),
                                new ChannelKeyframe(1000.0, List.of(1.0, 1.0)))))
                        .opacity(new Channel2d(List.of(new ChannelKeyframe(0.0, List.of(1.0))))));
        Node2d title = moe.tochi.osbtk.client.libraries.Scene2d.createSprite(
                Sprite2dCreateOptions.builder()
                        .texturePath("sb/title.png")
                        .name("title")
                        .origin(OsbOrigin.CENTRE)
                        .build());
        title.transform(
                new Transform2d()
                        .position(new Channel2d(List.of(new ChannelKeyframe(0.0, List.of(427.0, 220.0)))))
                        .opacity(new Channel2d(List.of(
                                new ChannelKeyframe(0.0, List.of(0.0)),
                                new ChannelKeyframe(500.0, List.of(1.0))))));
        Scene2d scene = moe.tochi.osbtk.client.libraries.Scene2d.addChildren(
                Scene2dAddChildrenOptions.builder()
                        .children(List.of(new Node2dChild(backdrop), new Node2dChild(title)))
                        .scene(new Scene2d().root(root))
                        .build());
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.addScene(
                TimelineContextAddSceneOptions.builder()
                        .timeline(timeline)
                        .scene(new Scene().scene2d(scene))
                        .build());

        World world = moe.tochi.osbtk.client.libraries.World.create(
                WorldCreateOptions.builder().name("pipeline-world").build());
        world = moe.tochi.osbtk.client.libraries.World.addTimeline(
                WorldAddTimelineOptions.builder().world(world).timeline(timeline).build());
        Storyboard storyboard = moe.tochi.osbtk.client.libraries.World.generate(
                WorldGenerateOptions.builder()
                        .world(world)
                        .options(new moe.tochi.osbtk.model.BakeOptions().startTime(0.0).endTime(1000.0))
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
