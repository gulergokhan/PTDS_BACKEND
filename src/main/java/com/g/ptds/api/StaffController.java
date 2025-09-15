package com.g.ptds.api;

import com.g.ptds.domain.Staff;
import com.g.ptds.repository.StaffRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffRepository repo;

    public StaffController(StaffRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Staff> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Staff one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public Staff create(@RequestBody Staff body) {
        return repo.save(body);
    }

    @PatchMapping("/{id}")
    public Staff update(@PathVariable Long id, @RequestBody Staff body) {
        Staff s = repo.findById(id).orElseThrow();

        if (body.getFirstName()!=null) s.setFirstName(body.getFirstName());
        if (body.getLastName()!=null)  s.setLastName(body.getLastName());
        if (body.getEmail()!=null)     s.setEmail(body.getEmail());
        if (body.getPhoneNumber()!=null) s.setPhoneNumber(body.getPhoneNumber());
        if (body.getDepartment()!=null)  s.setDepartment(body.getDepartment());
        if (body.getTitle()!=null)       s.setTitle(body.getTitle());
        if (body.getTcKn()!=null)        s.setTcKn(body.getTcKn());
        if (body.getRole()!=null)        s.setRole(body.getRole());
        if (body.getHireDate()!=null)    s.setHireDate(body.getHireDate());
        return repo.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
