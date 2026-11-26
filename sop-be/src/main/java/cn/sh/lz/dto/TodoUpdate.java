package cn.sh.lz.dto;

import cn.sh.lz.entity.Todo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Getter
@NoArgsConstructor
@Setter
public class TodoUpdate {
    @Pattern(message = "non-blank", regexp = "(?s).*\\S.*")
    @Schema(description = "Todo Content", example = "postgres")
    @Size(max = 255)
    private String content;

    @Schema(description = "Todo Done", example = "false")
    private Boolean done;

    public void applyTo(Todo todo) {
        if (content != null) {
            todo.setContent(content);
        }
        if (done != null) {
            todo.setDone(done);
        }
    }
}
