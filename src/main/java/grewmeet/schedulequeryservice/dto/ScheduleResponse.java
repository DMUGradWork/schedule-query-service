package grewmeet.schedulequeryservice.dto;

import grewmeet.schedulequeryservice.domain.ScheduleDocument;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScheduleResponse(
        UUID scheduleId,
        UUID ownerId,
        String title,
        String description,
        LocalDateTime startAt,
        LocalDateTime endAt
) {
    public static ScheduleResponse from(ScheduleDocument s) {
        return new ScheduleResponse(
                s.getId(),
                s.getOwnerId(),
                s.getTitle(),
                s.getDescription(),
                s.getStartAt(),
                s.getEndAt()
        );
    }
}

