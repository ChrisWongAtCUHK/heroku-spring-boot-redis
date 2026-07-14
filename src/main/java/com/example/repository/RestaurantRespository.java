package com.example.repository;

import org.springframework.stereotype.Repository;

import com.example.model.Restaurant;
import com.redis.om.spring.repository.RedisDocumentRepository;

@Repository
public interface RestaurantRespository extends RedisDocumentRepository<Restaurant, String> {
  public Iterable<Restaurant> searchByCuisine(String cuisine);
}
