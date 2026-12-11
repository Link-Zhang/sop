package cn.sh.lz.repository;

import cn.sh.lz.entity.BP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BPRepository extends JpaRepository<BP, UUID> {
}
