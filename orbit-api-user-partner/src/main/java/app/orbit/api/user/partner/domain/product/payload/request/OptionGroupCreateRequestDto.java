package app.orbit.api.user.partner.domain.product.payload.request;

import app.orbit.core.domain.product.db.entity.type.OptionGroupType;
import app.orbit.core.domain.product.db.factory.payload.OptionGroupCreateDto;
import app.orbit.core.global.dto.request.ServerRequestPayload;
import java.io.Serializable;

/**
 * 옵션 그룹 생성 요청
 * @param name 옵션 그룹 이름
 * @param note 옵션 그룹 안내
 * @param notice 옵션 그룹 안내 공지
 * @param price 옵션 그룹 가격
 * @param type 옵션 그룹 유형
 */
public record OptionGroupCreateRequestDto(
    String name,
    String note,
    String notice,
    Integer price,
    OptionGroupType type
) implements ServerRequestPayload, Serializable {

    public OptionGroupCreateDto toOptionGroupCreateDto() {
        return new OptionGroupCreateDto(this.name, this.note, this.notice, this.price, this.type);
    }
}