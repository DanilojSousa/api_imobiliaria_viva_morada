package br.com.tecnologia.sistema.util;

public class SmtpConfig {
    private final String host;
    private final String port;
    private final String tlsProtocol;

    public SmtpConfig(String host, String port, String tlsProtocol) {
        this.host = host;
        this.port = port;
        this.tlsProtocol = tlsProtocol;
    }

    public String getHost() {
        return host;
    }

    public String getPort() {
        return port;
    }

    public String getTlsProtocol() {
        return tlsProtocol;
    }
}
