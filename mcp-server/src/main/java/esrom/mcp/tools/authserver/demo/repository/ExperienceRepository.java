package esrom.mcp.tools.authserver.demo.repository;

import esrom.mcp.tools.authserver.demo.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
}
