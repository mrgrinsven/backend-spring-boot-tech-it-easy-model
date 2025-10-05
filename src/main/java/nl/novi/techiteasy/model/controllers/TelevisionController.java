package nl.novi.techiteasy.model.controllers;


import nl.novi.techiteasy.model.exceptions.RecordNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/televisions")
public class TelevisionController {
    private int counter = 0;
    private final Map<Integer, String> televisionDataBase = new HashMap<>();

    @GetMapping
    public ResponseEntity<Map<Integer, String>> getAllTelevisions() {
        return ResponseEntity.ok(this.televisionDataBase);
    }

    @GetMapping("{/id}")
    public ResponseEntity<String> getTelevision(@PathVariable int id) {
        if (this.televisionDataBase.containsKey(id)) {
            return ResponseEntity.ok(this.televisionDataBase.get(id));
        }
        else if (id + 1 > this.televisionDataBase.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        else {
            throw new RecordNotFoundException("ID cannot be found");
        }

    }

    @PostMapping("/{id}")
    public ResponseEntity<String> addTelevision(@RequestBody String televisionName) {
        this.televisionDataBase.put(counter, televisionName);
        counter++;
        return ResponseEntity.created(null).body("television");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<Integer, String>> updateTelevision(@PathVariable int id, @RequestBody String televisionName) {
        this.televisionDataBase.put(id, televisionName);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Integer> deleteTelevision(@PathVariable int id) {
        this.televisionDataBase.remove(id);
        return ResponseEntity.noContent().build();
    }
}
