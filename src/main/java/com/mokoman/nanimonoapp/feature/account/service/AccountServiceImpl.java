package com.mokoman.nanimonoapp.feature.account.service;

import com.mokoman.nanimonoapp.entity.Users;
import com.mokoman.nanimonoapp.feature.account.dto.UsersDto;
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
  public void signup(UsersDto dto) throws SQLException {
    Users entity =
        Users.builder()
            .userId(dto.getUserId())
            .email(dto.getEmail())
            .password(passwordEncoder.encode(dto.getPassword()))
            .displayName(dto.getDisplayName())
            .name(dto.getName())
            .age(dto.getAge())
            .createdAt(OffsetDateTime.now())
            .updatedAt(OffsetDateTime.now())
            .isActive(true)
            .isDeleted(false)
            .build();
    repository.save(entity);
  }
}
