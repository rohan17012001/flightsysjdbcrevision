package com.example.solo.repo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.solo.dto.PassangerInfo;

// import tools.jackson.databind.ObjectMapper;

@Repository
public class PassangerRepo {
    // private final ObjectMapper objectMapper;
    private final JdbcTemplate jdbcTemplate;

    public PassangerRepo(JdbcTemplate jdbcTemplate) {
        // this.objectMapper = objectMapper;
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertPassanger(PassangerInfo passangerInfo){
        try{
            String sql = "insert into passanger(pnr, firstname, lastname, flightnumber, seatnumber, meal, checkedin) values(?,?,?,?,?,?,?)";
            jdbcTemplate.update(sql, passangerInfo.getPnr(), passangerInfo.getFirstName(), passangerInfo.getLastName(), passangerInfo.getFlightNumber(), passangerInfo.getSeatNumber(), passangerInfo.getMeal(), passangerInfo.getCheckedIn());
            return 1;
        }
        catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
        // return 1;
    }

    public int checkIn(String pnr) {
        try {
            String sql = "update passanger set checkedin = true where pnr = ?";
            jdbcTemplate.update(sql, pnr);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean findPassangerByPnr(String pnr) {
        try {
            String sql = "select exists(select 1 from passanger where pnr = ?)";
            return jdbcTemplate.queryForObject(sql, Boolean.class, pnr);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
