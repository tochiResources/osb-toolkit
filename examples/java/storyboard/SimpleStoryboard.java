package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;

import examples.Examples;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.CommandOptions;
import moe.tochi.osbtk.client.Layer2dSpriteCreateOptions;
import moe.tochi.osbtk.client.Node2dLoopOptions;
import moe.tochi.osbtk.client.Node2dTriggerOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import moe.tochi.osbtk.client.runtime.Animation2d;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Group;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Sample;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.client.runtime.Sprite2d;
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;

/** A runnable minimal storyboard authored through the scoped Java runtime client. */
final class SimpleStoryboard {
    public static void generate(Generator sb) throws ApiException {
        // ## Layers and sprites

        Layer2d background = sb.getLayer2d("Background");

        Sprite2d backdrop =
                background.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/bg.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        backdrop.move(0.0, new Vector2(320.0, 240.0));
        backdrop.fade(OsbEasing.OUT_QUAD, 0.0, 800.0, 0.0, 1.0);
        backdrop.scale(OsbEasing.OUT_SINE, 0.0, 4000.0, 1.05, 1.0);

        backdrop.move(
                OsbEasing.OUT_QUAD,
                0.0,
                4000.0,
                new Vector2(320.0, 245.0),
                new Vector2(320.0, 235.0));

        // The title pops in on the foreground layer.
        Layer2d foreground = sb.getLayer2d("Foreground");

        Sprite2d title =
                foreground.createSprite(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/title.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());

        title.move(0.0, new Vector2(320.0, 220.0));
        title.fade(OsbEasing.OUT_BACK, 500.0, 1200.0, 0.0, 1.0);
        title.scaleVec(0.0, new Vector2(0.8, 0.8));

        title.anchor(
                OsbEasing.OUT_QUAD,
                500.0,
                1200.0,
                new Vector2(0.0, 0.0),
                new Vector2(12.0, 6.0));

        // ## Loops and triggers

        // A looping pulse, then a trigger-group flash.
        title.startLoopGroup(
                Node2dLoopOptions.builder().count(3.0).startTime(1500.0).build());

        title.fade(OsbEasing.OUT_QUAD, 0.0, 250.0, 1.0, 0.35);
        title.fade(OsbEasing.IN_QUAD, 250.0, 500.0, 0.35, 1.0);
        title.endGroup();

        title.startTriggerGroup(
                Node2dTriggerOptions.builder()
                        .name("Passing")
                        .startTime(2500.0)
                        .endTime(3200.0)
                        .group(1)
                        .build());

        title.fade(OsbEasing.NONE, 0.0, 150.0, 1.0, 0.0);
        title.fade(OsbEasing.NONE, 150.0, 300.0, 0.0, 1.0);
        title.endGroup();

        // ## Animations and samples

        // A typed animation handle plus a typed sound sample.
        Animation2d particle =
                foreground.createAnimation(
                        Layer2dSpriteCreateOptions.builder()
                                .texturePath("sb/particle.png")
                                .frames(4)
                                .frameDelay(50.0)
                                .loopType(OsbLoopType.LOOP_FOREVER)
                                .origin(OsbOrigin.CENTRE)
                                .build());

        particle.move(0.0, new Vector2(160.0, 320.0));

        particle.move(
                OsbEasing.OUT_EXPO,
                0.0,
                3000.0,
                new Vector2(160.0, 320.0),
                new Vector2(500.0, 120.0));

        particle.scale(OsbEasing.IN_QUAD, 0.0, 3000.0, 1.0, 0.0);
        particle.additive(0.0, 3000.0);

        Sample sample =
                sb.getLayer("Foreground").createSample("audio/hit.wav", 2500.0, 80.0);

        sample.setExclude(false);

        // ## Groups

        // A nested group with a transform, reversed depth and custom indices.
        Layer group = sb.getLayer("Group");
        Group child = group.createGroup();
        child.rotate(OsbEasing.IN_OUT_SINE, 0.0, 1500.0, 0.0, 0.35);
        child.fade(OsbEasing.OUT_QUAD, 0.0, 1500.0, 1.0, 0.8);
        child.reverseDepth(true);
        child.addIndex(3.0);
        child.addIndex(-1.0);

        Sprite accent =
                child.createSprite(
                        "sb/accent.png", OsbOrigin.CENTRE, new Vector2(320.0, 360.0));

        accent.command(
                CommandOptions.builder()
                        .kind(CommandRequestKind.MOVE)
                        .startTime(0.0)
                        .endTime(1500.0)
                        .start(CommandValue.vector2(new Vector2(320.0, 360.0)))
                        .end(CommandValue.vector2(new Vector2(320.0, 300.0)))
                        .easing(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                        .build());
    }

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("simple-storyboard");

        try {
            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    sb -> {
                        SimpleStoryboard.generate(sb);

                        // ## Export and inspect

                        // Inspect the live model and helper-created handles.
                        Storyboard storyboard = sb.storyboard();
                        int spriteCount = sb.spriteCount();

                        DiagnosticReport report =
                                moe.tochi.osbtk.client.libraries.Diagnostics
                                        .diagnoseStoryboard(storyboard);

                        // Lossless `.osb` export from the live model.
                        OptimizeResult exported =
                                moe.tochi.osbtk.client.libraries.Optimize
                                        .optimizeStoryboard(
                                                OptimizeStoryboardOptions.builder()
                                                        .storyboard(storyboard)
                                                        .options(new OptimizeOptions())
                                                        .exportSettings(
                                                                new ExportSettings()
                                                                        .useFloatForTime(false)
                                                                        .numberPrecision(3))
                                                        .build());

                        ParseOsbResult parsed =
                                moe.tochi.osbtk.client.core.Parsing.parseOsb(exported.getOsb());

                        // Round-trip `.osu` text through the parser, and load it
                        // into the live generator context.
                        var beatmap = moe.tochi.osbtk.client.core.Parsing.parseOsu(Examples.OSU);
                        LoadBeatmapResult loaded = sb.loadBeatmap(Examples.OSU);
                        double beatmapCount = sb.beatmapCount();

                        // Write the generated `.osb` with the host filesystem.
                        Path outputPath = root.resolve("simple-storyboard.osb");
                        Files.writeString(outputPath, exported.getOsb());

                        System.out.println(
                                Examples.map(
                                        "outputFile", outputPath.getFileName().toString(),
                                        "sprites", spriteCount,
                                        "parsedSprites", parsed.getSpriteCount(),
                                        "parsedBeatmap", beatmap.getAudioFilename(),
                                        "loadedHitObjects", loaded.getHitObjects(),
                                        "beatmapCount", beatmapCount,
                                        "diagnostics",
                                                Examples.map(
                                                        "errors", report.getErrorCount(),
                                                        "warnings", report.getWarningCount()),

                                        "stats",
                                                Examples.map(
                                                        "commandsBefore",
                                                        exported.getStats().getCommandsBefore(),
                                                        "commandsAfter",
                                                        exported.getStats().getCommandsAfter()),

                                        "bytes", Files.size(outputPath)));
                    });
        } finally {
            Examples.removeDir(root);
        }
    }
}
