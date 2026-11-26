package cn.sh.lz.dto;

import cn.sh.lz.entity.Todo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@AllArgsConstructor
@Builder
@Getter
@NoArgsConstructor
public class TodoResponse {
    @Schema(description = "Todo ID(UUID v7)", example = "01a20ce8-1d51-7317-b0f7-a32b3cb193ed", requiredMode = Schema.RequiredMode.REQUIRED)
    private UUID id;

    @Schema(description = "Todo Content(1-255 non-blank characters)", example = "postgres", requiredMode = Schema.RequiredMode.REQUIRED)
    private String content;

    @Schema(description = "Todo Done(true/defaults to false)", example = "false", requiredMode = Schema.RequiredMode.REQUIRED)
    private boolean done;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX", timezone = "UTC")
    @Schema(description = "Todo Created At(UTC)", example = "2024-05-04T09:04:05.001Z", requiredMode = Schema.RequiredMode.REQUIRED)
    private OffsetDateTime createdAt;

    public static TodoResponse from(Todo todo) {
        return TodoResponse.builder().id(todo.getId()).content(todo.getContent()).done(todo.isDone()).createdAt(todo.getCreatedAt()).build();
    }
}
