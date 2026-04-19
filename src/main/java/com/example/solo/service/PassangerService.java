package com.example.solo.service;

import org.springframework.stereotype.Service;

import com.example.solo.dto.PassangerInfo;
import com.example.solo.dto.PassangerResponse;
import com.example.solo.repo.PassangerRepo;

@Service
public class PassangerService {
    public final PassangerRepo passangerRepo;

    public PassangerService(PassangerRepo passangerRepo) {
        this.passangerRepo = passangerRepo;
    }

    public PassangerResponse insertPassanger(PassangerInfo passangerInfo) {
        try {
            int result = passangerRepo.insertPassanger(passangerInfo);
            if (result == 1) {
                return new PassangerResponse(200, "Passanger inserted successfully", passangerInfo.getPnr(),
                        passangerInfo.getFirstName(), passangerInfo.getLastName());
            } else {
                return new PassangerResponse(400, "Failed to insert passanger", passangerInfo.getPnr());
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new PassangerResponse(500, e.getLocalizedMessage(), passangerInfo.getPnr());
        }
    }

    public PassangerResponse checkIn(String pnr) {
        try {
            if (!passangerRepo.findPassangerByPnr(pnr)) {
                return new PassangerResponse(404, "Passanger not found", pnr);
            }
            int result = passangerRepo.checkIn(pnr);
            if (result == 1) {
                return new PassangerResponse(200, "Check-in successful", pnr);
            } else {
                return new PassangerResponse(400, "Failed to check-in", pnr);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new PassangerResponse(500, e.getLocalizedMessage(), pnr);
        }
    }
}
