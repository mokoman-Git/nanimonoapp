package com.mokoman.nanimonoapp.feature.account.service;

import com.mokoman.nanimonoapp.feature.account.form.UsersForm;
import java.sql.SQLException;

public interface AccountService {

  /**
   * アカウント登録
   *
   * @param dto ユーザーDto
   */
  void signup(UsersForm form) throws SQLException;
}
