package com.triplan.activities.service;

import com.triplan.activities.exception.ActivityNotFoundException;
import com.triplan.activities.model.Activity;
import com.triplan.activities.repository.ActivityRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ActivityService {

    private final ActivityRepository repository;

    public ActivityService(ActivityRepository repository) {
        this.repository = repository;
    }

    public List<Activity> search(String city, String category) {
        if (city != null && category != null) {
            return repository.findByCityIgnoreCaseAndCategoryIgnoreCase(city, category);
        }
        if (city != null) {
            return repository.findByCityIgnoreCase(city);
        }
        if (category != null) {
            return repository.findByCategoryIgnoreCase(category);
        }
        return repository.findAll();
    }

    public Activity findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ActivityNotFoundException(id));
    }

    public Activity create(Activity activity) {
        activity.setId(null); // let MongoDB generate the id
        return repository.save(activity);
    }

    public Activity update(String id, Activity activity) {
        if (!repository.existsById(id)) {
            throw new ActivityNotFoundException(id);
        }
        activity.setId(id);
        return repository.save(activity);
    }

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new ActivityNotFoundException(id);
        }
        repository.deleteById(id);
    }
}