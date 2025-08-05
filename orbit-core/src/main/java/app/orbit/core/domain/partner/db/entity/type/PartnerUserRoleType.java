package app.orbit.core.domain.partner.db.entity.type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 파트너 회원 권한 유형 클래스
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum PartnerUserRoleType {

    /**
     * 멤버
     * - 상품 관리 (등록, 수정, 삭제, 조회)
     * - 상품 그룹 관리 (조회)
     */
    MEMBER("MEMBER", "멤버"),

    /**
     * 마스터
     * - 파트너 회원 관리 (초대)
     * - 상품 관리 (등록, 수정, 삭제, 조회)
     * - 상품 그룹 관리 (등록, 수정, 삭제, 조회)
     */
    MASTER("MASTER", "마스터");

    private final String code;
    private final String content;

    public Boolean isMember() {
        return this == MEMBER;
    }

    public Boolean isMaster() {
        return this == MASTER;
    }

    public Boolean is(PartnerUserRoleType type) {
        return this == type;
    }
}