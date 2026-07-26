package com.github.hienlamdev.recruitpro.Model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateUpdateDTO {
    @NotBlank(message = "Địa chỉ không được rỗng")
    private String address;
    @Size(max = 200, message = "Bio tối đa 200 kí tự")
    private String bio;
}
