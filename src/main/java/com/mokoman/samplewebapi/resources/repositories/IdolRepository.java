package com.mokoman.samplewebapi.resources.repositories;

import com.mokoman.samplewebapi.resources.entity.Idol;
import java.sql.SQLException;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdolRepository extends JpaRepository<Idol, Integer> {

  Optional<Idol> findByIdolId(Integer idolId) throws SQLException;
}
