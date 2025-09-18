package com.qsp.Smart_Bus_Pass.services;

import org.springframework.stereotype.Service;

import com.qsp.Smart_Bus_Pass.Repository.BusPassRepository;
import com.qsp.Smart_Bus_Pass.entity.BusPass;

import java.time.LocalDate;

@Service
public class BusPassServices {
    private final BusPassRepository repo;

    public BusPassServices(BusPassRepository repo) {
        this.repo = repo;
    }

    public BusPass applyPass(String userName) {
        BusPass pass = new BusPass();
        pass.setUserName(userName);
        pass.setIssueDate(LocalDate.now());
        pass.setExpiryDate(LocalDate.now().plusMonths(1));
        pass.setQrCodePath("QR-" + userName + ".png");

        return repo.save(pass);
    }

    public String validatePass(Long id) {
        return repo.findById(id)
                .map(pass -> {
                    if (pass.getExpiryDate().isAfter(LocalDate.now())) {
                        return "Valid Pass ✅";
                    } else {
                        return "Expired ❌";
                    }
                })
                .orElse("Pass not found ❌");
    }
}



