package moe.tochi.osbtk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.Vector2;
import org.junit.jupiter.api.Test;

class OsbTKSdkOverloadsTest {

    @Test
    void acceptsPositionalOverloads() throws Exception {
        CreateSpriteOptions options = new CreateSpriteOptions("sb/dot.png", OsbOrigin.CENTRE);
        assertEquals("sb/dot.png", options.path);
        assertEquals(OsbOrigin.CENTRE, options.origin);

        CreateSpriteRequest request = new CreateSpriteRequest(OsbOrigin.CENTRE, "sb/dot.png");
        assertEquals("sb/dot.png", request.getPath());

        Vector2 vector = new Vector2(1.0, 2.0);
        assertEquals(1.0, vector.getX());
        assertEquals(2.0, vector.getY());

        Storyboard custom =
                osb.Storyboarding.createStoryboard(
                        800,
                        600,
                        sb -> {
                            sb.getLayer("Foreground")
                                    .createSprite(options.path, options.origin);
                        });
        assertNotNull(custom.getLayers());
        assertTrue(
                custom.getLayers().stream()
                        .anyMatch(layer -> "Foreground".equals(layer.getIdentifier())));

        osb.Storyboarding.createStoryboard(
                640,
                sb -> sb.getLayer("Background").createSprite("sb/width.png", OsbOrigin.CENTRE));
    }
}
