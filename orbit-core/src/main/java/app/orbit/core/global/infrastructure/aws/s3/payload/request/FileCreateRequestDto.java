package app.orbit.core.global.infrastructure.aws.s3.payload.request;

import app.orbit.core.global.dto.request.ServerRequestPayload;
import app.orbit.core.global.infrastructure.aws.s3.payload.FileType;
import java.io.Serializable;

public record FileCreateRequestDto(
    FileType type
) implements ServerRequestPayload, Serializable {
    // ...
}