package cn.sh.lz.docs;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Schema(description = "400", name = "BadRequestError")
public class BadRequestErrorResponse {
    @Schema(description = "timestamp", example = "2024-05-04T01:04:05.001+08:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private OffsetDateTime timestamp;

    @Schema(description = "status", example = "400", requiredMode = Schema.RequiredMode.REQUIRED)
    private int status;

    @Schema(description = "error", example = "Bad Request", requiredMode = Schema.RequiredMode.REQUIRED)
    private String error;

    @Schema(description = "path", example = "/api/{...}", requiredMode = Schema.RequiredMode.REQUIRED)
    private String path;
}
