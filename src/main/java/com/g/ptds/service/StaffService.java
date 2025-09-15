package com.g.ptds.service;
import com.g.ptds.domain.Staff;
import com.g.ptds.repository.StaffRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {
    private final StaffRepository repo;
    public StaffService(StaffRepository repo){ this.repo = repo; }

    public List<Staff> findAll(){ return repo.findAll(); }
    public Staff find(Long id){ return repo.findById(id).orElseThrow(); }
    public Staff create(Staff s){ return repo.save(s); }
    public Staff patch(Long id, Staff in){
        Staff s = find(id);
        if(in.getFirstName()!=null) s.setFirstName(in.getFirstName());
        if(in.getLastName()!=null)  s.setLastName(in.getLastName());
        if(in.getEmail()!=null)     s.setEmail(in.getEmail());
        if(in.getPhoneNumber()!=null) s.setPhoneNumber(in.getPhoneNumber());
        if(in.getDepartment()!=null) s.setDepartment(in.getDepartment());
        if(in.getTitle()!=null)     s.setTitle(in.getTitle());
        if(in.getTcKn()!=null)      s.setTcKn(in.getTcKn());
        if(in.getRole()!=null)      s.setRole(in.getRole());
        if(in.getHireDate()!=null)  s.setHireDate(in.getHireDate());
        return repo.save(s);
    }
}
