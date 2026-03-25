package mi.ecommerce.global.common.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiResponse <T>{
    private int status;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(ResponseCode code, T data) {
        return ApiResponse.<T>builder()
                .status(code.getStatus())
                .message(code.getMessage())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(ResponseCode code) {
        return ApiResponse.<T>builder()
                .status(code.getStatus())
                .message(code.getMessage())
                .build();
    }

    public static <T> ApiResponse<T> error(ResponseCode code, String message) {
        return ApiResponse.<T>builder()
                .status(code.getStatus())
                .message(message)
                .build();
    }
}
