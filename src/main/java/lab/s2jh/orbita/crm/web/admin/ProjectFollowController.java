package lab.s2jh.orbita.crm.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.util.EnumUtils;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.entity.ProjectFollow;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
import lab.s2jh.orbita.crm.service.ProjectFollowService;
import lab.s2jh.orbita.crm.service.ProjectInfoService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;

@MetaData("CRM:项目跟进管理")
@Controller
@RequestMapping(value = "/admin/crm/project-follow")
public class ProjectFollowController extends BaseController<ProjectFollow, Long> {

    @Autowired
    private ProjectFollowService projectFollowService;

    @Autowired
    private ProjectInfoService projectInfoService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<ProjectFollow, Long> getEntityService() {
        return projectFollowService;
    }

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        super.initBinder(binder);
        binder.registerCustomEditor(Date.class, "time", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }
    
    @MenuData("CRM:项目跟进")
    @RequiresPermissions("CRM:项目跟进")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        model.addAttribute("sources", EnumUtils.getEnumDataMap(ProjectFollow.SourceEnum.class));
        return "admin/crm/projectFollow-index";
    }   
    
    @RequiresPermissions("CRM:项目跟进")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<ProjectFollow> findByPage(HttpServletRequest request) {
        return super.findByPage(ProjectFollow.class, request);
    }
    
    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/crm/projectFollow-inputTabs";
    }

    @RequiresPermissions("CRM:项目跟进")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") ProjectFollow entity, Model model) {
        model.addAttribute("projects", projectInfoService.findAll());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("sources", EnumUtils.getEnumDataMap(ProjectFollow.SourceEnum.class));

        if (entity.getProjectInfo() != null) {
            entity.setProjectId(entity.getProjectInfo().getId());
        }

        return "admin/crm/projectFollow-inputBasic";
    }

    @RequiresPermissions("CRM:项目跟进")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") ProjectFollow entity, Model model) {
        if (entity.getProjectId() == null) {
            return OperationResult.buildFailureResult("请选择项目");
        }
        ProjectInfo projectInfo = projectInfoService.findOne(entity.getProjectId());
        if (projectInfo == null) {
            return OperationResult.buildFailureResult("该项目不存在");
        }
        entity.setProjectInfo(projectInfo);
        return super.editSave(entity);
    }

    @RequiresPermissions("CRM:项目跟进")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}