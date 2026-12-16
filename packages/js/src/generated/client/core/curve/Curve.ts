import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { CurveAPI } from '../../../api/curve/CurveAPI';
import { Curve as CurveBase } from '../../base/core/curve/Curve';

/**
 * The abstract stateless osbClient `Curve` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Curve extends CurveBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Curve` API client bound to the stateless native bridge. */
    protected static get api(): CurveAPI {
        return new CurveAPI(this.configuration);
    }

    /**
     * Return the arc length of the curve.
     *
     * @returns The curve's arc length
     */
    static readonly length: typeof CurveBase.length = CurveBase.length;
}
