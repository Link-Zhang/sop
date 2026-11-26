package cn.sh.lz.service;

import cn.sh.lz.dto.BPCreate;
import cn.sh.lz.dto.BPResponse;
import cn.sh.lz.dto.BPUpdate;
import cn.sh.lz.entity.BP;
import cn.sh.lz.repository.BPRepository;
import com.github.f4b6a3.uuid.UuidCreator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class BPService {
    private final BPRepository bpRepository;

    private final Validator validator;

    private BP find(UUID id) {
        return bpRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private void validate(BP bp) {
        Set<ConstraintViolation<BP>> violations = validator.validate(bp);
        if (!violations.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    @Transactional
    public BPResponse create(BPCreate request) {
        // select all by id + insert + select created_at by id
        BP bp = request.toEntity();
        bp.setId(UuidCreator.getTimeOrderedEpoch());
        BP saved = bpRepository.saveAndFlush(bp);
        return BPResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<BPResponse> read() {
        return bpRepository.findAll(Sort.by(Sort.Direction.ASC, "id")).stream().map(BPResponse::from).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BPResponse read(UUID id) {
        return BPResponse.from(find(id));
    }

    @Transactional
    public BPResponse update(UUID id, BPUpdate request) {
        // select all by id  + update
        BP bp = find(id);
        request.applyTo(bp);
        validate(bp);
        return BPResponse.from(bp);
    }

    @Transactional
    public void delete(UUID id) {
        // select all by id + delete
        bpRepository.delete(find(id));
    }
}
