package com.example.foodapp;

import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@CrossOrigin(origins = "*") // allow HTML/JS to access
public class FoodController {

    @PostMapping("/sortFoods")
    public List<String> sortFoods(@RequestBody List<String> foods) {
        String[] arr = foods.toArray(new String[0]);
        Arrays.sort(arr);
        return Arrays.asList(arr);
    }
}
