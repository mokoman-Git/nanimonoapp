package com.mokoman.nanimonoapp.feature.account.service;

import com.mokoman.nanimonoapp.entity.Users;
import com.mokoman.nanimonoapp.feature.account.form.UsersForm;
import com.mokoman.nanimonoapp.repository.UserRepository;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AccountServiceImpl implements AccountService {

  private final UserRepository repository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public void signup(UsersForm form) throws SQLException {
    Users entity =
        Users.builder()
            .userId(form.getUserId())
            .email(form.getEmail())
            .password(passwordEncoder.encode(form.getPassword()))
            .displayName(form.getDisplayName())
            .name(form.getName())
            .age(form.getAge())
            .createdAt(OffsetDateTime.now())
            .updatedAt(OffsetDateTime.now())
            .isActive(true)
            .isDeleted(false)
            .build();
    repository.save(entity);
  }
}
