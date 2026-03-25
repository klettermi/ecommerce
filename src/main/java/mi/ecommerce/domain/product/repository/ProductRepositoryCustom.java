package mi.ecommerce.domain.product.repository;

import mi.ecommerce.domain.product.dto.request.ProductSearchCondition;
import mi.ecommerce.domain.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepositoryCustom {
    Page<Product> search(ProductSearchCondition condition, Pageable pageable);
}
