package grewmeet.schedulequeryservice.repository;

import grewmeet.schedulequeryservice.domain.ScheduleDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface ScheduleRepository extends MongoRepository<ScheduleDocument, UUID> {

    Optional<ScheduleDocument> findById(UUID id);

    Optional<ScheduleDocument> findByIdAndOwnerId(UUID id, UUID ownerId);

    Page<ScheduleDocument> findByOwnerIdAndStartAtBetween(UUID ownerId, LocalDateTime from, LocalDateTime to, Pageable pageable);

    Page<ScheduleDocument> findByOwnerId(UUID ownerId, Pageable pageable);
}
