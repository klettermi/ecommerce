package mi.ecommerce.domain.product.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mi.ecommerce.domain.product.enums.ProductStatus;
import mi.ecommerce.global.entity.BaseEntity;

@Entity
@Table(name = "products")
@Getter
@NoArgsConstructor
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int price;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    public Product(String name, int price, ProductStatus status) {
        this.name = name;
        this.price = price;
        this.status = status;
    }
}
