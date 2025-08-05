package app.orbit.core.global.db.rds.model;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

/**
 * 계좌
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account implements DomainEntityValue {

    /**
     * 계좌 이름
     */
    private String name;

    /**
     * 계좌 번호
     */
    private String number;

    /**
     * 계좌 제공자
     */
    private String provider;

    /**
     * 계좌를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Account(String name, String number, String provider) {
        this.name = name;
        this.number = number;
        this.provider = provider;
    }

    /**
     * 계좌를 생성한다.
     */
    public static Account create(String name, String number, String provider) {
        return new Account(name, number, provider);
    }

    /**
     * 계좌 생성 여부를 확인한다.
     */
    public Boolean isEntityCreated() {
        return this.name != null && this.number != null && this.provider != null;
    }

    /**
     * 계좌 생성 여부를 확인한다.
     */
    public Boolean isEntityCompleted() {
        return StringUtils.hasText(this.name) && StringUtils.hasText(this.number) && StringUtils.hasText(this.provider);
    }
}