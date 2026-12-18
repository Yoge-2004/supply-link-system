package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Insurance;
import com.edutech.progressive.service.InsuranceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/insurance")
public class InsuranceController {

    private final InsuranceService insuranceService;

    public InsuranceController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping
    public ResponseEntity<List<Insurance>> getAllInsurances() {
        return ResponseEntity.ok(insuranceService.getAllInsurances());
    }

    @GetMapping("/{insuranceId}")
    public ResponseEntity<Insurance> getInsuranceById(@PathVariable int insuranceId) {
        Insurance insurance = insuranceService.getInsuranceById(insuranceId);
        return insurance == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(insurance);
    }

    @PostMapping
    public ResponseEntity<Integer> createInsurance(@RequestBody Insurance insurance) {
        return ResponseEntity.status(HttpStatus.CREATED).body(insuranceService.addInsurance(insurance));
    }

    @PutMapping("/{insuranceId}")
    public ResponseEntity<Void> updateInsurance(
            @PathVariable int insuranceId, @RequestBody Insurance insurance) {
        if (insuranceService.getInsuranceById(insuranceId) == null) {
            return ResponseEntity.notFound().build();
        }
        insurance.setInsuranceId(insuranceId);
        insuranceService.updateInsurance(insurance);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{insuranceId}")
    public ResponseEntity<Void> deleteInsurance(@PathVariable int insuranceId) {
        insuranceService.deleteInsurance(insuranceId);
        return ResponseEntity.noContent().build();
    }
}
