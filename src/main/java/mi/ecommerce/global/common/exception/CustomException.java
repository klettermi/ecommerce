package mi.ecommerce.global.common.exception;

import lombok.Getter;
import mi.ecommerce.global.common.response.ResponseCode;

@Getter
public class CustomException extends RuntimeException {
    private final ResponseCode errorCode;

    public CustomException(ResponseCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
