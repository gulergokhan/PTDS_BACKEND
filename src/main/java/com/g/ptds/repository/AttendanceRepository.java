package com.g.ptds.repository;

import com.g.ptds.domain.Attendance;
import com.g.ptds.domain.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    
    List<Attendance> findByDate(LocalDate date);
    List<Attendance> findByStaffId(Long staffId);
    List<Attendance> findByStaffIdOrderByDateDesc(Long staffId);
    boolean existsByStaffIdAndDate(Long staffId, LocalDate date);
    List<Attendance> findByStaffIdAndDateBetween(Long staffId, LocalDate from, LocalDate to);
    List<Attendance> findByDateBetween(LocalDate from, LocalDate to);

    List<Attendance> findByStaffAndDateBetween(Staff s, LocalDate f, LocalDate t);

    List<Attendance> findByStaff(Staff s);
}
