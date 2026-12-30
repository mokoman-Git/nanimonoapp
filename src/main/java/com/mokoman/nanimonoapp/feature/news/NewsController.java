package com.mokoman.nanimonoapp.feature.news;

import com.mokoman.nanimonoapp.feature.news.dto.NewsResponseDto;
import com.mokoman.nanimonoapp.feature.news.form.ShowNewsForm;
import com.mokoman.nanimonoapp.feature.news.service.NewsService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/news")
@Controller
@RequiredArgsConstructor
public class NewsController {

  private final NewsService service;

  @GetMapping
  public String showNews(Model model) {
    List<NewsResponseDto> news = service.fetchNews();

    model.addAttribute("news", news);
    return "news";
  }

  @PostMapping("/post")
  public void postNews(@ModelAttribute ShowNewsForm form) {
    service.createNews(form);
  }
}
