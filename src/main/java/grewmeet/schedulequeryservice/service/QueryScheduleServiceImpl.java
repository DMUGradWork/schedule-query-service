package grewmeet.schedulequeryservice.service;

import grewmeet.schedulequeryservice.dto.ScheduleResponse;
import grewmeet.schedulequeryservice.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QueryScheduleServiceImpl implements QueryScheduleService {

    private final ScheduleRepository scheduleRepository;

    @Override
    public ScheduleResponse getById(UUID scheduleId, UUID ownerId) {
        return scheduleRepository
                .findByIdAndOwnerId(scheduleId, ownerId)
                .map(ScheduleResponse::from)
                .orElse(null);
    }

    @Override
    public Page<ScheduleResponse> getByOwnerOnDay(UUID ownerId, LocalDateTime day, Pageable pageable) {
        if (day == null) {
            return Page.empty(pageable);
        }
        LocalDateTime end = day.plusDays(1).minusNanos(1);
        return scheduleRepository
                .findByOwnerIdAndStartAtBetween(ownerId, day, end, pageable)
                .map(ScheduleResponse::from);
    }

    @Override
    public Page<ScheduleResponse> getByOwnerInRange(UUID ownerId, LocalDateTime from, LocalDateTime to, Pageable pageable) {
        return null;
    }

    @Override
    public Page<ScheduleResponse> getAllByOwner(UUID ownerId, Pageable pageable) {
        return scheduleRepository
                .findByOwnerId(ownerId, pageable)
                .map(ScheduleResponse::from);
    }
}
