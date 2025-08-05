package app.orbit.core.global.infrastructure.aws.s3.payload;

import app.orbit.core.global.dto.ServerPayload;
import java.io.Serializable;

public record FileUploadDto(
    String key,
    String presignedUrl
) implements ServerPayload, Serializable {
    // ...
}