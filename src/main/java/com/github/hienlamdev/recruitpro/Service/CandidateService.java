package com.github.hienlamdev.recruitpro.Service;

import com.github.hienlamdev.recruitpro.Model.DTO.CandidateCreateDTO;
import com.github.hienlamdev.recruitpro.Model.DTO.CandidateUpdateDTO;
import com.github.hienlamdev.recruitpro.Model.Entity.Candidate;
import com.github.hienlamdev.recruitpro.Repository.CandidateRepository;
import org.springframework.stereotype.Service;

@Service
public class CandidateService {
    private final CandidateRepository candidateRepository;
    public CandidateService(CandidateRepository candidateRepository){
        this.candidateRepository = candidateRepository;
    }
    public Candidate CreateNewCandidate(CandidateCreateDTO request) {
        Candidate candidate = Candidate.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .age(request.getAge())
                .yearOfExperience(request.getYearOfExperience())
                .build();
        return candidateRepository.save(candidate);
    }
    public Candidate UpdateCandidate(Long id,CandidateUpdateDTO request) {
        Candidate candidate = candidateRepository.findById(id).get();
        candidate.setAddress(request.getAddress());
        candidate.setBio(request.getBio());
        return candidateRepository.save(candidate);
    }
}
