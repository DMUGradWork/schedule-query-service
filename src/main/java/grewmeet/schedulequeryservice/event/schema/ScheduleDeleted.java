package grewmeet.schedulequeryservice.event.schema;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScheduleDeleted(
        UUID scheduleId,
        UUID ownerId,
        String source,
        long version,
        LocalDateTime occurredAt
) {}

