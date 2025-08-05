package app.orbit.api.user.partner.domain.product.payload.response;

import app.orbit.core.domain.product.db.entity.Option;
import app.orbit.core.domain.product.db.entity.OptionGroup;
import app.orbit.core.domain.product.db.entity.type.OptionGroupType;
import app.orbit.core.global.dto.response.ServerResponsePayload;
import java.io.Serializable;
import java.util.List;

/**
 * 상품 옵션 그룹 조회 응답
 * @param id 옵션 그룹 ID
 * @param name 옵션 그룹 이름
 * @param note 옵션 그룹 안내
 * @param notice 옵션 그룹 안내 공지
 * @param type 옵션 그룹 유형
 * @param options 옵션 목록
 */
public record ProductOptionGroupListGetResponseDto(
    Long id,
    String name,
    String note,
    String notice,
    OptionGroupType type,
    List<OptionDto> options
) implements ServerResponsePayload, Serializable {

    /**
     * 상품 옵션 그룹 조회 응답을 생성한다.
     */
    public static ProductOptionGroupListGetResponseDto create(OptionGroup optionGroup) {
        List<OptionDto> optionDtos = optionGroup.getOptions().stream().map(OptionDto::create).toList();

        return new ProductOptionGroupListGetResponseDto(
                optionGroup.getId(),
                optionGroup.getName(),
                optionGroup.getNote(),
                optionGroup.getNotice(),
                optionGroup.getType(),
                optionDtos
        );
    }

    /**
     * 상품 옵션 그룹 조회 응답 목록을 생성한다.
     */
    public static List<ProductOptionGroupListGetResponseDto> createAll(List<OptionGroup> optionGroups) {
        return optionGroups.stream().map(ProductOptionGroupListGetResponseDto::create).toList();
    }

    /**
     * 옵션
     * @param id 옵션 ID
     * @param name 옵션 이름
     * @param price 옵션 가격
     */
    public record OptionDto(
        Long id,
        String name,
        Integer price
    ) implements ServerResponsePayload, Serializable {

        /**
         * 옵션을 생성한다.
         */
        public static OptionDto create(Option option) {
            return new OptionDto(
                    option.getId(),
                    option.getName(),
                    option.getPrice().intValue()
            );
        }

        /**
         * 옵션 목록을 생성한다.
         */
        public static List<OptionDto> createAll(List<Option> options) {
            return options.stream().map(OptionDto::create).toList();
        }
    }
}