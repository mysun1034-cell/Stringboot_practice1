package com.example.deliciousbusan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ShopTagTb {
  @Id
  int seq;

  @ManyToOne
  @JoinColumn(name = "shop_id")
  ShopTb shop;

  @ManyToOne
  @JoinColumn(name = "tag_id")
  TagTb tag;


}
