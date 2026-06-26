package plant.list.repositories;

import plant.list.entities.Record;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecordRepository extends JpaRepository<Record, Long> {
    List<Record> findByPlantIdOrderByRecordDateDesc(Long plantId);
}