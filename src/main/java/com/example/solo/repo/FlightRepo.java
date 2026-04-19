package com.example.solo.repo;

import org.springframework.jdbc.core.JdbcTemplate;
// import org.springframework.jdbc.support.GeneratedKeyHolder;
// import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.solo.dto.FlightInfo;
// import com.example.solo.dto.PassangerInfo;

@Repository
public class FlightRepo {
    private final JdbcTemplate jdbcTemplate;

    public FlightRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertflight(FlightInfo flightInfo) {
        // return jdbcTemplate.update(sql, passangerInfo.getId(),
        // passangerInfo.getAirline(), passangerInfo.getPlane(),
        // passangerInfo.getOrigin(), passangerInfo.getDestination(),
        // passangerInfo.getBoard(), passangerInfo.getDepart(),
        // passangerInfo.getArrive());
        try {
            // KeyHolder keyHolder = new GeneratedKeyHolder();
            String sql = "insert into flight(id, airline, plane, origin, destination, board, depart, arrive) values (?, ?, ?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql, flightInfo.getFlightNumber(), flightInfo.getAirline(), flightInfo.getPlaneModel(),
                    flightInfo.getOrigin(), flightInfo.getDestination(), flightInfo.getBoardingTime(),
                    flightInfo.getArrivalTime(), flightInfo.getDepartureTime());
            return 1;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
