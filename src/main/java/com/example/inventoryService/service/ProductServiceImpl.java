package com.example.inventoryService.service;

import com.example.inventoryService.document.ProductDocument;
import com.example.inventoryService.dto.ProductRequest;
import com.example.inventoryService.dto.ProductResponse;
import com.example.inventoryService.exception.ProductNotFoundException;
import com.example.inventoryService.kafka.InventoryKafkaProducer;
import com.example.inventoryService.kafka.ProductKafkaEvent;
import com.example.inventoryService.repository.ProductRepository;
import com.example.inventoryService.response.CustomDateTimeFormatter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final InventoryKafkaProducer kafkaProducer;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Creating new product: {}", request.getName());

        if (productRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException("Product already exists with name: " + request.getName());
        }

        ProductDocument product = ProductDocument.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .category(request.getCategory())
                .createdAt(CustomDateTimeFormatter.now())
                .updatedAt(CustomDateTimeFormatter.now())
                .build();

        ProductDocument saved = productRepository.save(product);

        // Kafka Events
        String stringMessage = "✅ Product created with ID: " + saved.getId();
        ProductKafkaEvent event = ProductKafkaEvent.builder()
                .productId(saved.getId())
                .productName(saved.getName())
                .action("CREATED")
                .timestamp(saved.getCreatedAt())
                .build();

        kafkaProducer.sendStringEvent(stringMessage);
        kafkaProducer.sendJsonEvent(event);

        return mapToResponse(saved);
    }

    @Override
    public ProductResponse getProductById(String id) {
        log.debug("Fetching product by ID: {}", id);
        return productRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.trace("Getting all products from DB");
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse updateProduct(String id, ProductRequest request) {
        log.info("Updating product with ID: {}", id);

        ProductDocument existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());
        existing.setQuantity(request.getQuantity());
        existing.setCategory(request.getCategory());
        existing.setUpdatedAt(CustomDateTimeFormatter.now());

        ProductDocument updated = productRepository.save(existing);

        // Kafka Events
        ProductKafkaEvent event = ProductKafkaEvent.builder()
                .productId(updated.getId())
                .productName(updated.getName())
                .action("UPDATED")
                .timestamp(updated.getUpdatedAt())
                .build();

        kafkaProducer.sendJsonEvent(event);

        return mapToResponse(updated);
    }

    @Override
    public ProductResponse patchProduct(String id, ProductRequest request) {
        log.warn("Patching product with ID: {}", id);

        ProductDocument existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        if (request.getName() != null) existing.setName(request.getName());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getPrice() != null) existing.setPrice(request.getPrice());
        if (request.getQuantity() != null) existing.setQuantity(request.getQuantity());
        if (request.getCategory() != null) existing.setCategory(request.getCategory());

        existing.setUpdatedAt(CustomDateTimeFormatter.now());

        ProductDocument patched = productRepository.save(existing);

        // Kafka Events
        ProductKafkaEvent event = ProductKafkaEvent.builder()
                .productId(patched.getId())
                .productName(patched.getName())
                .action("PATCHED")
                .timestamp(patched.getUpdatedAt())
                .build();

        kafkaProducer.sendJsonEvent(event);

        return mapToResponse(patched);
    }

    @Override
    public String deleteProduct(String id) {
        log.error("Deleting product with ID: {}", id);

        ProductDocument existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        productRepository.delete(existing);

        // Kafka Events
        String message = "❌ Product deleted with ID: " + id;
        ProductKafkaEvent event = ProductKafkaEvent.builder()
                .productId(id)
                .productName(existing.getName())
                .action("DELETED")
                .timestamp(CustomDateTimeFormatter.now())
                .build();

        kafkaProducer.sendStringEvent(message);
        kafkaProducer.sendJsonEvent(event);

        return "Product deleted successfully!";
    }

    private ProductResponse mapToResponse(ProductDocument product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .category(product.getCategory())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
