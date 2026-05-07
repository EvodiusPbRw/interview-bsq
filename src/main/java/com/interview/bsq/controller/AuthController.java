package com.interview.bsq.controller;


import com.interview.bsq.domain.dto.request.ReqAccessDto;
import com.interview.bsq.domain.dto.response.ResAccessDto;
import com.interview.bsq.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/access-token")
    public ResponseEntity<ResAccessDto> accessToken(
        @Valid @RequestBody ReqAccessDto reqAccessDto
    ){
        return ResponseEntity.ok(authService.accessToken(reqAccessDto));
    }
}
