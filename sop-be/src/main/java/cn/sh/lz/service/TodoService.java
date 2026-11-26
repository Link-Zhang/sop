package cn.sh.lz.service;

import cn.sh.lz.dto.TodoCreate;
import cn.sh.lz.dto.TodoResponse;
import cn.sh.lz.dto.TodoUpdate;
import cn.sh.lz.entity.Todo;
import cn.sh.lz.repository.TodoRepository;
import com.github.f4b6a3.uuid.UuidCreator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class TodoService {
    private final TodoRepository todoRepository;

    private Todo find(UUID id) {
        return todoRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Transactional
    public TodoResponse create(TodoCreate request) {
        // select all by id + insert + select created_at by id
        Todo todo = request.toEntity();
        todo.setId(UuidCreator.getTimeOrderedEpoch());
        Todo saved = todoRepository.saveAndFlush(todo);
        return TodoResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<TodoResponse> read() {
        return todoRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream().map(TodoResponse::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TodoResponse read(UUID id) {
        return TodoResponse.from(find(id));
    }

    @Transactional
    public TodoResponse update(UUID id, TodoUpdate request) {
        // select all by id  + update
        Todo todo = find(id);
        request.applyTo(todo);
        return TodoResponse.from(todo);
    }

    @Transactional
    public void delete(UUID id) {
        // select all by id + delete
        todoRepository.delete(find(id));
    }
}
