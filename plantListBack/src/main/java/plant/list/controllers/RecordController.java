package plant.list.controllers;

import plant.list.entities.Record;
import plant.list.services.RecordService;
import plant.list.services.PlantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@CrossOrigin(origins = "http://localhost:3000")
public class RecordController {

    private final RecordService recordService;
    private final PlantService plantService;

    public RecordController(RecordService recordService, PlantService plantService) {
        this.recordService = recordService;
        this.plantService = plantService;
    }

    @GetMapping("/plant/{plantId}")
    public List<Record> getByPlant(@PathVariable Long plantId) {
        return recordService.findByPlantId(plantId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Record> getById(@PathVariable Long id) {
        return recordService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Record record) {
        if (!plantService.findById(record.getPlant().getId()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Растение c id " + record.getPlant().getId() + " не найдено");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(recordService.save(record));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Record record) {
        if (!recordService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        if (!plantService.findById(record.getPlant().getId()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Растение c id " + record.getPlant().getId() + " не найдено");
        }
        record.setId(id);
        return ResponseEntity.ok(recordService.save(record));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        recordService.deleteById(id);
    }
}