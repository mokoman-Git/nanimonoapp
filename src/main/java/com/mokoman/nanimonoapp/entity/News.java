package com.mokoman.nanimonoapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.Getter;

@Entity
@Table(name = "news")
@Builder
@Getter
public class News {

  @Id
  @Column(name = "news_id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer newsId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  private Users users;

  @Column(name = "title")
  private String title;

  @Column(name = "content")
  private String content;

  @Column(name = "thumbnail_url")
  private String thumbnailURL;

  @Column(name = "publish_at")
  private OffsetDateTime publishAt;

  @Column(name = "updated_at")
  private OffsetDateTime updatedAt;

  @Column(name = "is_deleted")
  private Boolean isDeleted;
}
