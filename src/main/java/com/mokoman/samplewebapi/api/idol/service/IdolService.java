package com.mokoman.samplewebapi.api.idol.service;

import com.mokoman.samplewebapi.api.idol.dto.Idol;

public interface IdolService {

  Idol getIdolInfo(Integer idolId) throws Exception;
}
