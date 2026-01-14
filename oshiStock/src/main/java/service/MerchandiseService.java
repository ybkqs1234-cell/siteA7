package service;

import java.util.Date;
import java.util.List;

import dao.MerchandiseDAO;
import entity.Merchandise;

public class MerchandiseService {
    private MerchandiseDAO merchDAO = new MerchandiseDAO();

    public String addMerchandise(String name, String type, Merchandise.Status status, String condition, Long userId) {
        if (merchDAO.isDuplicate(name, userId)) {
            return "この周辺は既に登録済みです。重複して登録しないでください！";
        }
        Merchandise merch = new Merchandise(null, name, type, status, condition, new Date(), userId);
        merchDAO.addMerchandise(merch);
        return "周辺登録完了！ID：" + merch.getId();
    }

    public List<Merchandise> getMerchListByUserId(Long userId) {
        return merchDAO.findMerchByUserId(userId);
    }
}