package nl.novi.techiteasy.model.controllers;


import nl.novi.techiteasy.model.exceptions.RecordNotFoundException;
import nl.novi.techiteasy.model.models.Television;
import nl.novi.techiteasy.model.repositories.TelevisionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/televisions")
public class TelevisionController {

    private final TelevisionRepository repos;

    public TelevisionController(TelevisionRepository repos) {
        this.repos = repos;
    }

    @GetMapping
    public ResponseEntity<List<Television>> getAllTelevisions() {
        return ResponseEntity.ok(this.repos.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Television> getTelevision(@PathVariable Long id) {
        Optional<Television> op = this.repos.findById(id);
        if (op.isPresent()) {
            return ResponseEntity.ok(op.get());
        }
        else if (id + 1 > this.repos.findAll().size()) {
            throw new IndexOutOfBoundsException();
        }
        else {
            throw new RecordNotFoundException("ID cannot be found");
        }

    }

    @PostMapping
    public ResponseEntity<Television> createTelevision(@RequestBody Television television) {
        this.repos.save(television);
        String name = Long.toString(television.getId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{name}")
                .buildAndExpand(name).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Television> updateTelevision(@PathVariable Long id, @RequestBody Television newTelevision) {

        Optional<Television> television = repos.findById(id);

        if (television.isEmpty()) {
            throw new RecordNotFoundException("No television found with id: " + id);
        } else {
            Television putTelevision = television.get();
            putTelevision.setAvailableSize(newTelevision.getAvailableSize());
            putTelevision.setAmbiLight(newTelevision.getAmbiLight());
            putTelevision.setBluetooth(newTelevision.getBluetooth());
            putTelevision.setBrand(newTelevision.getBrand());
            putTelevision.setHdr(newTelevision.getHdr());
            putTelevision.setName(newTelevision.getName());
            putTelevision.setOriginalStock(newTelevision.getOriginalStock());
            putTelevision.setPrice(newTelevision.getPrice());
            putTelevision.setRefreshRate(newTelevision.getRefreshRate());
            putTelevision.setScreenQuality(newTelevision.getScreenQuality());
            putTelevision.setScreenType(newTelevision.getScreenType());
            putTelevision.setSmartTv(newTelevision.getSmartTv());
            putTelevision.setSold(newTelevision.getSold());
            putTelevision.setType(newTelevision.getType());
            putTelevision.setVoiceControl(newTelevision.getVoiceControl());
            putTelevision.setWifi(newTelevision.getWifi());

            Television returnTelevision = repos.save(putTelevision);
            return ResponseEntity.ok().body(returnTelevision);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Integer> deleteTelevision(@PathVariable Long id) {
        this.repos.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
