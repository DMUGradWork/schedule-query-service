package grewmeet.schedulequeryservice.dto;

import java.time.LocalDateTime;

public record ScheduleDayRequest(
        LocalDateTime day
) {}

