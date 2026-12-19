import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { CommandAPI } from '../../../api/storyboarding/CommandAPI';
import { Command as CommandBase } from '../../base/core/storyboarding/Command';

/**
 * The abstract stateless osbClient `Command` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Command extends CommandBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Command` API client bound to the stateless native bridge. */
    protected static get api(): CommandAPI {
        return new CommandAPI(this.configuration);
    }
}
