package com.g.ptds.api;

import com.g.ptds.dto.AttendanceDto;
import com.g.ptds.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    private final AttendanceService service;
    public AttendanceController(AttendanceService service){ this.service = service; }

    @GetMapping
    public List<AttendanceDto> query(
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) Long staffId
    ){
        return service.search(from, to, staffId);
    }
}
