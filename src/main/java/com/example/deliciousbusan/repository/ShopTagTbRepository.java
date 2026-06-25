package com.example.deliciousbusan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deliciousbusan.entity.ShopTagTb;
import com.example.deliciousbusan.entity.ShopTb;
import com.example.deliciousbusan.entity.TagTb;

public interface ShopTagTbRepository extends JpaRepository<ShopTagTb, Integer> {
 
    List<ShopTagTb> findByTag(TagTb tag);
    List<ShopTagTb> findByShop(ShopTb shop);
    
}



