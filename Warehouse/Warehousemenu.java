import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Warehousemenu {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        //控制台菜单与收入
        //显示菜单选项：1. 商品入库 2. 商品修改 3. 商品出库 4. 仓库盘点 5. 退出系统；
        boolean isRuning=true;
        while(isRuning){
            System.out.println("进入菜单系统界面");
            System.out.println("1. 商品入库");
            System.out.println("2. 商品修改");
            System.out.println("3. 商品出库");
            System.out.println("4. 仓库盘点");
            System.out.println("5. 退出系统");
            System.out.println("请输入");
            int choice=input.nextInt();
            switch (choice){
                case 1:
                    System.out.println("进入1功能");
                    break;
                case 2:
                    System.out.println("进入2功能");
                    break;
                case 3:
                    System.out.println("进入3功能");
                    break;
                case 4:
                    System.out.println("进入4功能");
                    break;
                case 5:
                    System.out.println("退出菜单页面");
                    isRuning=false;
                    break;
                default:
                    System.out.println("输入错误，请重新选择");
            }
        }
    }
}