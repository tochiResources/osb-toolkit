import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ImportPlanAPI } from '../../../api/interop/ImportPlanAPI';
import { ImportPlan as ImportPlanBase } from '../../base/libraries/interop/ImportPlan';

/**
 * The abstract stateless osbClient `ImportPlan` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ImportPlan extends ImportPlanBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ImportPlan` API client bound to the stateless native bridge. */
    protected static get api(): ImportPlanAPI {
        return new ImportPlanAPI(this.configuration);
    }
}
