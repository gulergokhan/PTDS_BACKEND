package com.g.ptds.service;

import com.g.ptds.dto.AttendanceDto;
import com.g.ptds.domain.Attendance;
import com.g.ptds.domain.Staff;
import com.g.ptds.repository.AttendanceRepository;
import com.g.ptds.repository.StaffRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;
    private final StaffRepository staffRepo;
    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_DATE;
    private static final DateTimeFormatter TF = DateTimeFormatter.ofPattern("HH:mm");

    public AttendanceService(AttendanceRepository repo, StaffRepository staffRepo){
        this.repo = repo; this.staffRepo = staffRepo;
    }

    public List<AttendanceDto> search(String from, String to, Long staffId){
        LocalDate f = from!=null ? LocalDate.parse(from, DF) : LocalDate.MIN;
        LocalDate t = to!=null ? LocalDate.parse(to, DF)   : LocalDate.MAX;

        List<Attendance> list;
        if(staffId!=null){
            Staff s = staffRepo.findById(staffId).orElseThrow();
            list = (from!=null || to!=null) ? repo.findByStaffAndDateBetween(s, f, t) : repo.findByStaff(s);
        }else{
            list = (from!=null || to!=null) ? repo.findByDateBetween(f, t) : repo.findAll();
        }
        return list.stream().map(this::toDto).toList();
    }

    private AttendanceDto toDto(Attendance a){
        return new AttendanceDto(
                a.getId(),
                a.getStaff()!=null? a.getStaff().getId() : null,
                a.getDate()!=null? DF.format(a.getDate()) : null,
                a.getCheckIn()!=null? TF.format(a.getCheckIn()) : null,
                a.getCheckOut()!=null? TF.format(a.getCheckOut()) : null,
                a.getEntryType()!=null? a.getEntryType().name() : null,
                a.getLunchOut()!=null? TF.format(a.getLunchOut()) : null,
                a.getLunchIn()!=null? TF.format(a.getLunchIn()) : null,
                a.getInBuilding(), a.getInFloor(), a.getInDoor(),
                a.getOutBuilding(), a.getOutFloor(), a.getOutDoor()
        );
    }
}
