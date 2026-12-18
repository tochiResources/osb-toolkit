#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Helpers` base client.
/// </summary>
public abstract class Helpers
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Helpers` API client bound to the stateless native bridge.</summary>
    protected static HelpersAPI Api =>
        new HelpersAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Commands(string name) =>
        Commands(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Commands(string name, object input) =>
        Commands(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The transformed command list</returns>
    public static List<Model.StoryboardCommand> Commands(HelperOptions options) => Api.Commands(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Keyframes(string name) =>
        Keyframes(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Keyframes(string name, object input) =>
        Keyframes(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Keyframes(HelperOptions options) => Api.Keyframes(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;
}
