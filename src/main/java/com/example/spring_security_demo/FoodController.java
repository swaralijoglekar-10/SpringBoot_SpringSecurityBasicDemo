package com.example.spring_security_demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/foods")
public class FoodController {
    
    private List<FoodItem> mockDatabase =
            new ArrayList<>(List.of(
                    new FoodItem(1, "Soya Chunks", 345, 52),
                    new FoodItem(2, "Apple", 95, 0.5))
            );
    
    // Requires ROLE_USER 
    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoods(){
        System.out.println("Successfully authorized for GET access");
        return ResponseEntity.ok(mockDatabase);
    }
    
    // Requires ROLE_CONTRIBUTOR
    @PostMapping
    public ResponseEntity<String> createFood(@RequestBody FoodItem newFood) {
        System.out.println("LOG: Successfully authorized for POST access.");
        // Mock DB add
        mockDatabase.add(newFood);
        return ResponseEntity.ok("Food item '" + newFood.getName() + "' created successfully! (Requires CONTRIBUTOR)");
    }
    
    // Requires ROLE_ADMIN
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFood(@PathVariable Long id, @RequestBody FoodItem removeFood) {
        System.out.println("LOG: Successfully authorized for DELETE access.");
        // Mock DB delete
        mockDatabase.remove(removeFood);
        return ResponseEntity.ok("Food item with ID " + id + " deleted successfully! (Requires ADMIN)");
    }
}
