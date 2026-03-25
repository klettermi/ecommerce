package mi.ecommerce.domain.product.service;

import lombok.RequiredArgsConstructor;
import mi.ecommerce.domain.product.converter.ProductConverter;
import mi.ecommerce.domain.product.dto.request.ProductSearchCondition;
import mi.ecommerce.domain.product.dto.response.ProductResponse;
import mi.ecommerce.domain.product.entity.Product;
import mi.ecommerce.domain.product.enums.ProductSort;
import mi.ecommerce.domain.product.repository.ProductRepository;
import mi.ecommerce.global.common.exception.CustomException;
import mi.ecommerce.global.common.response.ResponseCode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<ProductResponse> getProducts(
            int page,
            int size,
            ProductSearchCondition condition
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                getSort(condition.getSort())
        );

        Page<Product> products = productRepository.search(condition, pageable);

        return products.map(ProductConverter::toProductResponse);
    }

    private Sort getSort(ProductSort sort) {
        if(sort == null){
            return Sort.by("createdAt").descending();
        }

        return switch (sort){
            case PRICE_ASC -> Sort.by("price").ascending();
            case PRICE_DESC -> Sort.by("price").descending();
            case LATEST -> Sort.by("createdAt").descending();
        };
    }

    public ProductResponse getProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new CustomException(ResponseCode.PRODUCT_NOT_FOUND));

        return ProductConverter.toProductResponse(product);
    }
}
