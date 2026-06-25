package com.example.deliciousbusan.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.ToString;

@Entity
public class TagTb {
  @Id
  int tagId;
  String tagName;
  int hitCnt;

  @JsonIgnore
  @ToString.Exclude
  @OneToMany(mappedBy="tag")
  List<ShopTagTb> shopTags = new ArrayList<>();


}
