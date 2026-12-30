package com.example.demo;

public class StockRecord {
    private Long id;
    private Long productId;
    private String type;
    private Integer qty;
    private String remark;

    public StockRecord() {
    }
    public StockRecord(Long id, Long productId, String type, Integer qty, String remark){
        this.id=id;
        this.productId=productId;
        this.type=type;
        this.qty=qty;
        this.remark=remark;
    }
    public Long getId(){
        return id;
    }
    public Long getProductId(){
        return productId;
    }
    public String getType(){
        return type;
    }
    public Integer getQty(){
        return qty;
    }
    public String getRemark(){
        return remark;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setProductId(Long productId){
        this.productId=productId;
    }
    public void setType(String type){
        this.type=type;
    }
    public void setQty(Integer qty){
        this.qty=qty;
    }
    public void setRemark(String remark){
        this.remark=remark;
    }

}
