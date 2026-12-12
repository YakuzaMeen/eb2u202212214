package com.bulkflow.supply.platform.u202212214.shared.application.result;

import lombok.Getter;

/**
 * Unchecked carrier of an ApplicationError used to roll back a transaction.
 *
 * @author Oskar Sosa
 */
@Getter
public class ApplicationErrorException extends RuntimeException {
    private final transient ApplicationError error;

    public ApplicationErrorException(ApplicationError error) {
        super(error.message());
        this.error = error;
    }
}
