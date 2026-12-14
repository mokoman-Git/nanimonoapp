package com.mokoman.samplewebapi.api.idol.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

public interface IdolController {

  /**
   * webのトップページを返却
   *
   * @return
   */
  String index();

  /**
   * 指定したアイドルIDのアイドルの情報を返却
   *
   * @param idolId
   * @param model
   * @return
   */
  String getIdolInfo(@RequestParam Integer idolId, Model model);
}
