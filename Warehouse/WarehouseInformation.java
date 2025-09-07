public class WarehouseInformation {
    // 1. 私有变量（修正：全部小写开头，符合规范）
    private String productId; // 商品编号（原ProductId）
    private String productName; // 商品名称（原ProductName）
    private String category; // 商品类别
    private String supplier; // 商品供应商
    private int stockQuantity; // 库存数量
    private double unitPrice; // 单价
    private String storageDate; // 入库日期
    private String location; // 存放位置
    private String status; // 状态
//私有类的封装
    // 2. 无参构造方法
    public WarehouseInformation() {}

    // 3. 有参构造方法（修正：去掉末尾多余的分号）
    public WarehouseInformation(String productId, String productName, String category,
                                String supplier, int stockQuantity, double unitPrice,
                                String storageDate, String location, String status) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.supplier = supplier;
        this.stockQuantity = stockQuantity;
        this.unitPrice = unitPrice;
        this.storageDate = storageDate;
        this.location = location;
        this.status = status;
    }

    // 4. getter方法（自动适配修正后的变量名）
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplier() {
        return supplier;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getStorageDate() {
        return storageDate;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    // 5. setter方法（自动适配修正后的变量名）
    public void setProductId(String productId) {
        this.productId = productId; // 修正：添加this.（原代码漏了）
    }

    public void setProductName(String productName) {
        this.productName = productName; // 修正：添加this.（原代码漏了）
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity >= 0) {
            this.stockQuantity = stockQuantity;
        } else {
            System.out.println("库存数量不能为负数！");
        }
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setStorageDate(String storageDate) {
        this.storageDate = storageDate;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 6. main方法（修正：移到类内部，作为静态方法）
    public static void main(String[] args) {
        WarehouseInformation goods = new WarehouseInformation();
        goods.setProductId("2024001");
        goods.setProductName("鼠标");
        goods.setStockQuantity(100); // 修正：用set方法设置库存（原代码用了get）
        // 打印结果（修正：补充空格，格式更清晰）
        System.out.println(goods.getProductName() + " 库存：" + goods.getStockQuantity());
    }
}

