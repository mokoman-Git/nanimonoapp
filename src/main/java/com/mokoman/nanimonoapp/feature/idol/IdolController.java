package com.mokoman.nanimonoapp.feature.idol;

import com.mokoman.nanimonoapp.feature.idol.dto.ShowIdolInfoRequestDto;
import com.mokoman.nanimonoapp.feature.idol.service.IdolService;
import java.sql.SQLException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// エンドポイント以外のアノテーションは原則として実装クラス側に付与する
@RequiredArgsConstructor
@Controller
public class IdolController {

  private final IdolService service;

  /**
   * webのトップページを返却
   *
   * @return
   */
  @GetMapping("/")
  public String index() {

    // ファイルの拡張子は記載しない
    return "index";
  }

  /**
   * 指定したアイドルIDのアイドルの情報を返却
   *
   * @param idolId
   * @param model
   * @return
   */
  @GetMapping("/idol")
  public String showIdolInfo(@RequestParam Integer idolId, Model model) {

    try {
      ShowIdolInfoRequestDto idol = service.getIdolInfo(idolId);
      model.addAttribute("idolId", idol.getIdolId());
      model.addAttribute("name", idol.getName());
      model.addAttribute("age", idol.getAge());
      return "/idolInfo";
    } catch (SQLException e) {
      IO.println(e.getCause());
      return "failure";
    }
  }
}
