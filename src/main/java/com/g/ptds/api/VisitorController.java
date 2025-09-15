package com.g.ptds.api;

import com.g.ptds.domain.Staff;
import com.g.ptds.domain.Visitor;
import com.g.ptds.repository.StaffRepository;
import com.g.ptds.repository.VisitorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
public class VisitorController {

    private final VisitorRepository repo;
    private final StaffRepository staffRepo;

    public VisitorController(VisitorRepository repo, StaffRepository staffRepo) {
        this.repo = repo;
        this.staffRepo = staffRepo;
    }

    @GetMapping
    public List<Visitor> all() {
        return repo.findAll();
    }

    @PostMapping
    public Visitor create(@RequestBody Visitor body) {
        if (body.getHostStaffId() != null) {
            Staff host = staffRepo.findById(body.getHostStaffId()).orElse(null);
            body.setHostStaff(host);
        }
        return repo.save(body);
    }
}
