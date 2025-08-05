package app.orbit.core.global.security.login.service.logic;

import app.orbit.core.global.security.SecurityUtils;
import app.orbit.core.global.security.jwt.service.handler.JwtAuthenticationProvider;
import app.orbit.core.global.security.jwt.payload.JwtAuthenticationDto;
import app.orbit.core.global.security.jwt.repository.JwtAuthenticationRepository;
import app.orbit.core.global.security.login.payload.request.UserLoginRequestDto;
import app.orbit.core.global.security.login.payload.response.UserLoginResponseDto;
import app.orbit.core.global.security.login.service.UserLoginDetails;
import app.orbit.core.global.security.login.service.UserLoginService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserLoginServiceLogic implements UserLoginService {
    private final AuthenticationManager authenticationManager;
    private final JwtAuthenticationRepository jwtAuthenticationRepository;
    private final JwtAuthenticationProvider jwtAuthenticationProvider;

    @Override
    @Transactional
    public UserLoginResponseDto loginBy(UserLoginRequestDto userDto) {
        UserLoginDetails userDetails = (UserLoginDetails) this.setUserAuthentication(userDto).getPrincipal();

        // 인증 토큰을 생성한다.
        JwtAuthenticationDto jwtDto = jwtAuthenticationProvider.create(userDetails.id(), SecurityUtils.getUserAuthority(userDetails.getAuthorities()));
        // 액세스 리셋 토큰을 캐싱한다. (화이트 리스트 토큰을 캐싱한다.)
        jwtAuthenticationRepository.setAccessResetToken(userDetails.id(), jwtDto.accessReset().token(), jwtDto.accessReset().tokenExpiry());

        return UserLoginResponseDto.create(jwtDto, true);
    }

    /**
     * 회원 인증 정보를 저장한다.
     */
    private Authentication setUserAuthentication(UserLoginRequestDto userDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.userName(), userDto.userPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return authentication;
    }
}