package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductMapper productMapper;

    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    public List<Product> list(String keyword, String category) {
        return productMapper.list(keyword, category);
    }

    public int add(Product product) {
        Product sku = productMapper.findBySku(product.getSku());
        if(sku != null){
            throw new BusinessException("SKU已经存在");
        }
        return productMapper.insert(product);
    }

    @Transactional
    public int adjustStock(Long id, String type, Integer qty, String remark) {
        if(qty == null || qty <=0){
            throw new BusinessException("数量必须大于0");
        }
        int rows;
        if ("IN".equals(type)){
            rows=productMapper.increaseStock(id, qty);
        }
        else if("OUT".equals(type)){
            rows=productMapper.decreaseStock(id, qty);
        }
        else{
            throw new BusinessException("type只能是IN或OUT");
        }
        if(rows==0){
            throw new BusinessException("库存不足或商品不存在");
        }
        StockRecord record=new StockRecord(null,id,type,qty,remark);
        productMapper.insertRecord(record);
        return rows;
    }

    public List<StockRecord> listRecords(Long productId) {
        return productMapper.listRecords(productId);
    }
}
