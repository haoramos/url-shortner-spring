package com.urlshortner.app.repository;

import com.urlshortner.app.entities.Url;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UrlRepository extends MongoRepository<Url, String> {
}
