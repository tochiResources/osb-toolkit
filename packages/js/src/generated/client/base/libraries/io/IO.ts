import type { Configuration } from '../../../../runtime';
import { IOAPI } from '../../../../api/io/IOAPI';
import type { IoListResult } from '../../../../models/api/io/IoListResult';
import type { IoReadResult } from '../../../../models/api/io/IoReadResult';
import type { IoWriteResult } from '../../../../models/api/io/IoWriteResult';
import type { IoWriteTextResult } from '../../../../models/api/io/IoWriteTextResult';
import type { IoTransferOptions, IoWriteOptions, IoWriteTextOptions, PathOptions } from '../../../options';
import { isIoTransferOptions, isIoWriteOptions, isIoWriteTextOptions, isPathOptions } from '../../../options';

/**
 * The stateless osbClient `IO` base client.
 */
export abstract class IO {
    /** The stateless native bridge configuration resolved by the `IO` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /** The generated `IO` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /**
     * Copy a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was copied
     */
    static async copy(from: string, to: string): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(options: IoTransferOptions): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(optionsOrFrom?: IoTransferOptions | string, to?: string): Promise<void> {
        const options: IoTransferOptions = isIoTransferOptions(optionsOrFrom)
            ? optionsOrFrom
            : ({ from: optionsOrFrom, to: to } as IoTransferOptions);
        await new IOAPI(this.configuration).copy(options);
    }

    /**
     * Create a directory and any missing parents.
     *
     * @param path The input file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(path: string): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(options: PathOptions): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(optionsOrPath?: PathOptions | string): Promise<void> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        await new IOAPI(this.configuration).createDirAll(options);
    }

    /**
     * Detect the host environment the filesystem bridge is running in.
     *
     * @returns The detected host environment name
     */
    static async environment(): Promise<string> {
        return (await new IOAPI(this.configuration).environment()).value;
    }

    /**
     * Whether a path exists.
     *
     * @param path The input file path.
     *
     * @returns Whether the path exists
     */
    static async exists(path: string): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(optionsOrPath?: PathOptions | string): Promise<boolean> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await new IOAPI(this.configuration)._exists(options)).value;
    }

    /**
     * Return the size of a file in bytes.
     *
     * @param path The input file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(path: string): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(options: PathOptions): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(optionsOrPath?: PathOptions | string): Promise<number> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await new IOAPI(this.configuration).fileSize(options)).value;
    }

    /**
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
     *
     * @returns The detected host environment name
     */
    static async installGlobalHost(): Promise<string> {
        return (await new IOAPI(this.configuration).installGlobalHost()).value;
    }

    /**
     * Whether a path is a directory.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(path: string): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(optionsOrPath?: PathOptions | string): Promise<boolean> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await new IOAPI(this.configuration).isDir(options)).value;
    }

    /**
     * Whether a path is a regular file.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(path: string): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(optionsOrPath?: PathOptions | string): Promise<boolean> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await new IOAPI(this.configuration).isFile(options)).value;
    }

    /**
     * List a directory's entry names, sorted.
     *
     * @param path The input file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(path: string): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(options: PathOptions): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(optionsOrPath?: PathOptions | string): Promise<IoListResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return new IOAPI(this.configuration).list(options);
    }

    /**
     * Read a file into a byte array.
     *
     * @param path The input file path.
     *
     * @returns The file's bytes
     */
    static async read(path: string): Promise<IoReadResult>;
    /**
     * Read a file into a byte array.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's bytes
     */
    static async read(options: PathOptions): Promise<IoReadResult>;
    /**
     * Read a file into a byte array.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's bytes
     */
    static async read(optionsOrPath?: PathOptions | string): Promise<IoReadResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return new IOAPI(this.configuration).read(options);
    }

    /**
     * Read a file into a UTF-8 string.
     *
     * @param path The input file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(path: string): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(options: PathOptions): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(optionsOrPath?: PathOptions | string): Promise<string> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await new IOAPI(this.configuration).readString(options)).value;
    }

    /**
     * Remove a directory and everything inside it.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(path: string): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(options: PathOptions): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(optionsOrPath?: PathOptions | string): Promise<void> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        await new IOAPI(this.configuration).removeDirAll(options);
    }

    /**
     * Remove a file.
     *
     * @param path The input file path.
     *
     * @returns The file was removed
     */
    static async removeFile(path: string): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(options: PathOptions): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(optionsOrPath?: PathOptions | string): Promise<void> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        await new IOAPI(this.configuration).removeFile(options);
    }

    /**
     * Rename or move a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was renamed
     */
    static async rename(from: string, to: string): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(options: IoTransferOptions): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(optionsOrFrom?: IoTransferOptions | string, to?: string): Promise<void> {
        const options: IoTransferOptions = isIoTransferOptions(optionsOrFrom)
            ? optionsOrFrom
            : ({ from: optionsOrFrom, to: to } as IoTransferOptions);
        await new IOAPI(this.configuration).rename(options);
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param content The bytes to write.
     * @param path The destination file path.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(content: number[], path: string): Promise<IoWriteResult>;
    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(options: IoWriteOptions): Promise<IoWriteResult>;
    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(optionsOrContent?: IoWriteOptions | number[], path?: string): Promise<IoWriteResult> {
        const options: IoWriteOptions = isIoWriteOptions(optionsOrContent)
            ? optionsOrContent
            : ({ content: optionsOrContent, path: path } as IoWriteOptions);
        return new IOAPI(this.configuration).write(options);
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param content The UTF-8 text to write.
     * @param path The destination file path.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(content: string, path: string): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(options: IoWriteTextOptions): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(optionsOrContent?: IoWriteTextOptions | string, path?: string): Promise<IoWriteTextResult> {
        const options: IoWriteTextOptions = isIoWriteTextOptions(optionsOrContent)
            ? optionsOrContent
            : ({ content: optionsOrContent, path: path } as IoWriteTextOptions);
        return new IOAPI(this.configuration).writeString(options);
    }
}
