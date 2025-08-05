package app.orbit.api.domain.partner.api.logic;

import app.orbit.api.domain.partner.api.PartnerApi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = {"/api"})
public class PartnerApiLogic implements PartnerApi {
    // ...
}