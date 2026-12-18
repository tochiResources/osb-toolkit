#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Mask` base client.
/// </summary>
public abstract class Mask
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Mask` API client bound to the stateless native bridge.</summary>
    protected static MaskAPI Api =>
        new MaskAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Mask every sprite of a storyboard layer.
    /// </summary>
    /// <param name="storyboard">The storyboard.</param>
    /// <param name="layer">The identifier of the layer whose sprites are masked.</param>
    /// <param name="mask">The mask.</param>
    /// <returns>The masked storyboard</returns>
    public static Model.MaskLayerResult Layer(Model.Storyboard storyboard, string layer, Model.Mask mask) =>
        Layer(new MaskLayerOptions { Storyboard = storyboard, Layer = layer, Mask = mask });

    /// <summary>
    /// Mask every sprite of a storyboard layer.
    /// </summary>
    /// <param name="storyboard">The storyboard.</param>
    /// <param name="layer">The identifier of the layer whose sprites are masked.</param>
    /// <param name="mask">The mask.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The masked storyboard</returns>
    public static Model.MaskLayerResult Layer(Model.Storyboard storyboard, string layer, Model.Mask mask, MaskLayerOptions options)
    {
        options.Storyboard = storyboard;
        options.Layer = layer;
        options.Mask = mask;
        return Layer(options);
    }

    /// <summary>
    /// Mask every sprite of a storyboard layer.
    /// </summary>
    /// <param name="options">`Mask.layer`.</param>
    /// <returns>The masked storyboard</returns>
    public static Model.MaskLayerResult Layer(MaskLayerOptions options) => Api.Layer(new Model.MaskLayerRequest(layer: options.Layer, mask: options.Mask, options: options.Options, storyboard: options.Storyboard));

    /// <summary>
    /// Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
    /// </summary>
    /// <param name="sprite">The sprite to mask.</param>
    /// <param name="mask">The mask.</param>
    /// <returns>The masked sprite</returns>
    public static Model.MaskSpriteResult Sprite(Model.StoryboardSprite sprite, Model.Mask mask) =>
        Sprite(new MaskSpriteOptions { Sprite = sprite, Mask = mask });

    /// <summary>
    /// Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
    /// </summary>
    /// <param name="sprite">The sprite to mask.</param>
    /// <param name="mask">The mask.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The masked sprite</returns>
    public static Model.MaskSpriteResult Sprite(Model.StoryboardSprite sprite, Model.Mask mask, MaskSpriteOptions options)
    {
        options.Sprite = sprite;
        options.Mask = mask;
        return Sprite(options);
    }

    /// <summary>
    /// Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
    /// </summary>
    /// <param name="options">`Mask.sprite`.</param>
    /// <returns>The masked sprite</returns>
    public static Model.MaskSpriteResult Sprite(MaskSpriteOptions options) => Api.Sprite(new Model.MaskSpriteRequest(mask: options.Mask, options: options.Options, sprite: options.Sprite));
}
