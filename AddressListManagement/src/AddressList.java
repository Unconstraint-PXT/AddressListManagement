public class AddressList {
    private String id;       //联系人编号
    public String name;     //联系人姓名
    private String phoneNumber;      //联系人电话
    public String remark;       //联系人备注(可为空）

    public AddressList() {
    }
    //全参构造
    public AddressList(String id, String name, String phoneNumber, String remark) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.remark = remark;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "AddressList{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", remark='" + remark + '\'' +
                '}';
    }
}
