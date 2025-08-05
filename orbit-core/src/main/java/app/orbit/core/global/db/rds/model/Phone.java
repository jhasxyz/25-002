package app.orbit.core.global.db.rds.model;

import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import app.orbit.core.global.exception.ServerException;
import app.orbit.core.global.exception.type.GlobalServerExceptionResultType;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.PhoneNumberUtil.PhoneNumberFormat;
import com.google.i18n.phonenumbers.Phonenumber;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 연락처
 */
@Getter
@Embeddable
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Phone implements DomainEntityValue {

    /**
     * 전화번호 [+82 10-xxxx-xxxx]
     */
    private String number;

    /**
     * 전화번호를 생성한다.
     */
    @Builder(access = AccessLevel.PUBLIC)
    public Phone(String number) {
        this.number = number;
    }

    /**
     * 전화번호를 생성한다.
     */
    public static Phone create(String number) {
        return new Phone(number);
    }

    /**
     * 전화번호 생성 여부를 확인한다.
     */
    public Boolean isCreated() {
        return this.number != null;
    }

    /**
     * 전화번호를 기본 포맷으로 변환한다. [01000000000]
     */
    public String getFormat() {
        String nationalFormat = this.getNationalFormat();

        return nationalFormat.replaceAll("-", "");
    }

    /**
     * 전화번호를 국내 포맷으로 변환한다. [010-xxxx-xxxx]
     */
    public String getNationalFormat() {
        PhoneNumberUtil instance = PhoneNumberUtil.getInstance();
        Phonenumber.PhoneNumber phoneNumber = toPhoneNumber(this.number);

        return instance.format(phoneNumber, PhoneNumberFormat.NATIONAL);
    }

    /**
     * 전화번호를 국제 포맷으로 변환한다. [+82 10-xxxx-xxxx]
     */
    public String getInternationalFormat() {
        PhoneNumberUtil instance = PhoneNumberUtil.getInstance();
        Phonenumber.PhoneNumber phoneNumber = toPhoneNumber(this.number);

        return instance.format(phoneNumber, PhoneNumberFormat.INTERNATIONAL);
    }

    /**
     * 전화번호를 포맷 변환할 수 있는 객체로 변환한다.
     */
    private static Phonenumber.PhoneNumber toPhoneNumber(String number) {
        PhoneNumberUtil instance = PhoneNumberUtil.getInstance();

        try {
            return instance.parse(number, "KR");
        } catch (NumberParseException e) {
            throw new ServerException(GlobalServerExceptionResultType.PHONE_NUMBER_FORMAT_NOT_VALID);
        }
    }
}