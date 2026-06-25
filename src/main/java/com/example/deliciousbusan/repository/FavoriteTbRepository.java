package com.example.deliciousbusan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deliciousbusan.entity.FavoriteTb;
import com.example.deliciousbusan.entity.ShopTb;
import com.example.deliciousbusan.entity.UserTb;

public interface FavoriteTbRepository extends JpaRepository<FavoriteTb, Integer> {
  
    List<FavoriteTb> findByUser(UserTb user);
    List<FavoriteTb> findByShop(ShopTb shop);

}
