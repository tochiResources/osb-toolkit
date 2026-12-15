package runtime;

import java.util.Map;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.CommandOptions;
import moe.tochi.osbtk.client.SpriteBoundsOptions;
import moe.tochi.osbtk.client.SpriteClearCommandsOptions;
import moe.tochi.osbtk.client.SpriteInitialStateOptions;
import moe.tochi.osbtk.client.SpriteWriteOsbOptions;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.SpriteState;
import moe.tochi.osbtk.model.StartTriggerGroupRequest;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector2;
import shared.Examples;

/** Sprite commands, loop/trigger groups, state queries and command editing. */
public final class Sprites {
    private Sprites() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                runtime -> {
                    Layer foreground =
                            new Layer(
                                    runtime.layer(),
                                    runtime.sprite(),
                                    runtime.generator().layerHandle("Foreground"));
                    Sprite sprite =
                            foreground.createSprite(
                                    "sb/dot.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(240.0));
                    SpriteInfo baseInfo = sprite.info();

                    sprite.command(
                            CommandOptions.builder()
                                    .kind("move")
                                    .startTime(0.0)
                                    .endTime(1000.0)
                                    .easing(Easing.OUT_QUAD)
                                    .start(Map.of("x", 0.0, "y", 0.0))
                                    .end(Map.of("x", 100.0, "y", 0.0))
                                    .build());
                    sprite.command(
                            CommandOptions.builder()
                                    .kind("fade")
                                    .startTime(0.0)
                                    .endTime(1000.0)
                                    .easing(Easing.NONE)
                                    .start(0.0)
                                    .end(1.0)
                                    .cubicBezier(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                                    .build());
                    sprite.move(
                            Easing.OUT_QUAD,
                            0.0,
                            1000.0,
                            new Vector2().x(0.0).y(0.0),
                            new Vector2().x(200.0).y(0.0));
                    sprite.moveX(0.0, 10.0);
                    sprite.moveY(0.0, 20.0);
                    sprite.scale(0.0, 1.2);
                    sprite.scaleVec(
                            Easing.NONE,
                            0.0,
                            1000.0,
                            new Vector2().x(1.0).y(1.0),
                            new Vector2().x(2.0).y(2.0));
                    sprite.rotate(0.0, 0.5);
                    sprite.fade(0.0, 1.0);
                    sprite.color(0.0, new Color4().r(1.0).g(1.0).b(1.0).a(1.0));
                    sprite.colorHsb(0.0, new Color4().r(1.0).g(0.0).b(0.0).a(1.0));
                    sprite.anchor(0.0, new Vector2().x(10.0).y(10.0));
                    sprite.additive(0.0, 500.0);
                    sprite.flipH(0.0, 500.0);
                    sprite.flipV(0.0, 500.0);
                    sprite.parameter(Easing.NONE, 0.0, 500.0, ParameterType.ADDITIVE);
                    sprite.startLoopGroup(1000.0, 2.0);
                    sprite.fade(0.0, 1.0);
                    sprite.endGroup();
                    runtime.sprite()
                            .startTriggerGroup(
                                    new StartTriggerGroupRequest()
                                            .name("Passing")
                                            .startTime(1000.0)
                                            .endTime(2000.0)
                                            .group(1)
                                            .layer(baseInfo.getLayer())
                                            .sprite(baseInfo.getSprite()));
                    sprite.fade(0.0, 1.0);
                    sprite.endGroup();

                    SpriteState state = sprite.stateAt(500.0);
                    SpriteInfo spriteInfo = sprite.info();
                    SpriteCommandsResult spriteCommands = sprite.commands();
                    SpriteCommandStats spriteStats = sprite.commandStats();
                    TimeRangeResult spriteTimeRange = sprite.timeRange();
                    boolean active = sprite.isActive(500.0);
                    boolean inBounds =
                            sprite.inScreenBounds(
                                    SpriteBoundsOptions.builder()
                                            .size(new Vector2().x(100.0).y(100.0))
                                            .time(500.0)
                                            .build());
                    SpriteInfo initialState =
                            sprite.setInitialState(
                                    SpriteInitialStateOptions.builder()
                                            .name("Dot")
                                            .position(new Vector2().x(320.0).y(240.0))
                                            .exclude(false)
                                            .build());
                    sprite.setName("DotRenamed");
                    sprite.setExclude(false);
                    String osbText =
                            sprite.writeOsb(
                                    SpriteWriteOsbOptions.builder()
                                            .exportSettings(
                                                    new ExportSettingsInput().numberPrecision(3))
                                            .build());
                    sprite.clearCommands(
                            SpriteClearCommandsOptions.builder()
                                    .kind(StoryboardCommandKind.FADE)
                                    .cleanCut(true)
                                    .fromTime(0.0)
                                    .toTime(500.0)
                                    .build());
                    sprite.clearAllCommands();

                    Vector2 anchor = sprite.stateAt(0.0).getAnchor();
                    sprite.anchor(0.0, anchor);
                    SpriteState at = sprite.stateAt(0.0);

                    System.out.println(
                            Examples.map(
                                    "state", state.getPosition(),
                                    "info", spriteInfo.getName(),
                                    "commands", spriteCommands.getCommands().size(),
                                    "stats", spriteStats.getCommandCount(),
                                    "timeRange",
                                            Examples.map(
                                                    "start", spriteTimeRange.getStart(),
                                                    "end", spriteTimeRange.getEnd()),
                                    "active", active,
                                    "inBounds", inBounds,
                                    "initialState", initialState.getName(),
                                    "writeOsbBytes", osbText.length(),
                                    "anchor", anchor,
                                    "positionAt", at.getPosition(),
                                    "scaleAt", at.getScale(),
                                    "rotateAt", at.getRotation(),
                                    "opacityAt", at.getOpacity(),
                                    "colorAt", at.getColor(),
                                    "additiveAt", at.getAdditive(),
                                    "flipHAt", at.getFlipH(),
                                    "flipVAt", at.getFlipV()));
        });
    }
}
