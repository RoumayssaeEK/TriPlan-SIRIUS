package com.triplan.activities.controller;

import com.triplan.activities.model.Activity;
import com.triplan.activities.service.ActivityService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activities")
public class ActivityController {

    private final ActivityService service;

    public ActivityController(ActivityService service) {
        this.service = service;
    }

    @GetMapping
    public List<Activity> list(@RequestParam(required = false) String city,
                               @RequestParam(required = false) String category) {
        return service.search(city, category);
    }

    @GetMapping("/{id}")
    public Activity getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Activity create(@Valid @RequestBody Activity activity) {
        return service.create(activity);
    }

    @PutMapping("/{id}")
    public Activity update(@PathVariable String id, @Valid @RequestBody Activity activity) {
        return service.update(id, activity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}