package com.tarifario360.api.repository;

import com.tarifario360.api.model.ConfiguracaoGeral;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfiguracaoGeralRepository extends MongoRepository<ConfiguracaoGeral, String> {
}
