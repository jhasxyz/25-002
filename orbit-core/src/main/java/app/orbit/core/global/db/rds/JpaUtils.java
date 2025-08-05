package app.orbit.core.global.db.rds;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.*;
import java.util.List;
import java.util.function.LongSupplier;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings(value = {"rawtypes", "unchecked"})
public class JpaUtils {

    /**
     * Page 객체를 생성한다.
     */
    public static <T> Page<T> toPage(final List<T> contents, final Pageable pageable, final LongSupplier totalSupplier) {
        if (!pageable.isUnpaged() && pageable.getOffset() != 0L) {
            return contents.isEmpty() && pageable.getPageSize() > contents.size()
                    ? new PageImpl(contents, pageable, pageable.getOffset() + (long) contents.size())
                    : new PageImpl(contents, pageable, totalSupplier.getAsLong());
        } else {
            return !pageable.isUnpaged() && pageable.getPageSize() <= contents.size()
                    ? new PageImpl(contents, pageable, totalSupplier.getAsLong())
                    : new PageImpl(contents, pageable, (long) contents.size());
        }
    }

    /**
     * Slice 객체를 생성한다.
     */
    public static <T> Slice<T> toSlice(final List<T> contents, final Pageable pageable) {
        Boolean hasNext = hasNext(contents, pageable);

        return new SliceImpl<>(hasNext ? getContents(contents, pageable) : contents, pageable, hasNext);
    }

    /**
     * 다음 페이지 있는지 확인
     */
    private static <T> Boolean hasNext(final List<T> content, final Pageable pageable) {
        return pageable.isPaged() && content.size() > pageable.getPageSize();
    }

    /**
     * 데이터 1개 빼고 반환
     */
    private static <T> List<T> getContents(final List<T> contents, final Pageable pageable) {
        return contents.subList(0, pageable.getPageSize());
    }
}