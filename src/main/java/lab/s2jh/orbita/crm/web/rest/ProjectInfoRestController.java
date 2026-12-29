package lab.s2jh.orbita.crm.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.security.AuthUserDetails;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
import lab.s2jh.orbita.crm.service.ProjectInfoService;
import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("rest/project")
public class ProjectInfoRestController {

    @Autowired
    private ProjectInfoService projectInfoService;

    @Autowired
    private UserService userService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, "startDate", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
        binder.registerCustomEditor(Date.class, "endDate", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }

    private User getUser() {
        Object principal = SecurityUtils.getSubject().getPrincipal();
        if (!(principal instanceof AuthUserDetails)) {
            return null;
        }
        AuthUserDetails authUserDetails = (AuthUserDetails) principal;
        return userService.findByAuthGuid(authUserDetails.getAuthGuid());
    }

    @GetMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult get(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) ProjectInfo.LevelEnum level,
            @RequestParam(required = false) String searchVal
    ) {
        if (id != null) {
            return OperationResult.buildSuccessResult(projectInfoService.findEnabledOne(id));
        }
        User user = getUser();
        if (user == null) {
            return OperationResult.buildFailureResult("请先登录");
        }
        return OperationResult.buildSuccessResult(projectInfoService.searchEnabledByUserAndLevelAndStatus(user, level, searchVal));
    }

    @ModelAttribute
    public void prepareModel(
            HttpServletRequest request,
            Model model,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if ("POST".equalsIgnoreCase(request.getMethod()) && id != null) {
            model.addAttribute(projectInfoService.findOne(id));
        }
    }

    @PostMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult add(@ModelAttribute ProjectInfo projectInfo) {
        User user = getUser();
        if (user == null) {
            return OperationResult.buildFailureResult("请先登录");
        }
        projectInfo.setUser(user);
        projectInfoService.save(projectInfo);
        projectInfoService.save(projectInfo);
        return OperationResult.buildSuccessResult("保存成功");
    }

    @PostMapping("delete")
    @JsonView(JsonViews.Public.class)
    public OperationResult remove(@RequestParam Long... ids) {
        projectInfoService.deleteAllById(ids);
        return OperationResult.buildSuccessResult("删除成功");
    }

    @GetMapping("options")
    public OperationResult options() {
        Map<String, Object> options = new HashMap<>();

        options.put("levels", ProjectInfo.LevelEnum.values());

        return OperationResult.buildSuccessResult(options);
    }

}
