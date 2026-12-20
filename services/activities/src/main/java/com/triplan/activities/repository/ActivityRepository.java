package com.triplan.activities.repository;

import com.triplan.activities.model.Activity;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityRepository extends MongoRepository<Activity, String> {

    List<Activity> findByCityIgnoreCase(String city);

    List<Activity> findByCategoryIgnoreCase(String category);

    List<Activity> findByCityIgnoreCaseAndCategoryIgnoreCase(String city, String category);
}