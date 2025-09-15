package com.g.ptds.dto;

public record VisitorDto(
        Long id,
        String name,
        String purpose,
        Long hostStaffId,
        String company,
        String date,
        String checkIn,
        String checkOut
) {}