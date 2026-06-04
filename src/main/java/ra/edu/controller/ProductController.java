package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.ProductRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Product;
import ra.edu.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAll() {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Lấy danh sách sản phẩm thành công",
                        productService.getAll(),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> create(
            @RequestBody ProductRequest request
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thêm sản phẩm thành công",
                        productService.create(request),
                        null,
                        HttpStatus.CREATED
                ),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> update(
            @PathVariable Long id,
            @RequestBody ProductRequest request
    ) {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Cập nhật sản phẩm thành công",
                        productService.update(id, request),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<String>> delete(
            @PathVariable Long id
    ) {

        productService.delete(id);

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Xóa sản phẩm thành công",
                        "Deleted",
                        null,
                        HttpStatus.OK
                )
        );
    }
}