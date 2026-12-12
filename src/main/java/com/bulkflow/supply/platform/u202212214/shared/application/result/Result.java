package com.bulkflow.supply.platform.u202212214.shared.application.result;

/**
 * Outcome of a command: a success value or an error.
 *
 * @author Oskar Sosa
 */
public sealed interface Result<T, E> {
    record Success<T, E>(T value) implements Result<T, E> {
    }

    record Failure<T, E>(E error) implements Result<T, E> {
    }

    static <T, E> Result<T, E> success(T value) {
        return new Success<>(value);
    }

    static <T, E> Result<T, E> failure(E error) {
        return new Failure<>(error);
    }
}
