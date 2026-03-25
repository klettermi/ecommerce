package mi.ecommerce.domain.product.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import mi.ecommerce.domain.product.enums.ProductSort;

@Getter
@AllArgsConstructor
public class ProductSearchCondition {
    private String keyword;
    private Integer minPrice;
    private Integer maxPrice;
    private ProductSort sort;
}
