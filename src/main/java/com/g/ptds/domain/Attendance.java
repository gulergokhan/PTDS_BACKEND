package com.g.ptds.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
        name = "attendance",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_staff_date",
                columnNames = {"staff_id", "attendance_date"}
        )
)
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staff_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_attendance_staff"))
    private Staff staff;

    @Column(name = "attendance_date", nullable = false)
    private LocalDate date;

    @Column(name = "check_in")
    private LocalTime checkIn;

    @Column(name = "check_out")
    private LocalTime checkOut;

    public enum Status   { PRESENT, ABSENT, LATE, LEAVE, HOLIDAY }
    public enum EntryType{ OWN_CARD, TEMP_CARD, VISITOR }
    public enum Block    { A1, A2 }

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status = Status.PRESENT;

    @Enumerated(EnumType.STRING)
    @Column(name = "entry_type", nullable = false)
    private EntryType entryType = EntryType.OWN_CARD;

    @Enumerated(EnumType.STRING)
    @Column(name = "block", nullable = false)
    private Block block = Block.A1;


    @Size(max = 255)
    @Column(name = "note")
    private String note;


    @Column(name = "in_floor")
    private Integer inFloor;

    @Column(name = "in_door")
    private Integer inDoor;

    @Column(name = "out_floor")
    private Integer outFloor;

    @Column(name = "out_door")
    private Integer outDoor;

    @Column(name = "lunch_out")
    private LocalTime lunchOut;

    @Column(name = "lunch_in")
    private LocalTime lunchIn;

    @Column(name = "in_building")
    private String inBuilding;

    @Column(name = "out_building")
    private String outBuilding;



    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Staff getStaff() { return staff; }
    public void setStaff(Staff staff) { this.staff = staff; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalTime checkIn) { this.checkIn = checkIn; }

    public LocalTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalTime checkOut) { this.checkOut = checkOut; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public EntryType getEntryType() { return entryType; }
    public void setEntryType(EntryType entryType) { this.entryType = entryType; }

    public Block getBlock() { return block; }
    public void setBlock(Block block) { this.block = block; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public Integer getInFloor() { return inFloor; }
    public void setInFloor(Integer inFloor) { this.inFloor = inFloor; }

    public Integer getInDoor() { return inDoor; }
    public void setInDoor(Integer inDoor) { this.inDoor = inDoor; }

    public Integer getOutFloor() { return outFloor; }
    public void setOutFloor(Integer outFloor) { this.outFloor = outFloor; }

    public Integer getOutDoor() { return outDoor; }
    public void setOutDoor(Integer outDoor) { this.outDoor = outDoor; }

    public LocalTime getLunchOut() { return lunchOut; }
    public void setLunchOut(LocalTime lunchOut) { this.lunchOut = lunchOut; }

    public LocalTime getLunchIn() { return lunchIn; }
    public void setLunchIn(LocalTime lunchIn) { this.lunchIn = lunchIn; }

    public String getInBuilding() {return inBuilding; }
    public void setInBuilding(String inBuilding) { this.inBuilding = inBuilding; }

    public String getOutBuilding() {return outBuilding; }
    public void setOutBuilding(String outBuilding) { this.outBuilding = outBuilding; }
}
