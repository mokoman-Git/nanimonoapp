package com.mokoman.nanimonoapp.feature.idol.service;

import com.mokoman.nanimonoapp.feature.idol.dto.ShowIdolInfoRequestDto;
import java.sql.SQLException;

public interface IdolService {

  /**
   * 指定したアイドルIDのアイドルの情報を取得
   *
   * @param idolId アイドルID
   * @return アイドルの情報
   * @throws Exception
   */
  ShowIdolInfoRequestDto getIdolInfo(Integer idolId) throws SQLException;
}
