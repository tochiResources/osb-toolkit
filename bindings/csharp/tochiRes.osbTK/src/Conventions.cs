#nullable disable
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

public static partial class osb
{
    /// <summary>osu! storyboard field conventions.</summary>
    public static class StoryboardField
    {
        /// <summary>The compact 4:3 storyboard canvas size (640x480).</summary>
        public static Model.Vector2 SizeCompact => global::tochiRes.osbTK.Client.Core.StoryboardField.SizeCompact;

        /// <summary>The widescreen 16:9 storyboard canvas size (854x480).</summary>
        public static Model.Vector2 SizeWidescreen => global::tochiRes.osbTK.Client.Core.StoryboardField.SizeWidescreen;

        /// <summary>The compact storyboard bounds (0, 0) to (640, 480).</summary>
        public static Model.Box2 BoundsCompact => global::tochiRes.osbTK.Client.Core.StoryboardField.BoundsCompact;

        /// <summary>The widescreen storyboard bounds (-107, 0) to (747, 480).</summary>
        public static Model.Box2 BoundsWidescreen => global::tochiRes.osbTK.Client.Core.StoryboardField.BoundsWidescreen;

        /// <summary>The storyboard canvas centre (320, 240).</summary>
        public static Model.Vector2 Centre => global::tochiRes.osbTK.Client.Core.StoryboardField.Centre;
    }

    /// <summary>osu! playfield conventions.</summary>
    public static class OsuPlayfield
    {
        /// <summary>The osu! playfield (editor grid) size (512x384).</summary>
        public static Model.Vector2 Size => global::tochiRes.osbTK.Client.Core.OsuPlayfield.Size;

        /// <summary>The compact storyboard size (640x480).</summary>
        public static Model.Vector2 StoryboardSize => global::tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardSize;

        /// <summary>The widescreen storyboard size (854x480).</summary>
        public static Model.Vector2 StoryboardWidescreenSize => global::tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardWidescreenSize;

        /// <summary>The playfield-to-storyboard offset (64, 56).</summary>
        public static Model.Vector2 StoryboardOffset => global::tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardOffset;

        /// <summary>The base stacking offset per stack step at object scale 1 (6.4).</summary>
        public static double HitobjectStackingOffset => global::tochiRes.osbTK.Client.Core.OsuPlayfield.HitobjectStackingOffset;

        /// <summary>The base hit-object radius before circle-size scaling (64).</summary>
        public static double ObjectRadius => global::tochiRes.osbTK.Client.Core.OsuPlayfield.ObjectRadius;

        /// <summary>The storyboard centre (320, 240).</summary>
        public static Model.Vector2 Centre => global::tochiRes.osbTK.Client.Core.OsuPlayfield.Centre;

        /// <summary>The playfield centre in playfield coordinates (256, 192).</summary>
        public static Model.Vector2 PlayfieldCentre => global::tochiRes.osbTK.Client.Core.OsuPlayfield.PlayfieldCentre;

        /// <summary>The compact storyboard bounds (0, 0) to (640, 480).</summary>
        public static Model.Box2 StoryboardBounds => global::tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardBounds;

        /// <summary>The widescreen storyboard bounds (-107, 0) to (747, 480).</summary>
        public static Model.Box2 StoryboardWidescreenBounds => global::tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardWidescreenBounds;
    }
}
