package com.github.hienlamdev.recruitpro.Controller;

import com.github.hienlamdev.recruitpro.Model.DTO.CandidateCreateDTO;
import com.github.hienlamdev.recruitpro.Model.DTO.CandidateUpdateDTO;
import com.github.hienlamdev.recruitpro.Model.Entity.Candidate;
import com.github.hienlamdev.recruitpro.Response.ApiResponse;
import com.github.hienlamdev.recruitpro.Service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {
    private final CandidateService candidateService;
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> addCandidate(@Valid @RequestBody CandidateCreateDTO request) {
        return ResponseEntity.ok(ApiResponse.success(candidateService.CreateNewCandidate(request),"Tạo ứng viên thành công"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Candidate>> updateCandidate(@PathVariable Long id,@Valid @RequestBody CandidateUpdateDTO request) {
        return ResponseEntity.ok(ApiResponse.success(candidateService.UpdateCandidate(id,request),"Cập nhật ứng viên thành công"));
    }
}
