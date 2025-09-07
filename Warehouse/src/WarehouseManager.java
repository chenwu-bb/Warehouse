import java.util.Scanner;

public class WarehouseManager {
    // 全局数组：存储5个商品（初始为空）
    private static WarehouseInformation[] goodsArr = new WarehouseInformation[5];
    // 全局Scanner：避免重复创建
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 初始化1个商品（方便测试）
        goodsArr[0] = new WarehouseInformation("20240001", "鼠标", "罗技", "科技类",
                100, 59.9, "2024-08-01", "A区2层", "正常");

        boolean isRunning = true;
        while (isRunning) {
            // 调用菜单方法
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // 吸收换行符，避免输入异常

            switch (choice) {
                case 1:
                    addGoods(); // 入库
                    break;
                case 2:
                    updateGoods(); // 修改
                    break;
                case 3:
                    outGoods(); // 出库
                    break;
                case 4:
                    checkStock(); // 盘点
                    break;
                case 5:
                    System.out.println("退出系统！");
                    isRunning = false;
                    break;
                default:
                    System.out.println("输入错误，请重新选择！\n");
            }
        }
        scanner.close();
    }

    // 1. 显示菜单（复用Day2逻辑）
    private static void showMenu() {
        System.out.println("===== 仓库管理系统 =====");
        System.out.println("1. 商品入库");
        System.out.println("2. 商品修改");
        System.out.println("3. 商品出库");
        System.out.println("4. 仓库盘点");
        System.out.println("5. 退出系统");
        System.out.print("请选择功能：");
    }

    // 2. 商品入库（对应课堂测试4题，2分）
    private static void addGoods() {
        System.out.println("\n===== 商品入库 =====");
        // 1. 找数组中的空位置（存新商品）
        int index = -1;
        for (int i = 0; i < goodsArr.length; i++) {
            if (goodsArr[i] == null) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("数组已满，无法入库！\n");
            return;
        }

        // 2. 输入商品信息（带校验）
        System.out.print("请输入商品编码（8位数字）：");
        String productId = scanner.nextLine();
        // 校验商品编码：必须是8位数字（正则表达式）
        if (!productId.matches("\\d{8}")) {
            System.out.println("录入错误：商品编码必须是8位数字！\n");
            return;
        }

        System.out.print("请输入商品名称：");
        String productName = scanner.nextLine();
        System.out.print("请输入供应商：");
        String supplier = scanner.nextLine();
        System.out.print("请输入商品类别：");
        String category = scanner.nextLine();
        System.out.print("请输入入库数量：");
        int stock = scanner.nextInt();
        System.out.print("请输入单价：");
        double price = scanner.nextDouble();
        scanner.nextLine(); // 吸收换行
        System.out.print("请输入入库日期（yyyy-MM-dd）：");
        String storageDate = scanner.nextLine();
        System.out.print("请输入存放位置：");
        String location = scanner.nextLine();

        // 3. 创建商品对象并存入数组
        WarehouseInformation newGoods = new WarehouseInformation(
                productId, productName, category, supplier,
                stock, price, storageDate, location, "正常"
        );
        goodsArr[index] = newGoods;
        System.out.println("商品入库成功！\n");
    }

    // 3. 商品修改（对应课堂测试5题，2分）
    private static void updateGoods() {
        System.out.println("\n===== 商品修改 =====");
        System.out.print("请输入要修改的商品编码（8位）：");
        String productId = scanner.nextLine();

        // 1. 查找商品是否存在
        WarehouseInformation target = null;
        for (WarehouseInformation goods : goodsArr) {
            if (goods != null && goods.getProductId().equals(productId)) {
                target = goods;
                break;
            }
        }
        if (target == null) {
            System.out.println("库中没有该商品！\n");
            return;
        }

        // 2. 显示当前商品信息
        System.out.println("当前商品信息：");
        System.out.println("名称：" + target.getProductName() + "，库存：" + target.getStockQuantity() + "，单价：" + target.getUnitPrice());

        // 3. 修改库存（简化：只修改库存，考试可扩展其他属性）
        System.out.print("请输入新的库存数量：");
        int newStock = scanner.nextInt();
        target.setStockQuantity(newStock); // 调用set方法（自带负数校验）
        System.out.println("商品修改成功！\n");
    }

    // 4. 商品出库（对应课堂测试6题，2分）
    private static void outGoods() {
        System.out.println("\n===== 商品出库 =====");
        System.out.print("请输入出库商品编码（8位）：");
        String productId = scanner.nextLine();

        // 1. 查找商品
        WarehouseInformation target = null;
        for (WarehouseInformation goods : goodsArr) {
            if (goods != null && goods.getProductId().equals(productId)) {
                target = goods;
                break;
            }
        }
        if (target == null) {
            System.out.println("库中没有该商品！\n");
            return;
        }

        // 2. 输入出库数量并校验
        System.out.print("请输入出库数量：");
        int outNum = scanner.nextInt();
        if (outNum > target.getStockQuantity()) {
            System.out.println("库存不足！当前库存：" + target.getStockQuantity() + "\n");
            return;
        }

        // 3. 扣减库存
        target.setStockQuantity(target.getStockQuantity() - outNum);
        System.out.println("出库成功！剩余库存：" + target.getStockQuantity() + "\n");
    }

    // 5. 仓库盘点（对应课堂测试7题，2分）
    private static void checkStock() {
        System.out.println("\n===== 仓库盘点 =====");
        int totalQuantity = 0; // 总库存数量
        double totalValue = 0.0; // 总库存价值

        // 遍历数组打印商品
        for (int i = 0; i < goodsArr.length; i++) {
            if (goodsArr[i] != null) {
                WarehouseInformation goods = goodsArr[i];
                System.out.println("序号" + (i+1) + "：" +
                        "编码=" + goods.getProductId() + "，" +
                        "名称=" + goods.getProductName() + "，" +
                        "库存=" + goods.getStockQuantity() + "，" +
                        "单价=" + goods.getUnitPrice() + "，" +
                        "价值=" + (goods.getStockQuantity() * goods.getUnitPrice()));
                // 累加总数量和总价值
                totalQuantity += goods.getStockQuantity();
                totalValue += goods.getStockQuantity() * goods.getUnitPrice();
            }
        }

        // 打印盘点汇总
        System.out.println("----------------------");
        System.out.println("总库存数量：" + totalQuantity);
        System.out.println("总库存价值：" + String.format("%.2f", totalValue) + "元\n");
    }
}




