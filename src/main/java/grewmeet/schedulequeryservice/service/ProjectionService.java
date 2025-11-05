package grewmeet.schedulequeryservice.service;

import java.time.LocalDateTime;
import java.util.UUID;

public interface ProjectionService {
    void applyCreated(
            UUID scheduleId,
            UUID ownerId,
            String title,
            String description,
            LocalDateTime startAt,
            LocalDateTime endAt,
            String source,
            UUID studyGroupId,
            UUID meetingId,
            UUID datingMeetingUuid,
            long version,
            LocalDateTime occurredAt
    );

    void applyUpdated(
            UUID scheduleId,
            UUID ownerId,
            String title,
            String description,
            LocalDateTime startAt,
            LocalDateTime endAt,
            String source,
            UUID studyGroupId,
            UUID meetingId,
            UUID datingMeetingUuid,
            long version,
            LocalDateTime occurredAt
    );

    void applyDeleted(UUID scheduleId, long version);
}

