package mi.ecommerce.domain.product.converter;

import mi.ecommerce.domain.product.dto.response.ProductResponse;
import mi.ecommerce.domain.product.entity.Product;

public class ProductConverter {

    public static ProductResponse toProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStatus().name()
        );
    }
}
