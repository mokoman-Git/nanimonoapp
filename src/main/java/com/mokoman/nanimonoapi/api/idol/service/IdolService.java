package com.mokoman.nanimonoapi.api.idol.service;

import com.mokoman.nanimonoapi.api.idol.dto.Idol;

public interface IdolService {

  Idol getIdolInfo(Integer idolId) throws Exception;
}
