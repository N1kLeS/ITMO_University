package ui;

import java.util.Objects;

public class Response {
    private final Status status;
    private final String message;
    private final Object data;

    public enum Status {
        SUCCESS,
        WARNING,
        ERROR
    }

    private Response(Status status, String message, Object data) {
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.message = message != null ? message : "";
        this.data = data;
    }

    public static Response success(String message) {
        return new Response(Status.SUCCESS, message, null);
    }

    public static Response success(String message, Object data) {
        return new Response(Status.SUCCESS, message, data);
    }

    public static Response warning(String message) {
        return new Response(Status.WARNING, message, null);
    }

    public static Response error(String message) {
        return new Response(Status.ERROR, message, null);
    }

    public static Response error(String message, Throwable exception) {
        return new Response(Status.ERROR, message + ": " + exception.getMessage(), null);
    }

    public Status getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    public boolean isSuccess() {
        return status == Status.SUCCESS;
    }

    @Override
    public String toString() {
        return String.format("%s: %s", status, message) +
                (data != null ? "\nData: " + data.toString() : "");
    }
}

