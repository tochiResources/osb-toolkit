package runtime;

import java.util.List;

import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
import moe.tochi.osbtk.client.WorldTimeOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimelineContextInfo;
import examples.Examples;

/** Runtime timeline context: mapset assignment, difficulty selection, timeline-hosted scenes and world baking. */
public final class TimelineContext {
    private TimelineContext() {}

    public static void main(String[] args) throws Exception {
        var easy = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace("Version:Normal", "Version:Easy"));

        var hard = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace(
                        "Version:Normal", "Version:Hard").replace("0,500,4", "0,400,4"));

        var timeline = moe.tochi.osbtk.client.libraries.TimelineContext.create(
                TimelineContextCreateOptions.builder()
                        .name("runtime-timeline")
                        .startTime(0.0)
                        .endTime(4000.0)
                        .build());

        // Assign a mapset to the timeline and select the difficulty its queries read.
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.assignMapset(
                TimelineContextAssignMapsetOptions.builder()
                        .timeline(timeline)
                        .mapset(new Mapset().name("demo-mapset").beatmaps(List.of(easy, hard)))
                        .select(true)
                        .build());

        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.selectDifficulty(
                TimelineContextSelectDifficultyOptions.builder()
                        .timeline(timeline)
                        .difficulty("Hard")
                        .build());

        var active = moe.tochi.osbtk.client.libraries.TimelineContext.activeBeatmap(timeline);

        TimelineContextInfo info = moe.tochi.osbtk.client.libraries.TimelineContext.contextInfo(
                TimelineContextTimeOptions.builder().timeline(timeline).time(1000.0).build());

        Scene2d scene;

        try (moe.tochi.osbtk.client.runtime.Scene2d sceneClient =
                new moe.tochi.osbtk.client.runtime.Scene2d()) {
            moe.tochi.osbtk.client.runtime.Node2d root =
                    sceneClient.createNode(Node2dCreateOptions.builder().build());

            moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                    sceneClient.getLayer2d("main").createSprite(
                            "sb/dot.png", OsbOrigin.CENTRE, "dot");

            try (moe.tochi.osbtk.client.runtime.Object2d rootObject =
                    new moe.tochi.osbtk.client.runtime.Object2d(root.value())) {
                moe.tochi.osbtk.client.runtime.Object2d withChild =
                        rootObject.addChild(Examples.asModel(sprite.value(), Node2d.class));

                Node2d rootModel = Examples.asModel(withChild.value(), Node2d.class);

                scene =
                        new Scene2d()
                                .name("timeline-scene")
                                .root(rootModel);
            }
        }

        // Timelines host scenes, and worlds host timelines.
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.addScene(
                TimelineContextAddSceneOptions.builder()
                        .timeline(timeline)
                        .scene(new Scene().scene2d(scene))
                        .build());

        try (Generator generator = new Generator();
                moe.tochi.osbtk.client.runtime.World world =
                        generator.createWorld(
                                WorldCreateOptions.builder()
                                        .name("timeline-world")
                                        .build())) {
            moe.tochi.osbtk.client.runtime.World withTimeline =
                    world.addTimeline(
                            WorldAddTimelineOptions.builder().timeline(timeline).build());

            ActiveItemResult activeTimeline =
                    withTimeline.activeTimeline(
                            WorldTimeOptions.builder().time(1000.0).build());

            // Generate the world, then reduce the generated commands.
            Storyboard baked =
                    withTimeline.generate(
                            WorldGenerateOptions.builder()
                                    .options(new BakeOptions().startTime(0.0).endTime(0.0))
                                    .build());

            int sprites = baked.getLayers().stream()
                    .mapToInt(layer -> layer.getSprites().size())
                    .sum();

            System.out.println(
                    Examples.map(
                            "timeline", timeline.getName(),
                            "mapset", info.getActiveMapset(),
                            "difficulty", info.getActiveDifficulty(),
                            "activeBeatmap",
                            active.getBeatmap() != null ? active.getBeatmap().getVersion() : null,
                            "bpm", info.getBpm(),
                            "activeTimeline", Examples.map(
                                    "found", activeTimeline.getFound(),
                                    "name", activeTimeline.getName()),

                            "sprites", sprites));
        }
    }
}
