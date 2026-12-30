package com.mokoman.nanimonoapp.feature.account;

import com.mokoman.nanimonoapp.feature.account.form.UsersForm;
import com.mokoman.nanimonoapp.feature.account.service.AccountService;
import java.sql.SQLException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AccountController {

  private final AccountService service;

  /**
   * アカウント画面
   *
   * @return
   */
  @GetMapping("/account")
  public String showAccountInfo() {
    return "account";
  }

  /**
   * アカウント登録画面
   *
   * @return
   */
  @GetMapping("/account/signup")
  public String showSignupForm() {
    return "account/signup";
  }

  /**
   * アカウント登録
   *
   * @return
   */
  @PostMapping("/account/signup")
  public String signup(@ModelAttribute UsersForm form, Model model) {
    try {
      service.signup(form);
      model.addAttribute("displayName", form.getDisplayName());
      return "account";
    } catch (SQLException e) {
      IO.println(e.getCause());
      return "account";
    }
  }
}
