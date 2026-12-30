package com.mokoman.nanimonoapp.feature.news.service;

import com.mokoman.nanimonoapp.entity.News;
import com.mokoman.nanimonoapp.feature.news.dto.NewsResponseDto;
import com.mokoman.nanimonoapp.feature.news.form.ShowNewsForm;
import com.mokoman.nanimonoapp.repository.NewsRepository;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

  private final NewsRepository repository;

  @Override
  public List<NewsResponseDto> fetchNews(Integer userId) {
    return convertNewsResponseDtos(repository.findByUsersId(userId));
  }

  @Override
  public List<NewsResponseDto> fetchNews() {
    return convertNewsResponseDtos(repository.findAll());
  }

  @Override
  public void createNews(ShowNewsForm form) {
    News news = convertNews(form);

    repository.save(news);
  }

  private News convertNews(ShowNewsForm form) {
    return News.builder()
        .users(null)
        .title(form.getTitle())
        .content(form.getContent())
        .thumbnailURL(form.getTumbnailUrl())
        .publishAt(OffsetDateTime.now())
        .updatedAt(OffsetDateTime.now())
        .isDeleted(false)
        .build();
  }

  private List<NewsResponseDto> convertNewsResponseDtos(List<News> news) {
    return news.stream()
        .map(entity ->
            NewsResponseDto.builder()
                .newsId(entity.getNewsId())
                .users(entity.getUsers())
                .title(entity.getTitle())
                .content(entity.getContent())
                .tumbnailUrl(entity.getThumbnailURL())
                .publishAt(entity.getPublishAt())
                .updatedAt(entity.getUpdatedAt())
                .isDeleted(entity.getIsDeleted())
                .build())
        .toList();
  }
}
