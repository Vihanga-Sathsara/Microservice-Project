package lk.ijse.zoneservice.repository;

import lk.ijse.zoneservice.model.ZoneModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZoneRepository extends JpaRepository<ZoneModel, Long> {
}
