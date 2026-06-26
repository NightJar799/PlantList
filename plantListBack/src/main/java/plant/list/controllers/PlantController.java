package plant.list.controllers;

import plant.list.entities.Plant;
import plant.list.services.PlantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
@CrossOrigin(origins = "http://localhost:3000")
public class PlantController {

    private final PlantService plantService;

    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    @GetMapping
    public List<Plant> getAll() {
        return plantService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plant> getById(@PathVariable Long id) {
        return plantService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Plant plant) {
        if (plantService.existsByName(plant.getName())) {
            return ResponseEntity.badRequest()
                    .body("Растение с таким именем уже существует");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(plantService.save(plant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Plant plant) {
        if (!plantService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        if (plantService.existsByNameAndIdNot(plant.getName(), id)) {
            return ResponseEntity.badRequest()
                    .body("Растение с таким именем уже существует");
        }
        plant.setId(id);
        return ResponseEntity.ok(plantService.save(plant));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        plantService.deleteById(id);
    }
}