package com.cooperfilme.system.utils.exceptions;

public class BusinessException extends RuntimeException {
       public BusinessException(String errorMessage) {
        super(errorMessage);
    }
}
