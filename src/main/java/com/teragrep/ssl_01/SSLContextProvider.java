package com.teragrep.ssl_01;

import com.teragrep.stb_01.Stubable;

import javax.net.ssl.SSLContext;
import java.util.function.Supplier;

/**
 * Service Provider Interface for SSLContextProviders.
 * Each implementation may use different methods to create differently configured SSLContext objects for different needs.
 *
 * Responsibilities:
 * - Creating a new {@link SSLContext} object.
 * - Reporting whether the provider is a stub or not.
 */

public interface SSLContextProvider extends Supplier<SSLContext>, Stubable {
    @Override
    SSLContext get();
}
