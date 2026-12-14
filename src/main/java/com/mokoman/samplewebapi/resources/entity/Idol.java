package com.mokoman.samplewebapi.resources.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "idol")
@Getter
public class Idol {

  @Id
  @Column(name = "idol_id")
  private Integer idolId;

  @Column(name = "name")
  private String name;

  @Column(name = "age")
  private Integer age;
}
