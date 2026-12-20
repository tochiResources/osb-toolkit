import type { Configuration } from '../../../runtime';
import { ioConfiguration } from '../../../bridge';
import { SqliteAPI } from '../../../api/io/SqliteAPI';
import { Sqlite as SqliteBase } from '../../base/libraries/io/Sqlite';

/**
 * The abstract stateless osbClient `Sqlite` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Sqlite extends SqliteBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return ioConfiguration();
    }

    /** The generated `Sqlite` API client bound to the stateless native bridge. */
    protected static get api(): SqliteAPI {
        return new SqliteAPI(this.configuration);
    }
}
