package entity;

// 周边实体类（适配MerchController）
public class Merchandise {
    // 状态枚举（必须与控制器中的Status匹配）
    public enum Status {
        OWNED,       // 拥有
        EXCHANGEABLE,// 可交换
        WANTED       // 想要
    }

    private Long id;
    private String name;
    private String type;
    private Status status;
    private String condition;
    private Long userId;

    // 空构造器
    public Merchandise() {}

    // 带参构造器
    public Merchandise(String name, String type, Status status, String condition, Long userId) {
        this.name = name;
        this.type = type;
        this.status = status;
        this.condition = condition;
        this.userId = userId;
    }

    // 所有属性的getter/setter（缺一不可）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}