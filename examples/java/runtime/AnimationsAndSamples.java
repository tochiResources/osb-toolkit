package runtime;

import java.util.List;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.runtime.Animation;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sample;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.FrameIndexResult;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SampleInfo;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.Vector2;
import shared.Examples;

/** Typed Animation and Sample handles: helpers, metadata and class guards. */
public final class AnimationsAndSamples {
    private AnimationsAndSamples() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                runtime -> {
                    Layer foreground =
                            new Layer(
                                    runtime.layer(),
                                    runtime.sprite(),
                                    runtime.generator().layerHandle("Foreground"));

                    Animation animation =
                            foreground.createAnimation(
                                    CreateAnimationOptions.builder()
                                            .path("sb/frame.png")
                                            .frames(4)
                                            .frameDelay(50.0)
                                            .loopType(OsbLoopType.LOOP_FOREVER)
                                            .origin(OsbOrigin.CENTRE)
                                            .position(new Vector2().x(100.0).y(100.0))
                                            .build());
                    double animationEnd = animation.endTime();
                    FrameIndexResult animationFrame = animation.frameAt(100.0);
                    SpriteInfo animationInfo = animation.info();
                    double loopDuration = animation.loopDuration();
                    String texturePath = animation.texturePathAt(100.0);

                    Sample sample = foreground.createSample("audio/hit.wav", 500.0, 80.0);
                    SampleInfo sampleInfo = sample.info();
                    sample.setExclude(false);
                    String sampleLine = sample.writeOsb(new ExportSettingsInput().numberPrecision(2));
                    Sample sample2 = sample.create("audio/hit.wav", 750.0, 70.0, "Foreground");
                    List<Boolean> guards =
                            List.of(
                                    Animation.instanceOf(animation),
                                    Sample.instanceOf(sample),
                                    Sprite.instanceOf(animation),
                                    Sample.instanceOf(sample2));

                    System.out.println(
                            Examples.map(
                                    "animation",
                                            Examples.map(
                                                    "end", animationEnd,
                                                    "frame", animationFrame.getFrame(),
                                                    "info", animationInfo.getName(),
                                                    "loopDuration", loopDuration,
                                                    "texturePath", texturePath),
                                    "sample",
                                            Examples.map(
                                                    "info", sampleInfo.getPath(),
                                                    "line", sampleLine),
                                    "guards", guards));
        });
    }
}
