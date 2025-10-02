package grewmeet.schedulequeryservice.service;

import grewmeet.schedulequeryservice.dto.ScheduleResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.UUID;

public interface QueryScheduleService {
    ScheduleResponse getById(UUID scheduleId, UUID ownerId);

    Page<ScheduleResponse> getByOwnerOnDay(UUID ownerId, LocalDateTime day, Pageable pageable);

    Page<ScheduleResponse> getByOwnerInRange(UUID ownerId, LocalDateTime from, LocalDateTime to, Pageable pageable);

    Page<ScheduleResponse> getAllByOwner(UUID ownerId, Pageable pageable);
}
