package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Line3dAPI;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.Line3dExCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Line3dExCreateOptions;
import java.util.List;

/**
 * The clean `Line3d` client.
 */
public final class Line3d {
    private final Line3dAPI api;

    public Line3d(Line3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Line3d;
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath) throws ApiException {
        return create(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath, List<Double> bitmapSize) throws ApiException {
        return create(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return create(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param options A `Line3d.create` request.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput create(Line3dCreateOptions options) throws ApiException {
        return api.create(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps, Integer origin) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).origin(origin).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     * @param startThickness Initial start thickness multiplier.
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps, Integer origin, Double startThickness) throws ApiException {
        return createEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).origin(origin).startThickness(startThickness).build());
    }

    /**
     * A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @return A new extended 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createEx(Line3dExCreateOptions options) throws ApiException {
        return api.createEx(new Line3dExCreateRequest()
            .bitmapSize(options.bitmapSize)
            .capOverlap(options.capOverlap)
            .capSprite(options.capSprite)
            .edgeOverlap(options.edgeOverlap)
            .edgeSprite(options.edgeSprite)
            .enableEndCap(options.enableEndCap)
            .enableStartCap(options.enableStartCap)
            .endThickness(options.endThickness)
            .orientedCaps(options.orientedCaps)
            .origin(options.origin)
            .startThickness(options.startThickness)
            .texturePath(options.texturePath));
    }
}
