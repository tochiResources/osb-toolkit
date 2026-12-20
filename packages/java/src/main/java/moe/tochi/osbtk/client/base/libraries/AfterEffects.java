package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AfterEffectsAPI;
import moe.tochi.osbtk.model.AeLiveSnapshot;
import moe.tochi.osbtk.model.AeParseAepRequest;
import moe.tochi.osbtk.model.AeParseAepxRequest;
import moe.tochi.osbtk.model.AeParseLiveRequest;
import moe.tochi.osbtk.model.AeParseOptions;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.client.AeParseAepOptions;
import moe.tochi.osbtk.client.AeParseAepxOptions;
import moe.tochi.osbtk.client.AeParseLiveOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `AfterEffects` base client.
 */
public abstract class AfterEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep() throws ApiException {
        return parseAep(AeParseAepOptions.builder().build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(List<Integer> bytes) throws ApiException {
        return parseAep(AeParseAepOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(List<Integer> bytes, AeParseAepOptions.Builder options) throws ApiException {
        return parseAep(options.bytes(bytes).build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(AeParseAepOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseAep(new AeParseAepRequest()
            .bytes(options.bytes)
            .options(options.options)
            .path(options.path));
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx() throws ApiException {
        return parseAepx(AeParseAepxOptions.builder().build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseOptions options) throws ApiException {
        return parseAepx(AeParseAepxOptions.builder().options(options).build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseOptions options, AeParseAepxOptions.Builder moreOptions) throws ApiException {
        return parseAepx(moreOptions.options(options).build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseAepxOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseAepx(new AeParseAepxRequest()
            .options(options.options)
            .path(options.path)
            .text(options.text));
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeLiveSnapshot snapshot) throws ApiException {
        return parseLive(AeParseLiveOptions.builder().snapshot(snapshot).build());
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeLiveSnapshot snapshot, AeParseLiveOptions.Builder options) throws ApiException {
        return parseLive(options.snapshot(snapshot).build());
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeParseLiveOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseLive(new AeParseLiveRequest()
            .options(options.options)
            .snapshot(options.snapshot));
    }
}
