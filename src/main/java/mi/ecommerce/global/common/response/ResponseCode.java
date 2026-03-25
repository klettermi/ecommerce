package mi.ecommerce.global.common.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ResponseCode {

    PRODUCT_LIST_SUCCESS(200, "PRODUCT_LIST_SUCCESS"),
    PRODUCT_DETAIL_SUCCESS(200, "PRODUCT_DETAIL_SUCCESS"),

    PRODUCT_NOT_FOUND(404, "PRODUCT_NOT_FOUND"),
    INVALID_REQUEST(400, "INVALID_REQUEST"),
    INTERNAL_SERVER_ERROR(500, "INTERNAL_SERVER_ERROR"),
    ;

    private final int status;
    private final String message;
}
