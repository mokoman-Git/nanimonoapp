package com.mokoman.nanimonoapp.feature.news.form;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ShowNewsForm {

  @NotBlank private String title;

  @NotBlank private String content;

  private String tumbnailUrl;
}
