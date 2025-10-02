package grewmeet.schedulequeryservice.event;

import grewmeet.schedulequeryservice.event.schema.ScheduleCreated;
import grewmeet.schedulequeryservice.event.schema.ScheduleDeleted;
import grewmeet.schedulequeryservice.event.schema.ScheduleUpdated;
import grewmeet.schedulequeryservice.service.ProjectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@KafkaListener(topics = "schedule.events", groupId = "schedule-query-service")
public class ScheduleEventListener {

    private final ProjectionService projectionService;

    @KafkaHandler
    public void onCreated(ScheduleCreated event) {
        projectionService.applyCreated(
                event.scheduleId(),
                event.ownerId(),
                event.title(),
                event.description(),
                event.startAt(),
                event.endAt(),
                event.source(),
                event.version(),
                event.occurredAt()
        );
    }

    @KafkaHandler
    public void onUpdated(ScheduleUpdated event) {
        projectionService.applyUpdated(
                event.scheduleId(),
                event.ownerId(),
                event.title(),
                event.description(),
                event.startAt(),
                event.endAt(),
                event.source(),
                event.version(),
                event.occurredAt()
        );
    }

    @KafkaHandler
    public void onDeleted(ScheduleDeleted event) {
        projectionService.applyDeleted(event.scheduleId(), event.version());
    }
}

