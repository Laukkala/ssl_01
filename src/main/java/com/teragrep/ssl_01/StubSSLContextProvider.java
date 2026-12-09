package com.teragrep.ssl_01;

import javax.net.ssl.SSLContext;

public class StubSSLContextProvider implements SSLContextProvider {

    @Override
    public SSLContext get() {
        throw new RuntimeException("StubSSLContextProvider does not implement this!");
    }

    @Override
    public boolean isStub() {
        return true;
    }
}
