package com.example.deliciousbusan.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.ToString;

@Entity
public class ShopTb {
  @Id
  int shopId;
  String shopName;
  String shopDesc;
  String address;
  String telNum;
  String parkingInfo;
  String latitude;
  String longitude;
  String regDate;

  @JsonIgnore
  @ToString.Exclude
  @OneToMany(mappedBy="shop")
  List<ShopTagTb> shopTags = new ArrayList<>();

  @JsonIgnore
  @ToString.Exclude
  @OneToMany(mappedBy="shop")
  List<FavoriteTb> favorites = new ArrayList<>();


}
