package pl.edu.vistula.first_rest_api.product.support;

import org.springframework.stereotype.Component;
import pl.edu.vistula.first_rest_api.product.api.ProductRequest;
import pl.edu.vistula.first_rest_api.product.api.ProductResponse;
import pl.edu.vistula.first_rest_api.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest) {
        return new Product(productRequest.getName());
    }

    public Product toProduct(Product product, ProductRequest productRequest) {
        product.setName(productRequest.getName());
        return product;
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}