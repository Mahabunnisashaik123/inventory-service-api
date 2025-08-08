package com.example.inventoryService.controller;

import com.example.inventoryService.dto.ProductRequest;
import com.example.inventoryService.dto.ProductResponse;
import com.example.inventoryService.response.ApiCode;
import com.example.inventoryService.response.ApiResponse;
import com.example.inventoryService.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * ============================================================================
 * Controller Class: ProductController
 * 
 * Description:
 *   Exposes RESTful endpoints for managing product entities within the inventory.
 *   Supports full CRUD operations.
 * 
 * Base Path: /api/products
 * ============================================================================
 */

@Slf4j
@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Controller", description = "Inventory Service - Product Operations")
public class ProductController {

	/** Service responsible for product operations */
    @Autowired
    private ProductService productService;

    // Utility method to get formatted current timestamp
    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    // ============================================================================
    // POST: Create a new product
    // ============================================================================

    /**
     * Create a new product in the inventory.
     *
     * @param request ProductRequest DTO with validated fields.
     * @return ResponseEntity containing ApiResponse with the created product.
     */
    @PostMapping
    @Operation(
        summary = "Create new product",
        description = "Creates a new product in the inventory",
        requestBody = @RequestBody(
            required = true,
            description = "Product details",
            content = @Content(schema = @Schema(implementation = ProductRequest.class))
        ),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Product created successfully")
        }
    )
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(
            @Valid @RequestBody ProductRequest request // Incoming request body with validation
    ) {
        ProductResponse response = productService.createProduct(request); // Service call
        return ResponseEntity.ok(ApiResponse.of(ApiCode.CREATED, response, getCurrentTimestamp())); // API response with timestamp
    }
    
 // ============================================================================
    // GET: Get product by ID
    // ============================================================================
    
    /**
     * Retrieve a single product by ID.
     *
     * @param id Product ID.
     * @return ResponseEntity with ApiResponse containing product data.
     */
    @GetMapping("/{id}")
    @Operation(
        summary = "Get product by ID",
        description = "Fetch a product from inventory by its ID",
        parameters = @Parameter(name = "id", in = ParameterIn.PATH, required = true, description = "Product ID"),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Product retrieved successfully")
        }
    )
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(
            @PathVariable String id // Path parameter for product ID
    ) {
        ProductResponse response = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.of(ApiCode.SUCCESS, response, getCurrentTimestamp()));
    }

 // ============================================================================
    // GET: Retrieve all products
    // ============================================================================
    
    /**
     * Retrieve all products.
     *
     * @return ResponseEntity with ApiResponse containing a list of products.
     */
    @GetMapping
    @Operation(
        summary = "Get all products",
        description = "Fetch all products from inventory",
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "All products retrieved successfully")
        }
    )
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        List<ProductResponse> list = productService.getAllProducts();
        return ResponseEntity.ok(ApiResponse.of(ApiCode.SUCCESS, list, getCurrentTimestamp()));
    }
    
 // ============================================================================
    // PUT: Full update of a product
    // ============================================================================

    /**
     * Update a product completely by ID.
     *
     * @param id      Product ID.
     * @param request Validated ProductRequest containing updated data.
     * @return ResponseEntity with updated product info.
     */
    @PutMapping("/{id}")
    @Operation(
        summary = "Update product by ID",
        description = "Update a product's details completely by its ID",
        parameters = @Parameter(name = "id", in = ParameterIn.PATH, required = true, description = "Product ID"),
        requestBody = @RequestBody(
            required = true,
            description = "Updated product details",
            content = @Content(schema = @Schema(implementation = ProductRequest.class))
        ),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Product updated successfully")
        }
    )
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @PathVariable String id, // Path parameter for product ID
            @Valid @RequestBody ProductRequest request // Validated update request
    ) {
        ProductResponse response = productService.updateProduct(id, request);
        return ResponseEntity.ok(ApiResponse.of(ApiCode.UPDATED, response, getCurrentTimestamp()));
    }
    
    // ============================================================================
    // PATCH: Partial update of a product
    // ============================================================================

    /**
     * Patch a product partially by ID.
     *
     * @param id      Product ID.
     * @param request Partial update request.
     * @return ResponseEntity with patched product.
     */
    @PatchMapping("/{id}")
    @Operation(
        summary = "Patch product by ID",
        description = "Partially update a product's details by its ID",
        parameters = @Parameter(name = "id", in = ParameterIn.PATH, required = true, description = "Product ID"),
        requestBody = @RequestBody(
            required = true,
            description = "Product fields to update",
            content = @Content(schema = @Schema(implementation = ProductRequest.class))
        ),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Product patched successfully")
        }
    )
    public ResponseEntity<ApiResponse<ProductResponse>> patchProduct(
            @PathVariable String id, // Path parameter
            @RequestBody ProductRequest request // Partial fields to update (no @Valid since patch is optional)
    ) {
        ProductResponse response = productService.patchProduct(id, request);
        return ResponseEntity.ok(ApiResponse.of(ApiCode.UPDATED, response, getCurrentTimestamp()));
    }
    
 // ============================================================================
    // DELETE: Delete a product by ID
    // ============================================================================

    /**
     * Delete a product by ID.
     *
     * @param id Product ID.
     * @return ResponseEntity confirming deletion.
     */
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete product by ID",
        description = "Remove a product from inventory by its ID",
        parameters = @Parameter(name = "id", in = ParameterIn.PATH, required = true, description = "Product ID"),
        responses = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Product deleted successfully")
        }
    )
    public ResponseEntity<ApiResponse<String>> deleteProduct(
            @PathVariable String id // ID of product to delete
    ) {
        String result = productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.of(ApiCode.DELETED, result, getCurrentTimestamp()));
    }

}
