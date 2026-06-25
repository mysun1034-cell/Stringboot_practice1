package com.example.deliciousbusan.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.ToString;

@Entity
public class UserTb {
  @Id
  int userId;
  String userName;
  String email;
  String pass;
  String phoneNum;
  String regDate;

  @JsonIgnore
  @ToString.Exclude
  @OneToMany(mappedBy= "user")
  List<FavoriteTb> favorites = new ArrayList<>();


}
