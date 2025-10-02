package grewmeet.schedulequeryservice.controller;

import grewmeet.schedulequeryservice.dto.ScheduleDayRequest;
import grewmeet.schedulequeryservice.dto.ScheduleResponse;
import grewmeet.schedulequeryservice.service.QueryScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/schedules")
@RequiredArgsConstructor
@Validated
public class ScheduleQueryController {

    private final QueryScheduleService queryScheduleService;

    @GetMapping("/{scheduleId}")
    public ResponseEntity<?> getOne(
            @RequestHeader("X-Owner-Id") UUID ownerId,
            @PathVariable UUID scheduleId
    ) {
        ScheduleResponse response = queryScheduleService.getById(scheduleId, ownerId);
        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("스케쥴이 없습니다");
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ScheduleResponse>> getByDay(
            @RequestHeader("X-Owner-Id") UUID ownerId,
            ScheduleDayRequest request,
            @PageableDefault(sort = "startAt") Pageable pageable
    ) {
        Page<ScheduleResponse> page = queryScheduleService.getByOwnerOnDay(ownerId, request.day(), pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<ScheduleResponse>> getAll(
            @RequestHeader("X-Owner-Id") UUID ownerId,
            @PageableDefault(sort = "startAt") Pageable pageable
    ) {
        Page<ScheduleResponse> page = queryScheduleService.getAllByOwner(ownerId, pageable);
        return ResponseEntity.ok(page);
    }
}
