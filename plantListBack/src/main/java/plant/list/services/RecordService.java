package plant.list.services;

import plant.list.entities.Record;
import plant.list.repositories.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecordService {

    private final RecordRepository recordRepository;

    public RecordService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    public List<Record> findByPlantId(Long plantId) {
        return recordRepository.findByPlantIdOrderByRecordDateDesc(plantId);
    }

    public Optional<Record> findById(Long id) {
        return recordRepository.findById(id);
    }

    public Record save(Record record) {
        return recordRepository.save(record);
    }

    public void deleteById(Long id) {
        recordRepository.deleteById(id);
    }
}