package com.trainibit.inventory_ms.error;

public class NoSuchElementException extends RuntimeException{
    public NoSuchElementException() {
        super();
    }

    public NoSuchElementException(Throwable cause) {
        super(cause);
    }

    public NoSuchElementException(String message, Throwable cause) {
        super(message, cause);
    }

    public NoSuchElementException(String message) {
        super(message);
    }
}
