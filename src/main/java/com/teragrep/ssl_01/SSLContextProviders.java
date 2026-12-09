package com.teragrep.ssl_01;

import java.util.List;

/**
 * Interface for an object used for searching from available SSLContextProviders.
 * Responsibilities:
 * - Returns all SSLContextProviders implemented by all jar files in the classpath.
 * - Searches for a SSLContextProvider implementation from all jar files in the classpath based on a class name.
 *
 */

public interface SSLContextProviders {
    List<SSLContextProvider> allProviders();
    SSLContextProvider searchByName(final String className);
}
