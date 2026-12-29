import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ProjectAPI } from '../../../api/project/ProjectAPI';
import { Project as ProjectBase } from '../../base/libraries/project/Project';

/**
 * The abstract stateless osbClient `Project` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Project extends ProjectBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Project` API client bound to the stateless native bridge. */
    protected static get api(): ProjectAPI {
        return new ProjectAPI(this.configuration);
    }
}
