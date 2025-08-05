package app.orbit.core.global.dto.page;

import app.orbit.core.global.dto.ServerPayload;
import org.springframework.data.domain.Page;
import java.io.Serializable;
import java.util.List;

/**
 * @param page 페이지
 * @param pageSize 페이지 크기
 * @param totalSize 총 크기
 * @param totalPageSize 총 페이지 크기
 * @param hasNext 다음 페이지 여부
 * @param data 페이지 데이터
 */
public record PageResult<T>(
   int page,
   int pageSize,
   int totalSize,
   int totalPageSize,
   boolean hasNext,
   List<T> data
) implements ServerPayload, Serializable {

    public static <T> PageResult<T> create(Page<T> page) {
        return new PageResult<>(
                page.getNumber(),
                page.getNumberOfElements(),
                (int) page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext(),
                page.getContent()
        );
    }
}