package com.mokoman.samplewebapi.api.idol.service;

import com.mokoman.samplewebapi.api.idol.dto.Idol;
import com.mokoman.samplewebapi.resources.repositories.IdolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class IdolServiceImpl implements IdolService {

  private final IdolRepository repository;

  @Override
  public Idol getIdolInfo(Integer idolId) throws Exception {
    return repository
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
