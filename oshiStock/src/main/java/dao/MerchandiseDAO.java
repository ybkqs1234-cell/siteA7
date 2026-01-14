package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import entity.Merchandise;

public class MerchandiseDAO {
    private static List<Merchandise> merchList = new ArrayList<>();
    private static Long autoId = 1L;

    public void addMerchandise(Merchandise merch) {
        merch.setId(autoId++);
        merchList.add(merch);
    }

    public List<Merchandise> findMerchByUserId(Long userId) {
        return merchList.stream()
                .filter(m -> m.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public boolean isDuplicate(String merchName, Long userId) {
        return merchList.stream()
                .anyMatch(m -> m.getName().equals(merchName) && m.getUserId().equals(userId));
    }

    public Optional<Merchandise> findMerchById(Long merchId) {
        return merchList.stream().filter(m -> m.getId().equals(merchId)).findFirst();
    }
}