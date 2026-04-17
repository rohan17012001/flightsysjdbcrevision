package com.example.solo.repo;

import org.springframework.jdbc.core.JdbcTemplate;

import com.example.solo.dto.PassangerInfo;

public class FlightRepo {
    private final JdbcTemplate jdbcTemplate;

    public FlightRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertflight(PassangerInfo passangerInfo) {
        String sql = "insert into flight(id, airline, plane, origin, destination, board, depart, arrive) values (?, ?, ?, ?, ?, ?, ?, ?)";
        // return jdbcTemplate.update(sql, passangerInfo.getId(), passangerInfo.getAirline(), passangerInfo.getPlane(), passangerInfo.getOrigin(), passangerInfo.getDestination(), passangerInfo.getBoard(), passangerInfo.getDepart(), passangerInfo.getArrive());
        return 1;
    }
}
