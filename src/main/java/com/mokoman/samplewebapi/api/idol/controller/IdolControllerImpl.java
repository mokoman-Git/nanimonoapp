package com.mokoman.samplewebapi.api.idol.controller;

import com.mokoman.samplewebapi.api.idol.dto.Idol;
import com.mokoman.samplewebapi.api.idol.service.IdolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// アノテーションは原則として実装クラス側に付与する

@RequiredArgsConstructor
@Controller
public class IdolControllerImpl implements IdolController {

  private final IdolService service;

  @Override
  @GetMapping("/index")
  public String index() {

    // ファイルの拡張子は記載しない
    return "index";
  }

  @Override
  @GetMapping("/idol")
  public String getIdolInfo(@RequestParam Integer idolId, Model model) {

    try {
      Idol idol = service.getIdolInfo(idolId);
      model.addAttribute("idolId", idol.getIdolId());
      model.addAttribute("name", idol.getName());
      model.addAttribute("age", idol.getAge());
      return "/idolInfo";
    } catch (Exception e) {
      IO.println(e.getMessage());
      return "failure";
    }
  }
}
