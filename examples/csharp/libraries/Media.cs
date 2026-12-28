// Media library: probing, frame extraction, encoding, audio extraction and video export.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Media
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-media");
        string shapeOutput = Path.Combine(root, "shape.png");

        try
        {
            object rendered = ExampleHelpers.Attempt(
                "ImageGen.renderShapes",
                () =>
                    tochiRes.osbTK.Client.Libraries.ImageGen.RenderShapes(
                        new RenderShapesOptions
                        {
                            Width = 32,
                            Height = 32,
                            Output = shapeOutput,
                            Shapes =
                            [
                                new Shape(
                                    kind: ShapeKind.Rect,
                                    center: new Vector2(16, 16),
                                    size: new Vector2(16, 16),
                                    fill: new RgbaColor
                                    {
                                        R = 255,
                                        G = 80,
                                        B = 40,
                                        A = 255,
                                    }
                                ),
                            ],
                        }
                    ).Width
            );

            // Media helpers use ffmpeg: file info, frame extraction, encoding frames to video and
            // extracting audio.
            object info = ExampleHelpers.Attempt(
                "Media.info",
                () => tochiRes.osbTK.Client.Libraries.Media.Info(shapeOutput).Format
            );

            string framesDir = Path.Combine(root, "frames");
            Directory.CreateDirectory(framesDir);

            object frames = ExampleHelpers.Attempt(
                "Media.extractFrames",
                () =>
                    tochiRes.osbTK.Client.Libraries.Media.ExtractFrames(
                        new ExtractFramesOptions { Input = shapeOutput, OutputDir = framesDir }
                    ).Count
            );

            string clipPath = Path.Combine(root, "clip.mp4");

            object clip = ExampleHelpers.Attempt(
                "Media.encodeVideo",
                () =>
                    tochiRes.osbTK.Client.Libraries.Media.EncodeVideo(
                        new EncodeVideoOptions
                        {
                            InputPattern = Path.Combine(framesDir, "frame_%04d.png"),
                            Output = clipPath,
                            Fps = 2,
                        }
                    ).Duration
            );

            string audioPath = Path.Combine(root, "extracted.wav");

            object extractAudio = ExampleHelpers.Attempt(
                "Media.extractAudio",
                () =>
                {
                    tochiRes.osbTK.Client.Libraries.Media.ExtractAudio(
                        new ExtractAudioOptions { Input = clipPath, Output = audioPath }
                    );

                    return "ok";
                }
            );

            // Render storyboard text to a video, here only its first 0.1 s at 2 frames per second.
            object storyboard = ExampleHelpers.Attempt(
                "Media.exportStoryboardVideo",
                () =>
                    tochiRes.osbTK.Client.Libraries.Media.ExportStoryboardVideo(
                        new StoryboardVideoOptions
                        {
                            Text = ExampleHelpers.Osb,
                            ResourceDir = root,
                            Output = Path.Combine(root, "storyboard.mp4"),
                            Width = 320,
                            Height = 180,
                            End = 0.1,
                            Fps = 2,
                        }
                    ).Duration
            );

            ExampleHelpers.Print(
                new { rendered, info, frames, clip, extractAudio, storyboard }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
