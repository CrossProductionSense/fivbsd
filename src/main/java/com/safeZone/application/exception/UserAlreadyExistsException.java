// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.safezone.application.exception;

public class UserAlreadyExistsException
        extends RuntimeException {

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}