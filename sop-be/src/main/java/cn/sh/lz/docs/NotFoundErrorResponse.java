package cn.sh.lz.docs;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Schema(description = "404", name = "NotFoundError")
public class NotFoundErrorResponse {
    @Schema(description = "timestamp", example = "2024-05-04T01:04:05.001+08:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private OffsetDateTime timestamp;

    @Schema(description = "status", example = "404", requiredMode = Schema.RequiredMode.REQUIRED)
    private int status;

    @Schema(description = "error", example = "Not Found", requiredMode = Schema.RequiredMode.REQUIRED)
    private String error;

    @Schema(description = "path", example = "/api/{...}", requiredMode = Schema.RequiredMode.REQUIRED)
    private String path;
}
