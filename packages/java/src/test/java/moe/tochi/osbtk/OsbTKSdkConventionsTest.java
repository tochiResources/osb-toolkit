package moe.tochi.osbtk;

import static org.junit.jupiter.api.Assertions.assertEquals;

import moe.tochi.osbtk.client.core.OsuPlayfield;
import moe.tochi.osbtk.client.core.StoryboardField;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;
import org.junit.jupiter.api.Test;

class OsbTKSdkConventionsTest {

    @Test
    void exposesStoryboardFieldAndPlayfieldConventions() throws Exception {
        Vector2 compact = StoryboardField.SizeCompact;
        assertEquals(640.0, compact.getX());
        assertEquals(480.0, compact.getY());
        Vector2 widescreen = StoryboardField.SizeWidescreen;
        assertEquals(854.0, widescreen.getX());
        assertEquals(480.0, widescreen.getY());
        Box2 bounds = StoryboardField.BoundsWidescreen;
        assertEquals(-107.0, bounds.getMin().getX());
        assertEquals(747.0, bounds.getMax().getX());

        Vector2 playfield = OsuPlayfield.Size;
        assertEquals(512.0, playfield.getX());
        assertEquals(384.0, playfield.getY());
        Vector2 storyboard = OsuPlayfield.StoryboardSize;
        assertEquals(640.0, storyboard.getX());
        assertEquals(480.0, storyboard.getY());
        Vector2 storyboardWidescreen = OsuPlayfield.StoryboardWidescreenSize;
        assertEquals(854.0, storyboardWidescreen.getX());
        assertEquals(480.0, storyboardWidescreen.getY());
        Vector2 offset = OsuPlayfield.StoryboardOffset;
        assertEquals(64.0, offset.getX());
        assertEquals(56.0, offset.getY());
        assertEquals(6.4, OsuPlayfield.HitobjectStackingOffset, 1e-9);
        assertEquals(64.0, OsuPlayfield.ObjectRadius);
        Box2 widescreenBounds = OsuPlayfield.StoryboardWidescreenBounds;
        assertEquals(-107.0, widescreenBounds.getMin().getX());
        assertEquals(747.0, widescreenBounds.getMax().getX());

        Vector2 opOffset = OsuPlayfield.getStoryboardOffset();
        assertEquals(64.0, opOffset.getX());
        assertEquals(56.0, opOffset.getY());
        assertEquals(6.4, OsuPlayfield.getHitobjectStackingOffset(), 1e-9);
        assertEquals(854.0, StoryboardField.getSizeWidescreen().getX());

        assertEquals(854.0, osb.StoryboardField.SizeWidescreen.getX());
        assertEquals(64.0, osb.OsuPlayfield.StoryboardOffset.getX());
        assertEquals(6.4, osb.OsuPlayfield.HitobjectStackingOffset, 1e-9);
    }
}
