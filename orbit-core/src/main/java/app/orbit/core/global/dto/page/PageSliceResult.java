package app.orbit.core.global.dto.page;

import app.orbit.core.global.dto.ServerPayload;
import org.springframework.data.domain.Slice;
import java.io.Serializable;
import java.util.List;

/**
 * @param page 페이지
 * @param pageSize 페이지 크기
 * @param hasNext 다음 페이지 여부
 * @param data 페이지 데이터
 */
public record PageSliceResult<T>(
    int page,
    int pageSize,
    boolean hasNext,
    List<T> data
) implements ServerPayload, Serializable {

    public static <T> PageSliceResult<T> create(Slice<T> slice) {
        return new PageSliceResult<>(
                slice.getNumber(),
                slice.getNumberOfElements(),
                slice.hasNext(),
                slice.getContent()
        );
    }
}