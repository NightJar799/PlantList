package plant.list.services;

import plant.list.entities.Plant;
import plant.list.repositories.PlantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlantService {

    private final PlantRepository plantRepository;

    public PlantService(PlantRepository plantRepository) {
        this.plantRepository = plantRepository;
    }

    public List<Plant> findAll() {
        return plantRepository.findAll();
    }

    public Optional<Plant> findById(Long id) {
        return plantRepository.findById(id);
    }

    public Plant save(Plant plant) {
        return plantRepository.save(plant);
    }

    public void deleteById(Long id) {
        plantRepository.deleteById(id);
    }

    public boolean existsByName(String name) {
        return plantRepository.existsByName(name);
    }

    public boolean existsByNameAndIdNot(String name, Long id) {
        return plantRepository.existsByNameAndIdNot(name, id);
    }
}