package com.interview.bsq.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtGenerateModel {
    private String accessToken;
    private String tokenType;
    private String expiresIn;
}
