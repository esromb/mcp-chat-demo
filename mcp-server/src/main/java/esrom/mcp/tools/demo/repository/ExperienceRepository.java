package esrom.mcp.tools.demo.repository;

import esrom.mcp.tools.demo.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
}
