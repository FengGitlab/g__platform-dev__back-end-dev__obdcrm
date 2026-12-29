package lab.s2jh.orbita.crm.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.crm.entity.ProjectFollow;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
import lab.s2jh.orbita.crm.service.ProjectFollowService;
import lab.s2jh.orbita.crm.service.ProjectInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("rest/follow/project")
public class ProjectFollowRestController {

    @Autowired
    private ProjectFollowService projectFollowService;

    @Autowired
    private ProjectInfoService projectInfoService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, "time", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }

    @GetMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult get(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Long projectId
    ) {
        if (id != null) {
            return OperationResult.buildSuccessResult(projectFollowService.findEnabledOne(id));
        }
        if (projectId != null) {
            return OperationResult.buildSuccessResult(projectFollowService.findEnabledByProject(projectId));
        }
        return OperationResult.buildFailureResult("缺少参数");
    }

    @ModelAttribute
    public void prepareModel(
            HttpServletRequest request,
            Model model,
            @RequestParam(required = false) Long id
    ) {
        if ("POST".equalsIgnoreCase(request.getMethod()) && id != null) {
            model.addAttribute(projectFollowService.findOne(id));
        }
    }

    @PostMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult add(@ModelAttribute ProjectFollow projectFollow) {
        if (projectFollow.getProjectId() == null) {
            return OperationResult.buildFailureResult("请关联项目");
        }
        ProjectInfo projectInfo = projectInfoService.findOne(projectFollow.getProjectId());
        if (projectInfo == null) {
            return OperationResult.buildFailureResult("该项目不存在");
        }
        projectFollow.setProjectInfo(projectInfo);
        projectFollowService.save(projectFollow);
        return OperationResult.buildSuccessResult("保存成功");
    }

    @PostMapping("delete")
    @JsonView(JsonViews.Public.class)
    public OperationResult remove(@RequestParam Long... ids) {
        projectFollowService.deleteAllById(ids);
        return OperationResult.buildSuccessResult("删除成功");
    }

}
