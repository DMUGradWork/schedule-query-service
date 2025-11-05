package grewmeet.schedulequeryservice.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
@Document(collection = "schedules")
@CompoundIndex(name = "ownerId_startAt_idx", def = "{'ownerId': 1, 'startAt': 1}")
public class ScheduleDocument {

    @Id
    private final UUID id; // scheduleId

    private final UUID ownerId;
    private final String title;
    private final String description; // nullable 허용
    private final LocalDateTime startAt;
    private final LocalDateTime endAt;
    private final String source;

    private final UUID studyGroupId;  // STUDY source용 필드 (nullable)
    private final UUID meetingId;     // STUDY source용 필드 (nullable)

    private final UUID datingMeetingUuid;  // DATING source용 필드 (nullable)

    private final long eventVersion;
    private final LocalDateTime occurredAt;
    private final LocalDateTime updatedAt;
}
