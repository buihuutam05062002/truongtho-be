package com.truongtho.be.exception;

import com.truongtho.be.enums.ErrorCode;

/** A BusinessException whose own message (not the ErrorCode default) is sent to the client. */
public class MessageBusinessException extends BusinessException {
    public MessageBusinessException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
