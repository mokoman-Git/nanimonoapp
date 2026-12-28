package com.mokoman.nanimonoapp.feature.news.service;

import com.mokoman.nanimonoapp.feature.news.dto.NewsResponseDto;
import java.util.List;

public interface NewsService {

  public List<NewsResponseDto> fetchNews();

  public List<NewsResponseDto> fetchNews(Integer userId);
}
