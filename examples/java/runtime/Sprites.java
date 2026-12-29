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
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.SpriteState;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Sprite commands, loop/trigger groups, state queries and command editing. */
public final class Sprites {
    private Sprites() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                sb -> {
                    Layer foreground =
                            sb.getLayer("Foreground");

                    // Create a sprite on the Foreground layer, centred on the playfield.
                    Sprite sprite =
                            foreground.createSprite(
                                    "sb/dot.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(240.0));

                    SpriteInfo baseInfo = sprite.info();

                    // `command` is the generic form: a command kind, easing, start/end times and
                    // typed start/end values.
                    sprite.command(
                            CommandOptions.builder()
                                    .kind(CommandRequestKind.MOVE)
                                    .startTime(0.0)
                                    .endTime(1000.0)
                                    .easing(OsbEasing.OUT_QUAD)
                                    .start(CommandValue.vector2(new Vector2().x(0.0).y(0.0)))
                                    .end(CommandValue.vector2(new Vector2().x(100.0).y(0.0)))
                                    .build());

                    sprite.command(
                            CommandOptions.builder()
                                    .kind(CommandRequestKind.FADE)
                                    .startTime(0.0)
                                    .endTime(1000.0)
                                    .start(CommandValue.scalar(0.0))
                                    .end(CommandValue.scalar(1.0))
                                    .easing(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                                    .build());

                    sprite.move(
                            OsbEasing.OUT_QUAD,
                            0.0,
                            1000.0,
                            new Vector2().x(0.0).y(0.0),
                            new Vector2().x(200.0).y(0.0));

                    sprite.moveX(0.0, 10.0);
                    sprite.moveY(0.0, 20.0);
                    sprite.scale(0.0, 1.2);

                    sprite.scaleVec(
                            OsbEasing.NONE,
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
                    sprite.parameter(OsbEasing.NONE, 0.0, 500.0, ParameterType.ADDITIVE);

                    // Loop and trigger groups: the commands added until `endGroup` belong to the
                    // group, timed relative to its start.
                    sprite.startLoopGroup(1000.0, 2.0);
                    sprite.fade(0.0, 1.0);
                    sprite.endGroup();
                    sprite.startTriggerGroup("Passing", 1000.0, 2000.0, 1);
                    sprite.fade(0.0, 1.0);
                    sprite.endGroup();

                    // Read the sprite back: its state at a time, metadata, commands, command
                    // statistics and the time range they cover.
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

                    // Edit the sprite itself: its initial state, name and export flag, then write
                    // it as `.osb` text.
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
                                                    new ExportSettings().numberPrecision(3))
                                            .build());

                    // Remove the fade commands inside a time window (cutting the ones that cross
                    // it), then every command.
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
