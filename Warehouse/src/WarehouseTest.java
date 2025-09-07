public class WarehouseTest{
    public static void main(String[] args) {
        WarehouseInformation[]WarehouseArr=new WarehouseInformation[5];
        //为数组每个位置创建对象并赋值
        WarehouseArr[0]=new WarehouseInformation();
        WarehouseArr[0].setProductId("P001");
        WarehouseArr[0].setProductName("笔记本电脑");
        WarehouseArr[0].setCategory("电子产品");
        WarehouseArr[0].setStockQuantity(50);
        //无参构造+set赋值
        WarehouseArr[1]= new WarehouseInformation("P002", "办公桌", "办公用品",
                "得力办公", 30, 299.9,
                "2024-08-01", "A区1层", "正常");
        WarehouseArr[2]= new WarehouseInformation("P003", "鼠标", "电子产品",
                "罗技", 100, 59.9,
                "2024-08-05", "A区2层", "正常");
        WarehouseArr[3]= new WarehouseInformation("P004", "打印机", "电子产品",
                "惠普", 10, 1299,
                "2024-07-20", "B区1层", "正常");
        WarehouseArr[4]= new WarehouseInformation("P005", "文件夹", "办公用品",
                "晨光", 200, 9.9,
                "2024-08-10", "A区3层", "正常");
        System.out.println("----仓库商品列表----");
        for(int i=0;i<WarehouseArr.length;i++){
            WarehouseInformation goods=WarehouseArr[i];
            System.out.println("编号：" + goods.getProductId() +
                    "，名称：" + goods.getProductName() +
                    "，类别：" + goods.getCategory() +
                    "，库存：" + goods.getStockQuantity());
        }
    }

    }
