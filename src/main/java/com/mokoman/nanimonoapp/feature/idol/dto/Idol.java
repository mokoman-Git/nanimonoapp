package com.mokoman.nanimonoapp.feature.idol.dto;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Idol {

  private Integer idolId;

  private String name;

  private Integer age;
}
