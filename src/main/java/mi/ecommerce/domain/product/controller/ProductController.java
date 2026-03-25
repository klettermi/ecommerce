package mi.ecommerce.domain.product.controller;

import lombok.RequiredArgsConstructor;
import mi.ecommerce.domain.product.dto.request.ProductSearchCondition;
import mi.ecommerce.domain.product.dto.response.ProductResponse;
import mi.ecommerce.domain.product.enums.ProductSort;
import mi.ecommerce.domain.product.service.ProductService;
import mi.ecommerce.global.common.response.ApiResponse;
import mi.ecommerce.global.common.response.ResponseCode;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static mi.ecommerce.global.common.response.ResponseCode.PRODUCT_LIST_SUCCESS;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<?> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword,
            @RequestParam(name = "min_price", required = false) Integer minPrice,
            @RequestParam(name = "max_price", required = false) Integer maxPrice,
            @RequestParam(defaultValue = "LATEST") ProductSort sort
    ) {
        ProductSearchCondition condition = new ProductSearchCondition(
                keyword, minPrice, maxPrice, sort
        );

        Page<ProductResponse> result = productService.getProducts(page, size, condition);

        return ResponseEntity.ok(
                ApiResponse.success(
                        PRODUCT_LIST_SUCCESS,
                        Map.of(
                                "items", result.getContent(),
                                "pagination", Map.of(
                                        "page", page,
                                        "size", size,
                                        "total_elements", result.getTotalElements(),
                                        "total_pages", result.getTotalPages()
                                )
                        )
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(
            @PathVariable Long id
    ) {
        ProductResponse response = productService.getProduct(id);

        return ResponseEntity.ok(ApiResponse.success(ResponseCode.PRODUCT_DETAIL_SUCCESS, response));
    }
}
