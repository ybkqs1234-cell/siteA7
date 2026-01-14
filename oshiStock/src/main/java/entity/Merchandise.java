package entity;

import java.util.Date;

public class Merchandise {
    public enum Status {
        OWNED("所有中"), EXCHANGEABLE("交換可能"), WANTED("求購中");
        private final String desc;
        Status(String desc) { this.desc = desc; }
        public String getDesc() { return desc; }
    }

    private Long id;
    private String name;
    private String type;
    private Status status;
    private String condition;
    private Date purchaseDate;
    private Long userId;

    public Merchandise() {}

    public Merchandise(Long id, String name, String type, Status status, String condition, Date purchaseDate, Long userId) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
        this.condition = condition;
        this.purchaseDate = purchaseDate;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}