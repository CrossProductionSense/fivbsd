// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.safezone.client.net;

/** An error message suitable for display to the user. */
public final class ClientException extends RuntimeException {
    public ClientException(String message) {
        super(message);
    }
}
