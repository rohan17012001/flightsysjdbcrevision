package com.example.solo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.solo.dto.PassangerInfo;
import com.example.solo.dto.PassangerResponse;
import com.example.solo.service.PassangerService;

@RestController
@RequestMapping("/passanger")
public class PassangerController {
    private final PassangerService passangerService;

    public PassangerController(PassangerService passangerService) {
        this.passangerService = passangerService;
    }

    @PostMapping(value = "/insert", produces = "application/json")
    public ResponseEntity<PassangerResponse> insertPassanger(PassangerInfo passangerInfo) {
        PassangerResponse response = passangerService.insertPassanger(passangerInfo);
        return ResponseEntity.status(HttpStatus.valueOf(response.getStatus())).body(response);
    }

    @PostMapping(value = "/checkin", produces = "application/json")
    public ResponseEntity<PassangerResponse> checkinPassanger(PassangerInfo passangerInfo) {
        PassangerResponse response = passangerService.checkIn(passangerInfo.getPnr());
        return ResponseEntity.status(HttpStatus.valueOf(response.getStatus())).body(response);
    }
}
