package com.interview.bsq.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReqAccessDto {
    @NotBlank(message = "Grant Type mustn't blank!")
    private String grantType;
}
