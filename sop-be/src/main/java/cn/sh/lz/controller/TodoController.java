package cn.sh.lz.controller;

import cn.sh.lz.annotation.Delay;
import cn.sh.lz.dto.TodoCreate;
import cn.sh.lz.dto.TodoResponse;
import cn.sh.lz.dto.TodoUpdate;
import cn.sh.lz.http.BadRequestErrorResponse;
import cn.sh.lz.http.NotFoundErrorResponse;
import cn.sh.lz.service.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;

@Delay
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@RestController
@Tag(description = "Todo API", name = "Todo")
public class TodoController {
    private final TodoService todoService;

    @ApiResponses({@ApiResponse(description = "Created", responseCode = "201"), @ApiResponse(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = BadRequestErrorResponse.class)), description = "Bad Request", responseCode = "400")})
    @Operation(summary = "Create Todo")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<TodoResponse> create(@RequestBody @Valid TodoCreate request) {
        TodoResponse response = todoService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.getId()).toUri();
        return ResponseEntity.created(location).body(response);
    }

    @ApiResponse(description = "OK", responseCode = "200")
    @GetMapping
    @Operation(summary = "Read Todo")
    public List<TodoResponse> read() {
        return todoService.read();
    }

    @ApiResponses({@ApiResponse(description = "OK", responseCode = "200"), @ApiResponse(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = NotFoundErrorResponse.class)), description = "Not Found", responseCode = "404")})
    @GetMapping("/{id}")
    @Operation(summary = "Read Todo")
    public TodoResponse read(@PathVariable UUID id) {
        return todoService.read(id);
    }

    @ApiResponses({@ApiResponse(description = "OK", responseCode = "200"), @ApiResponse(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = BadRequestErrorResponse.class)), description = "Bad Request", responseCode = "400"), @ApiResponse(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = NotFoundErrorResponse.class)), description = "Not Found", responseCode = "404")})
    @Operation(summary = "Update Todo")
    @PatchMapping("/{id}")
    public TodoResponse update(@PathVariable UUID id, @RequestBody @Valid TodoUpdate request) {
        return todoService.update(id, request);
    }

    @ApiResponses({@ApiResponse(content = @Content, description = "No Content", responseCode = "204"), @ApiResponse(content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = NotFoundErrorResponse.class)), description = "Not Found", responseCode = "404")})
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Todo")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
