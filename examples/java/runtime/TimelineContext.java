package runtime;

import java.util.List;

import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
import moe.tochi.osbtk.client.WorldTimeOptions;
import moe.tochi.osbtk.client.Scene2dAddChildOptions;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.World;
import shared.Examples;

/** Runtime timeline context: mapset assignment, difficulty selection, timeline-hosted scenes and world baking. */
public final class TimelineContext {
    private TimelineContext() {}

    public static void main(String[] args) throws Exception {
        var easy = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace("Version:Normal", "Version:Easy"));
        var hard = moe.tochi.osbtk.client.core.Parsing.parseOsu(
                Examples.OSU.replace("Version:Normal", "Version:Hard").replace("0,500,4", "0,400,4"));

        var timeline = moe.tochi.osbtk.client.libraries.TimelineContext.create(
                TimelineContextCreateOptions.builder()
                        .name("runtime-timeline")
                        .startTime(0.0)
                        .endTime(4000.0)
                        .build());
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

        Node2d sprite = moe.tochi.osbtk.client.libraries.Scene2d.createSprite(
                Sprite2dCreateOptions.builder()
                        .texturePath("sb/dot.png")
                        .name("dot")
                        .origin(OsbOrigin.CENTRE)
                        .build());
        Scene2d scene = moe.tochi.osbtk.client.libraries.Scene2d.addChild(
                Scene2dAddChildOptions.builder()
                        .child(sprite)
                        .scene(new Scene2d().name("timeline-scene"))
                        .build());
        timeline = moe.tochi.osbtk.client.libraries.TimelineContext.addScene(
                TimelineContextAddSceneOptions.builder()
                        .timeline(timeline)
                        .scene(new Scene().scene2d(scene))
                        .build());

        World world = moe.tochi.osbtk.client.libraries.World.create(
                WorldCreateOptions.builder().name("timeline-world").build());
        world = moe.tochi.osbtk.client.libraries.World.addTimeline(
                WorldAddTimelineOptions.builder().world(world).timeline(timeline).build());
        ActiveItemResult activeTimeline = moe.tochi.osbtk.client.libraries.World.activeTimeline(
                WorldTimeOptions.builder().world(world).time(1000.0).build());
        Storyboard baked = moe.tochi.osbtk.client.libraries.World.generate(
                WorldGenerateOptions.builder()
                        .world(world)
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
                        "activeBeatmap", active.getBeatmap() != null ? active.getBeatmap().getVersion() : null,
                        "bpm", info.getBpm(),
                        "activeTimeline", Examples.map(
                                "found", activeTimeline.getFound(),
                                "name", activeTimeline.getName()),
                        "sprites", sprites));
    }
}
