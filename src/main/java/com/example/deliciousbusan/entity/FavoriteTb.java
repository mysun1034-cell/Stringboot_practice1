package com.example.deliciousbusan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class FavoriteTb {
  @Id
  int id;

  String regDate;

  @ManyToOne
  @JoinColumn(name = "user_id")
  UserTb user;

  @ManyToOne
  @JoinColumn(name = "shop_id")
  ShopTb shop;


}
