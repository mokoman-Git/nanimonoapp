package com.mokoman.nanimonoapp.repository;

import com.mokoman.nanimonoapp.entity.News;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NewsRepository extends JpaRepository<News, Integer> {

  public Optional<List<News>> findByUsersId(Integer userId);

  // public Optional<List<NewsResponseDto>> findByAll();
}
