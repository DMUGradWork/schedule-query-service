package grewmeet.schedulequeryservice.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ScheduleDayRequest(
        @NotNull LocalDateTime day
) {}
