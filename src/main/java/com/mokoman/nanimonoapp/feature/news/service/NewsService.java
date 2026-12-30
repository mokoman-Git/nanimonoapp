package com.mokoman.nanimonoapp.feature.news.service;

import com.mokoman.nanimonoapp.feature.news.dto.NewsResponseDto;
import com.mokoman.nanimonoapp.feature.news.form.ShowNewsForm;
import java.util.List;

public interface NewsService {

  public List<NewsResponseDto> fetchNews();

  public List<NewsResponseDto> fetchNews(Integer userId);

  public void createNews(ShowNewsForm form);
}
