package com.interview.bsq.domain.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResAccessDto {
    private String responseCode;
    private String responseMessage;
    private String accessToken;
    private String tokenType;
    private String expiresIn;
}
