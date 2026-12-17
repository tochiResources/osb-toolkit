package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.api.DiagnosticsAPI;
import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.client.CommandOptions;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import moe.tochi.osbtk.client.runtime.Animation;
import moe.tochi.osbtk.client.runtime.Group;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sample;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** A runnable minimal storyboard authored through the scoped Java runtime client. */
final class SimpleStoryboard {
    public static void generate(Generator sb) throws ApiException {
        Layer background = sb.getLayer("Background");
        Sprite backdrop =
                background.createSprite(
                        "sb/bg.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(240.0));
        backdrop.fade(Easing.OUT_QUAD, 0.0, 800.0, 0.0, 1.0);
        backdrop.scale(Easing.OUT_SINE, 0.0, 4000.0, 1.05, 1.0);
        backdrop.move(
                Easing.OUT_QUAD,
                0.0,
                4000.0,
                new Vector2().x(320.0).y(245.0),
                new Vector2().x(320.0).y(235.0));

        Layer foreground = sb.getLayer("Foreground");
        Sprite title =
                foreground.createSprite(
                        "sb/title.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(220.0));
        title.fade(Easing.OUT_BACK, 500.0, 1200.0, 0.0, 1.0);
        title.scaleVec(0.0, new Vector2().x(0.8).y(0.8));
        title.anchor(
                Easing.OUT_QUAD,
                500.0,
                1200.0,
                new Vector2().x(0.0).y(0.0),
                new Vector2().x(12.0).y(6.0));

        // A looping pulse, then a trigger-group flash.
        title.startLoopGroup(1500.0, 3.0);
        title.fade(Easing.OUT_QUAD, 0.0, 250.0, 1.0, 0.35);
        title.fade(Easing.IN_QUAD, 250.0, 500.0, 0.35, 1.0);
        title.endGroup();

        title.startTriggerGroup("Passing", 2500.0, 3200.0, 1);
        title.fade(Easing.NONE, 0.0, 150.0, 1.0, 0.0);
        title.fade(Easing.NONE, 150.0, 300.0, 0.0, 1.0);
        title.endGroup();

        // A typed animation handle plus a typed sound sample.
        Animation particle =
                foreground.createAnimation(
                        CreateAnimationOptions.builder()
                                .path("sb/particle.png")
                                .frames(4)
                                .frameDelay(50.0)
                                .loopType(OsbLoopType.LOOP_FOREVER)
                                .origin(OsbOrigin.CENTRE)
                                .position(new Vector2().x(160.0).y(320.0))
                                .build());
        SpriteInfo particleInfo = particle.info();
        Sprite particleSprite =
                sb.sprite(particleInfo.getLayer(), particleInfo.getSprite());
        particleSprite.move(
                Easing.OUT_EXPO,
                0.0,
                3000.0,
                new Vector2().x(160.0).y(320.0),
                new Vector2().x(500.0).y(120.0));
        particleSprite.scale(Easing.IN_QUAD, 0.0, 3000.0, 1.0, 0.0);
        particleSprite.additive(0.0, 3000.0);
        Sample sample = foreground.createSample("audio/hit.wav", 2500.0, 80.0);
        sample.setExclude(false);

        // A nested group with a transform, reversed depth and custom indices.
        Layer group = sb.getLayer("Group");
        Group child = group.createGroup();
        child.rotate(Easing.IN_OUT_SINE, 0.0, 1500.0, 0.0, 0.35);
        child.fade(Easing.OUT_QUAD, 0.0, 1500.0, 1.0, 0.8);
        child.reverseDepth(true);
        child.addIndex(3.0);
        child.addIndex(-1.0);
        Sprite accent =
                child.createSprite(
                        "sb/accent.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(360.0));
        accent.command(
                CommandOptions.builder()
                        .kind(CommandRequestKind.MOVE)
                        .startTime(0.0)
                        .endTime(1500.0)
                        .easing(Easing.NONE)
                        .start(CommandValue.vector2(new Vector2().x(320.0).y(360.0)))
                        .end(CommandValue.vector2(new Vector2().x(320.0).y(300.0)))
                        .cubicBezier(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                        .build());
    }

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("simple-storyboard");
        try {
            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    sb -> {
                        SimpleStoryboard.generate(sb);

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
                        ParseOsbResult parsed = moe.tochi.osbtk.client.core.Parsing.parseOsb(exported.getOsb());

                        // Round-trip `.osu` text through the parser, and load it
                        // into the live generator context.
                        var beatmap = moe.tochi.osbtk.client.core.Parsing.parseOsu(Examples.OSU);
                        LoadBeatmapResult loaded =
                                sb.loadBeatmap(Examples.OSU);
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
