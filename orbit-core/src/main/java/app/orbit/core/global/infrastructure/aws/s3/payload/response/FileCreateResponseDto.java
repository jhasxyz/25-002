package app.orbit.core.global.infrastructure.aws.s3.payload.response;

import app.orbit.core.global.dto.response.ServerResponsePayload;
import app.orbit.core.global.infrastructure.aws.s3.payload.FileUploadDto;
import java.io.Serializable;

public record FileCreateResponseDto(
    String key,
    String presignedUrl
) implements ServerResponsePayload, Serializable {

    public static FileCreateResponseDto from(FileUploadDto fileUploadDto) {
        return new FileCreateResponseDto(
                fileUploadDto.key(),
                fileUploadDto.presignedUrl()
        );
    }
}
