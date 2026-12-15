import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { CommandAPI } from '../../api/CommandAPI';
import { Command as CommandBase } from '../base/core/Command';

/**
 * The osbClient `Command` client.
 */
export class Command extends CommandBase implements Disposable {
    /**
     * Creates a new `Command` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new CommandAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Command` instance.
     */
    static instanceOf(value: unknown): value is Command {
        return value instanceof Command;
    }
}
