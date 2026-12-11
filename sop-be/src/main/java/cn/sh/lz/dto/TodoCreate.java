package cn.sh.lz.dto;

import cn.sh.lz.entity.Todo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@NoArgsConstructor
@Setter
public class TodoCreate {
    @NotBlank
    @Schema(description = "Todo Content(1-255 non-blank characters)", example = "postgres")
    @Size(max = 255, min = 1)
    private String content;

    @Schema(defaultValue = "false", description = "Todo Done(true/defaults to false)", example = "false")
    private boolean done;

    public Todo toEntity() {
        Todo todo = new Todo();
        todo.setContent(content);
        todo.setDone(done);
        return todo;
    }
}
