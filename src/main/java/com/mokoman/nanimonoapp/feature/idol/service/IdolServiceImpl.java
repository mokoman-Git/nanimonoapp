package com.mokoman.nanimonoapp.feature.idol.service;

import com.mokoman.nanimonoapp.feature.idol.dto.Idol;
import com.mokoman.nanimonoapp.repository.IdolRepository;
import java.sql.SQLException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class IdolServiceImpl implements IdolService {

  private final IdolRepository idolRepository;

  @Override
  public Idol getIdolInfo(Integer idolId) throws SQLException {
    return idolRepository
        .findByIdolId(idolId)
        .map(entity ->
            Idol.builder()
                .idolId(entity.getIdolId())
                .name(entity.getName())
                .age(entity.getAge())
                .build())
        .orElseThrow(() -> new RuntimeException("指定したアイドルIDのアイドルは存在しません。"));
  }
}
