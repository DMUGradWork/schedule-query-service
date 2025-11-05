package grewmeet.schedulequeryservice.service;

import grewmeet.schedulequeryservice.domain.ScheduleDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectionServiceImpl implements ProjectionService {

    private final MongoTemplate mongoTemplate;

    @Override
    public void applyCreated(UUID scheduleId,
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
                             LocalDateTime occurredAt) {
        Query q = new Query()
                .addCriteria(Criteria.where("_id").is(scheduleId))
                .addCriteria(new Criteria().orOperator(
                        Criteria.where("eventVersion").lt(version),
                        Criteria.where("eventVersion").exists(false)
                ));

        Update u = new Update()
                .set("ownerId", ownerId)
                .set("title", title)
                .set("description", description)
                .set("startAt", startAt)
                .set("endAt", endAt)
                .set("source", source)
                .set("studyGroupId", studyGroupId)
                .set("meetingId", meetingId)
                .set("datingMeetingUuid", datingMeetingUuid)
                .set("eventVersion", version)
                .set("occurredAt", occurredAt)
                .set("updatedAt", LocalDateTime.now());

        mongoTemplate.upsert(q, u, ScheduleDocument.class);
    }

    @Override
    public void applyUpdated(UUID scheduleId,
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
                             LocalDateTime occurredAt) {
        Query q = new Query()
                .addCriteria(Criteria.where("_id").is(scheduleId))
                .addCriteria(new Criteria().orOperator(
                        Criteria.where("eventVersion").lt(version),
                        Criteria.where("eventVersion").exists(false)
                ));

        Update u = new Update()
                .set("ownerId", ownerId)
                .set("title", title)
                .set("description", description)
                .set("startAt", startAt)
                .set("endAt", endAt)
                .set("source", source)
                .set("studyGroupId", studyGroupId)
                .set("meetingId", meetingId)
                .set("datingMeetingUuid", datingMeetingUuid)
                .set("eventVersion", version)
                .set("occurredAt", occurredAt)
                .set("updatedAt", LocalDateTime.now());

        mongoTemplate.upsert(q, u, ScheduleDocument.class);
    }

    @Override
    public void applyDeleted(UUID scheduleId,
                             long version) {
        Query q = new Query()
                .addCriteria(Criteria.where("_id").is(scheduleId))
                .addCriteria(Criteria.where("eventVersion").lt(version));
        mongoTemplate.remove(q, ScheduleDocument.class);
    }
}
