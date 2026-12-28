package com.mokoman.nanimonoapp.feature.news;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/news")
@Controller
public class NewsController {

  public String showNews() {
    return "news";
  }
}
