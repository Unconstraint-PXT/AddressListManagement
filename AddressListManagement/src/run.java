import java.util.ArrayList;
import java.util.Scanner;

    /**
     * 通讯录管理系统主程序
    */
public class run {
        static ArrayList<AddressList> list = new ArrayList<>();

        static {
            list.add(new AddressList("1", "张三", "12345678901", "同事"));
            list.add(new AddressList("2", "李四", "12345678902", "朋友"));
            list.add(new AddressList("3", "王五", "12345678903", "家人"));
            list.add(new AddressList("4", "赵六", "12345678904", "朋友"));
            list.add(new AddressList("5", "孙七", "12345678905", "同事"));
        }


        /**
         * 通讯录管理系统主页面
         */
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("------欢迎来到通讯录管理系统------");
                System.out.println("1. 主菜单显示");
                System.out.println("2. 添加联系人");
                System.out.println("3. 查询联系人");
                System.out.println("4. 修改联系人");
                System.out.println("5. 删除联系人");
                System.out.println("6. 搜索联系人");
                System.out.println("7. 退出系统");
                System.out.println("请输入您的选择：");
                String choice = sc.next();
                switch (choice) {
                    case "1":
                        System.out.println("主菜单显示");
                        menu(sc);
                        break;
                    case "2":
                        System.out.println("添加联系人");
                        addAddress(sc);
                        break;
                    case "3":
                        System.out.println("查询联系人");
                        queryable();
                        everyone(sc);
                        break;
                    case "4":
                        System.out.println("修改联系人");
                        setAddress(sc);
                        break;
                    case "5":
                        System.out.println("删除联系人");
                        deleteAddress(sc);
                        break;
                    case "6":
                        System.out.println("搜索联系人");
                        searchAddress(sc);
                        break;
                    case "7":
                        System.out.println("退出系统");
                        System.out.println("感谢使用通讯录管理系统，祝您使用愉快，再见！");
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("输入错误，请重新输入！");
                        break;
                }
            }
        }


    /**
     * 主菜单模块
     */
    public static void menu(Scanner sc) {
        System.out.println("1. 添加联系人");
        System.out.println("2. 查询联系人");
        System.out.println("3. 修改联系人");
        System.out.println("4. 删除联系人");
        System.out.println("5. 搜索联系人");
        System.out.println("6. 退出系统");
        System.out.println("请输入您的选择：");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("添加联系人");
                addAddress(sc);
                break;
            case 2:
                System.out.println("查询联系人");
                queryable();
                everyone(sc);
                break;
            case 3:
                System.out.println("修改联系人");
                setAddress(sc);
                break;
            case 4:
                System.out.println("删除联系人");
                deleteAddress(sc);
                break;
            case 5:
                System.out.println("搜索联系人");
                searchAddress(sc);
                break;
            case 6:
                System.out.println("退出系统");
                System.out.println("感谢使用通讯录管理系统，祝您使用愉快，再见！");
                sc.close();
                System.exit(0);
                break;
            default:
                System.out.println("输入错误，请重新输入！");
        }
    }


    /**
     * 添加联系人
     */
    private static void addAddress(Scanner sc) {
        String id;
        String name;
        String phoneNumber;
        String remark;

        System.out.println("请输入联系人编号：");
        id = sc.next();
        for (AddressList value : list) {
            if (value.getId().equals(id)) {
                System.out.println("该联系人编号已存在，添加失败！");
                return;
            }
        }

        System.out.println("请输入联系人姓名：");
        name = sc.next();
        if (name.isEmpty()) {
            System.out.println("姓名不可为空，请重新输入！");
            return;
        }

        System.out.println("请输入联系人电话：");
        phoneNumber = sc.next();
        for (AddressList value : list) {
            if (value.getPhoneNumber().equals(phoneNumber)) {
                System.out.println("该联系人电话已存在，添加失败！");
                return;
            }
        }

        System.out.println("请选择联系人备注(可为空）：");
        System.out.println("1. 朋友");
        System.out.println("2. 家人");
        System.out.println("3. 同事");
        int choice = sc.nextInt();
        remark = switch (choice) {
            case 1 -> "朋友";
            case 2 -> "家人";
            case 3 -> "同事";
            default -> " ";
        };

        AddressList addressList = new AddressList(id, name, phoneNumber, remark);
        list.add(addressList);
        System.out.println("联系人添加成功！");
    }


    /**
     * 查询联系人
     * 查询所有联系人，按联系人编码查询单个联系人
     */
    private static void queryable() {
        System.out.println("查询所有联系人");
        if(list.isEmpty()){
            System.out.println("通讯录为空！");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }

    public static void everyone(Scanner sc){
        System.out.println("请输入联系人编号：");
        String id = sc.next();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                System.out.println(list.get(i));
                System.out.println("查询完成！");
                return;
            }
        }
        System.out.println("该联系人不存在！");
    }

    /**
     * 修改联系人
     */
    private static void setAddress(Scanner sc) {
        System.out.println("请输入联系人编号：");
        String id = sc.next();

        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                found = true;
                System.out.println("当前联系人信息：");
                System.out.println(list.get(i));

                String name;
                String phoneNumber;
                String newRemark;

                System.out.println("请输入新的联系人姓名：");
                name = sc.next();
                System.out.println("请输入新的联系人电话：");
                phoneNumber = sc.next();
                System.out.println("请选择新的联系人备注(可为空）：");
                System.out.println("1. 朋友");
                System.out.println("2. 家人");
                System.out.println("3. 同事");
                int choice = sc.nextInt();
                newRemark = switch (choice) {
                    case 1 -> "朋友";
                    case 2 -> "家人";
                    case 3 -> "同事";
                    default -> " ";
                };

                AddressList address = new AddressList(id, name, phoneNumber, newRemark);
                list.set(i, address);
                System.out.println("联系人修改成功！");
                return;
            }
        }
        if (!found) {
            System.out.println("该联系人不存在，修改失败！");
        }
    }

    /**
     * 删除联系人
     */
    private static void deleteAddress(Scanner sc) {
        System.out.println("请输入联系人编号：");
        String id = sc.next();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                System.out.println("确认删除以下联系人？(y/n)");
                System.out.println(list.get(i));
                String confirm = sc.next();
                if (confirm.equalsIgnoreCase("y")) {
                    list.remove(i);
                    System.out.println("联系人删除成功！");
                } else {
                    System.out.println("取消删除！");
                }
                return;
            }
        }
        System.out.println("该联系人不存在，删除失败！");
    }

    /**
     * 搜索联系人
     */
    private static void searchAddress(Scanner sc) {
        while (true) {
            System.out.println("请选择搜索方式：");
            System.out.println("1. 按姓名搜索");
            System.out.println("2. 按电话搜索");
            System.out.println("3. 返回上级菜单");
            int choice = sc.nextInt();
            if(choice == 1){
                System.out.println("请输入联系人姓名：");
                String name = sc.next();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).getName().contains(name)) {
                        System.out.println(list.get(i));
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("未找到匹配的联系人！");
                }
                System.out.println("搜索完成！");
                return;
            }
            else if(choice == 2){
                System.out.println("请输入联系人电话：");
                String phoneNumber = sc.next();
                boolean found = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).getPhoneNumber().contains(phoneNumber)) {
                        System.out.println(list.get(i));
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("未找到匹配的联系人！");
                }
                System.out.println("搜索完成！");
                return;
            }
            else if(choice == 3){
                return;
            }
            else {
                System.out.println("输入错误，请输入1-2之间的数字选择搜索方式！");
            }
        }
    }
}
