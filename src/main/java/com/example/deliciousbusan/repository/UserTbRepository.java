package com.example.deliciousbusan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deliciousbusan.entity.ShopTb;
import com.example.deliciousbusan.entity.TagTb;
import com.example.deliciousbusan.entity.UserTb;

public interface UserTbRepository extends JpaRepository<UserTb, Integer> {
    TagTb findByTagName(String name);         // 하나
    List<ShopTb> findByShopNameContaining(String name);
  
}
