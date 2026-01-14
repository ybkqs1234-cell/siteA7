package service;

import entity.Merchandise;
import entity.Merchandise.Status;
import java.util.ArrayList;
import java.util.List;

// 周边服务类（适配MerchController）
public class MerchandiseService {
    // 模拟数据库存储周边
    private List<Merchandise> merchList = new ArrayList<>();
    private Long nextId = 1L;

    // 添加周边（适配控制器调用）
    public String addMerchandise(String name, String type, Status status, String condition, Long userId) {
        Merchandise merch = new Merchandise(name, type, status, condition, userId);
        merch.setId(nextId++);
        merchList.add(merch);
        return "周辺登録成功！ID：" + merch.getId() + " 名前：" + name;
    }

    // 根据用户ID查询周边列表（适配控制器调用）
    public List<Merchandise> getMerchListByUserId(Long userId) {
        // 过滤当前用户的周边
        List<Merchandise> userMerch = new ArrayList<>();
        for (Merchandise merch : merchList) {
            if (merch.getUserId().equals(userId)) {
                userMerch.add(merch);
            }
        }
        return userMerch;
    }
}