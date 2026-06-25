package com.example.deliciousbusan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deliciousbusan.entity.ShopTb;

public interface ShopTbRepository extends JpaRepository<ShopTb, Integer> {
  
    List<ShopTb> findByShopNameContaining(String name);
    List<ShopTb> findByAddressContaining(String address);

}
