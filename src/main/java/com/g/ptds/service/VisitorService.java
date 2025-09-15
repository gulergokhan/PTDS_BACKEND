package com.g.ptds.service;

import com.g.ptds.dto.VisitorDto;
import com.g.ptds.domain.Staff;
import com.g.ptds.domain.Visitor;
import com.g.ptds.repository.StaffRepository;
import com.g.ptds.repository.VisitorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class VisitorService {
    private final VisitorRepository repo;
    private final StaffRepository staffRepo;
    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_DATE;
    private static final DateTimeFormatter TF = DateTimeFormatter.ofPattern("HH:mm");

    public VisitorService(VisitorRepository repo, StaffRepository staffRepo){
        this.repo = repo; this.staffRepo = staffRepo;
    }

    public List<VisitorDto> all(){
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public VisitorDto create(VisitorDto in){
        Visitor v = new Visitor();
        v.setName(in.name());
        v.setPurpose(in.purpose());
        v.setCompany(in.company());
        if(in.hostStaffId()!=null){
            Staff host = staffRepo.findById(in.hostStaffId()).orElseThrow();
            v.setHostStaff(host);
        }
        v.setDate(in.date()!=null ? LocalDate.parse(in.date(), DF) : LocalDate.now());
        v.setCheckIn(in.checkIn()!=null ? LocalTime.parse(in.checkIn(), TF) : null);
        v.setCheckOut(in.checkOut()!=null ? LocalTime.parse(in.checkOut(), TF) : null);
        return toDto(repo.save(v));
    }

    private VisitorDto toDto(Visitor v){
        return new VisitorDto(
                v.getId(),
                v.getName(),
                v.getPurpose(),
                v.getHostStaff()!=null? v.getHostStaff().getId() : null,
                v.getCompany(),
                v.getDate()!=null? DF.format(v.getDate()) : null,
                v.getCheckIn()!=null? TF.format(v.getCheckIn()) : null,
                v.getCheckOut()!=null? TF.format(v.getCheckOut()) : null
        );
    }
}
