package app.orbit.core.global.db.rds.model;

import app.orbit.core.AppStatic;
import app.orbit.core.global.db.rds.converter.BigDecimalConverter;
import app.orbit.core.global.db.rds.meta.DomainEntityValue;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Function;

/**
 * 돈
 */
@Getter
@Embeddable
@RequiredArgsConstructor
public class Money implements DomainEntityValue {

    /**
     * 0원
     */
    public static final Money ZERO = Money.create(0);

    /**
     * 돈 금액
     */
    @Column(precision = 21, scale = 6)
    @Convert(converter = BigDecimalConverter.class)
    private final BigDecimal amount;

    public Money() {
        this.amount = new BigDecimal(0);
    }

    public static Money create(int amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    public static Money create(long amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    public static Money create(double amount) {
        // double 타입은 근사값을 가지므로 new BigDecimal(amount)를 사용하지 않는다.
        return new Money(BigDecimal.valueOf(amount));
    }

    /**
     * 덧셈 연산
     */
    public Money plus(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    /**
     * 뺄셈 연산
     */
    public Money minus(Money other) {
        return new Money(this.amount.subtract(other.amount));
    }

    /**
     * 곱셈 연산
     */
    public Money multiply(double value) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(value)));
    }

    /**
     * 곱셈 연산
     */
    public Money multiply(Money other) {
        return new Money(this.amount.multiply(other.amount));
    }

    /**
     * 나눗셈 연산
     */
    public Money divide(double value, RoundingMode roundingMode) {
        return new Money(this.amount.divide(BigDecimal.valueOf(value), roundingMode));
    }

    /**
     * 나눗셈 연산
     */
    public Money divide(Money other, RoundingMode roundingMode) {
        return new Money(this.amount.divide(other.amount, roundingMode));
    }

    /**
     * 반올림 연산
     */
    public Money round() {
        return new Money(this.amount.setScale(0, RoundingMode.HALF_UP));
    }

    /**
     * 합계 연산
     */
    public static <T> Money sum(Collection<T> bags, Function<T, Money> monetary) {
        return bags.stream().map(monetary).reduce(Money.ZERO, Money::plus);
    }

    /**
     * 대소 비교
     */
    public boolean isLessThan(Money other) {
        return this.amount.compareTo(other.amount) < 0;
    }

    /**
     * 대소 비교
     */
    public boolean isLessThanOrEqual(Money other) {
        return this.amount.compareTo(other.amount) <= 0;
    }

    /**
     * 대소 비교
     */
    public boolean isGreaterThan(Money other) {
        return this.amount.compareTo(other.amount) > 0;
    }

    /**
     * 대소 비교
     */
    public boolean isGreaterThanOrEqual(Money other) {
        return this.amount.compareTo(other.amount) >= 0;
    }

    /**
     * int 타입 변환
     */
    public int intValue() {
        return this.amount.intValue();
    }

    /**
     * long 타입 변환
     */
    public long longValue() {
        return this.amount.longValue();
    }

    /**
     * double 타입 변환
     */
    public double doubleValue() {
        return this.amount.doubleValue();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Money other)) {
            return false;
        }

        return Objects.equals(this.amount.doubleValue(), other.amount.doubleValue());
    }

    public int hashCode() {
        return Objects.hashCode(this.amount);
    }

    public String toString() {
        return this.amount.longValue() + AppStatic.MONEY_CURRENCY_UNIT;
    }
}