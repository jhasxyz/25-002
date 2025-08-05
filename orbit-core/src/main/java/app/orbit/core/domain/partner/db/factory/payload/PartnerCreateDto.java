package app.orbit.core.domain.partner.db.factory.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

/**
 * 파트너 생성 클래스
 * @param profileName 파트너 프로필 이름
 * @param profileEmail 파트너 프로필 이메일
 * @param profilePhoneNumber 파트너 프로필 전화 번호
 */
public record PartnerCreateDto(
    String profileName,
    String profileEmail,
    String profilePhoneNumber
) implements ServerPayload, Serializable {
    // ...
}