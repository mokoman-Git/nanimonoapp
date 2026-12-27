package com.mokoman.nanimonoapp.feature.account.service;

import com.mokoman.nanimonoapp.feature.account.dto.UsersDto;
import java.sql.SQLException;

public interface AccountService {

  /**
   * アカウント登録
   *
   * @param dto ユーザーDto
   */
  void signup(UsersDto dto) throws SQLException;
}
