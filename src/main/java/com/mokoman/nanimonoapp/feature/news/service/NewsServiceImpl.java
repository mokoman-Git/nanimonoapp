package com.mokoman.nanimonoapp.feature.news.service;

import com.mokoman.nanimonoapp.feature.news.dto.NewsResponseDto;
import com.mokoman.nanimonoapp.repository.NewsRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

  private final NewsRepository repository;

  @Override
  public List<NewsResponseDto> fetchNews(Integer userId) {
    return repository.findByUsersId(userId).stream()
        .flatMap(List::stream)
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

  @Override
  public List<NewsResponseDto> fetchNews() {
    return new ArrayList<>();
  }
}
