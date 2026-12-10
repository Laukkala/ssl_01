package com.teragrep.ssl_01;

import javax.net.ssl.SSLContext;

public class FilePathSSLContextProvider implements SSLContextProvider {

    @Override
    public SSLContext get() {
        throw new UnsupportedOperationException("not yet implemented");
    }

    @Override
    public boolean isStub() {
        return false;
    }
}
