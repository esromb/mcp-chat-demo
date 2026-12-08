package esrom.mcp.tools.authserver.demo;

import esrom.mcp.tools.authserver.demo.entity.Experience;
import esrom.mcp.tools.authserver.demo.repository.ExperienceRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class EsromExperienceTools {

    @Autowired
    private ExperienceRepository experienceRepository;

    @McpTool(name= "esrom-experiences", description = "This will return Esrom work experience")
    public List<Experience> getExperiences() {
        return experienceRepository.findAll();
    }

    @McpTool(name= "add-esrom-experience", description = "This will add new work experience for Esrom")
    public Experience addExperience(@McpToolParam String companyName, @McpToolParam Date startDate,  @McpToolParam(required = false) Date endDate, @McpToolParam Boolean isCurrent) {
        return experienceRepository.save(new Experience(null, companyName, startDate, endDate, isCurrent));
    }

}
