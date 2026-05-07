package com.interview.bsq.service;

import com.interview.bsq.Helper.JwtHelper;
import com.interview.bsq.domain.constant.ConstantVariable;
import com.interview.bsq.domain.dto.request.ReqAccessDto;
import com.interview.bsq.domain.dto.response.ResAccessDto;
import com.interview.bsq.domain.model.JwtGenerateModel;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtHelper jwtHelper;
    private final HttpServletRequest request;

    public ResAccessDto accessToken(ReqAccessDto request){
        JwtGenerateModel jwtModel = jwtHelper.generateToken(request.getGrantType(), this.request.getHeader(ConstantVariable.HEADER_CLIENT_KEY));

        return new ResAccessDto(
                ConstantVariable.SUCCESS_RESPONSE_CODE,
                ConstantVariable.SUCCESS_RESPONSE_CODE,
                jwtModel.getAccessToken(),
                jwtModel.getTokenType(),
                jwtModel.getExpiresIn()
        );
    }
}
