package grewmeet.schedulequeryservice.event.schema;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScheduleCreated(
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
) {}

