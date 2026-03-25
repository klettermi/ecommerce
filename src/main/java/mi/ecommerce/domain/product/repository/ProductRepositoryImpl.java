package mi.ecommerce.domain.product.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import mi.ecommerce.domain.product.dto.request.ProductSearchCondition;
import mi.ecommerce.domain.product.entity.Product;
import mi.ecommerce.domain.product.entity.QProduct;
import mi.ecommerce.domain.product.enums.ProductSort;
import mi.ecommerce.domain.product.enums.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepositoryCustom{

    private final JPAQueryFactory queryFactory;

    @Override
    public Page<Product> search(ProductSearchCondition condition, Pageable pageable) {
        QProduct product = QProduct.product;

        List<Product> content = queryFactory
                .selectFrom(product)
                .where(
                        product.status.eq(ProductStatus.ON_SALE),
                        keywordContains(condition.getKeyword()),
                        priceGoe(condition.getMinPrice()),
                        priceLoe(condition.getMaxPrice())
                )
                .orderBy(getOrderSpecifier(condition.getSort()))
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        Long total = queryFactory
                .select(product.count())
                .from(product)
                .where(
                        product.status.eq(ProductStatus.ON_SALE),
                        keywordContains(condition.getKeyword()),
                        priceGoe(condition.getMinPrice()),
                        priceLoe(condition.getMaxPrice())
                )
                .fetchOne();

        return new PageImpl<>(content, pageable, total);
    }

    private BooleanExpression keywordContains(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return null;
        }
        return QProduct.product.name.contains(keyword);
    }

    private BooleanExpression priceGoe(Integer minPrice) {
        if (minPrice == null) {
            return null;
        }
        return QProduct.product.price.goe(minPrice);
    }

    private BooleanExpression priceLoe(Integer maxPrice) {
        if (maxPrice == null) {
            return null;
        }
        return QProduct.product.price.loe(maxPrice);
    }

    private OrderSpecifier<?> getOrderSpecifier(ProductSort sort) {
        QProduct product = QProduct.product;

        if (sort == null) {
            return product.createdAt.desc();
        }

        return switch (sort){
            case PRICE_ASC ->  product.price.asc();
            case PRICE_DESC ->  product.price.desc();
            case LATEST ->  product.createdAt.desc();
        };
    }
}
