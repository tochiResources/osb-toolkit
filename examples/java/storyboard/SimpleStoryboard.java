package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.Runtime;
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
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.StartTriggerGroupRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** A runnable minimal storyboard authored through the scoped Java runtime client. */
final class SimpleStoryboard {
    private static Layer boundLayer(Runtime runtime, String name) throws ApiException {
        return new Layer(
                runtime.layer(), runtime.sprite(), runtime.generator().layerHandle(name));
    }

    public static void generate(Runtime runtime) throws ApiException {
        Layer background = boundLayer(runtime, "Background");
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

        Layer foreground = boundLayer(runtime, "Foreground");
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

        SpriteInfo titleInfo = title.info();
        runtime.sprite()
                .startTriggerGroup(
                        new StartTriggerGroupRequest()
                                .name("Passing")
                                .startTime(2500.0)
                                .endTime(3200.0)
                                .group(1)
                                .layer(titleInfo.getLayer())
                                .sprite(titleInfo.getSprite()));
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
                new Sprite(runtime.sprite(), particleInfo.getLayer(), particleInfo.getSprite());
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
        Layer group = boundLayer(runtime, "Group");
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
                        .kind("move")
                        .startTime(0.0)
                        .endTime(1500.0)
                        .easing(Easing.NONE)
                        .start(Map.of("x", 320.0, "y", 360.0))
                        .end(Map.of("x", 320.0, "y", 300.0))
                        .cubicBezier(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                        .build());
    }

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("simple-storyboard");
        try {
            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    runtime -> {
                        SimpleStoryboard.generate(runtime);

                        // Inspect the live model and helper-created handles.
                        Storyboard storyboard = runtime.generator().storyboard();
                        int spriteCount = runtime.generator().spriteCount();
                        DiagnosticReport report =
                                new moe.tochi.osbtk.client.libraries.Diagnostics(
                                                new DiagnosticsAPI(Examples.statelessClient()))
                                        .diagnoseStoryboard(storyboard);

                        // Lossless `.osb` export from the live model.
                        OptimizeResult exported =
                                new moe.tochi.osbtk.client.libraries.Optimize(
                                                new OptimizeAPI(Examples.statelessClient()))
                                        .optimizeStoryboard(
                                                OptimizeStoryboardOptions.builder()
                                                        .storyboard(storyboard)
                                                        .options(new OptimizeOptionsInput())
                                                        .exportSettings(
                                                                new ExportSettingsInput()
                                                                        .useFloatForTime(false)
                                                                        .numberPrecision(3))
                                                        .build());
                        ParseOsbResult parsed = osb.Parsing.parseOsb(exported.getOsb());

                        // Round-trip `.osu` text through the parser, and load it
                        // into the live generator context.
                        var beatmap = osb.Parsing.parseOsu(Examples.OSU);
                        LoadBeatmapResult loaded =
                                runtime.generator().loadBeatmap(Examples.OSU);
                        double beatmapCount = runtime.generator().beatmapCount();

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
