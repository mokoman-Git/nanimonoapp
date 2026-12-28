package com.mokoman.nanimonoapp.feature.news.dto;

import com.mokoman.nanimonoapp.entity.Users;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class NewsResponseDto {

  private Integer newsId;
  private Users users;
  private String title;
  private String content;
  private String tumbnailUrl;
  private OffsetDateTime publishAt;
  private OffsetDateTime updatedAt;
  private boolean isDeleted;
}
