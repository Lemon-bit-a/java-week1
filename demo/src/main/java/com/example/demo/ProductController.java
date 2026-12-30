package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping
    public Result<List<Product>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category) {
        return Result.success(productService.list(keyword, category));
    }
    @PostMapping
    public Result<Integer> add(@RequestBody Product product){
        return Result.success(productService.add(product));
    }
    @PostMapping("/{id}/stock")
    public Result<Integer> adjustStock(@PathVariable Long id ,@RequestBody Map<String, Object> body){
        String type = String.valueOf(body.get("type"));
        Integer qty = Integer.valueOf(String.valueOf(body.get("qty")));
        String remark=body.get("remark") == null ? null : String.valueOf(body.get("remark"));
        return Result.success(productService.adjustStock(id, type, qty, remark));
    }
    @GetMapping("/{id}/records")
    public Result<List<StockRecord>> listRecords(@PathVariable Long id){
        return Result.success(productService.listRecords(id));
    }
}
