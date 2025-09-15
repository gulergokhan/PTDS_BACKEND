package com.g.ptds.dto;

public record AttendanceDto(
        Long id,
        Long staffId,
        String date,
        String checkIn,
        String checkOut,
        String entryType,
        String lunchOut,
        String lunchIn,
        String inBuilding,
        Integer inFloor,
        Integer inDoor,
        String outBuilding,
        Integer outFloor,
        Integer outDoor
) {}
