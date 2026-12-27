package com.mokoman.nanimonoapp.feature.account.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class UsersDto {

  @NotBlank
  @Size(min = 10, max = 30, message = "ユーザー名は10~30文字で入力してください。")
  private String userId;

  @NotBlank private String email;

  @NotBlank
  @Size(min = 10, max = 30, message = "ユーザー名は10~30文字で入力してください。")
  private String password;

  @NotBlank private String displayName;

  @NotBlank private String name;

  @NotNull
  @Min(value = 0)
  private Integer age;
}
