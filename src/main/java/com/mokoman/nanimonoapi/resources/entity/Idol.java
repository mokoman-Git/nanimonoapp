package com.mokoman.nanimonoapi.resources.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

import com.mokoman.nanimonoapi.utils.CodeConstants;

import lombok.Getter;

@Entity
@Table(name = "idol_mst")
@Getter
public class Idol {

  @Id
  @Column(name = "idol_id")
  private Integer idolId;

  @Column(name = "name")
  private String name;

  @Column(name = "name_kana")
  private String name_kana;

  @Column(name = "last_name")
  private String last_name;

  @Column(name = "first_name")
  private String first_name;

  @Column(name = "first_name_kana")
  private String first_name_kana;

  @Column(name = "last_name_kana")
  private String last_name_kana;

  @Column(name = "age")
  private Integer age;

  @Column(name = "color")
  private CodeConstants.MemberColor color;

  @Column(name = "birtday")
  private Date birtday;
}
