# 通讯录管理系统（AddressListManagement）

Java 基础控制台版通讯录管理系统，使用 `ArrayList<AddressList>` 在内存中管理联系人，支持添加、查询、修改、删除与搜索。适用于 Java 基础语法与面向对象实训。

## 功能特性

- **主菜单显示**：展示功能列表并进入对应操作
- **添加联系人**：校验编号与电话不重复，备注可选「朋友 / 家人 / 同事」
- **查询联系人**：显示全部联系人，或按编号查询单个联系人
- **修改联系人**：按编号定位并更新姓名、电话、备注
- **删除联系人**：按编号删除，删除前需输入 `y` 二次确认
- **搜索联系人**：支持按姓名或电话进行模糊匹配（`contains`）
- **退出系统**：结束程序运行

程序启动时预置 5 条示例联系人（张三、李四、王五、赵六、孙七），便于直接体验各项功能。

## 目录结构

```text
.
├── README.md                                   # 项目说明
├── .gitignore                                  # 根目录忽略规则
├── 实训报告.docx                                # 实训报告
├── 4-Java基础控制台版通讯录管理系统需求文档.docx  # 需求文档
└── AddressListManagement/                      # IntelliJ IDEA 项目
    ├── .gitignore
    ├── AddressListManagement.iml
    ├── .idea/                                  # IDEA 项目配置
    ├── src/
    │   ├── AddressList.java                    # 联系人实体类
    │   ├── run.java                            # 控制台主程序（菜单与业务逻辑）
    │   └── Main.java                           # IDEA 新建项目自带的示例程序
    └── out/production/AddressListManagement/   # 已编译的 .class 文件
```

## 环境要求

- 项目配置使用 **JDK 25**（见 `AddressListManagement/.idea/misc.xml`）
- `run.java` 使用了 `switch` 表达式，需 **JDK 14 及以上**
- `Main.java` 使用了 Java 25 的简化源文件与 `java.lang.IO.println`，需 **JDK 25**

## 运行方式

### 方式一：IntelliJ IDEA（推荐）

1. 用 IntelliJ IDEA 打开 `AddressListManagement` 目录
2. 将 Project SDK 设置为 JDK 25
3. 运行 `src/run.java` 中的 `main` 方法，按控制台提示输入 `1`–`7` 选择功能
4. `src/Main.java` 仅是 IDEA 创建项目时生成的 Hello World 示例，不是通讯录入口

### 方式二：命令行编译运行

```bash
cd AddressListManagement

# 编译主程序与实体类
javac -d out src/AddressList.java src/run.java

# 启动通讯录管理系统（JDK 14+）
java -cp out run
```

如需运行 `Main.java`（JDK 25）：

```bash
java src/Main.java
```

## 使用说明

- 数据仅保存在内存的 `ArrayList` 中，**未做文件持久化**，退出程序后本次新增或修改的数据不会保留
- 添加联系人时，编号和电话均不可与已有联系人重复
- 备注通过数字选择：1 朋友、2 家人、3 同事，其他输入默认为空
- 输入非菜单数字时会提示「输入错误，请重新输入！」
