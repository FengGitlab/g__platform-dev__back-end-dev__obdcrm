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
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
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

@MetaData("CRM:项目信息管理")
@Controller
@RequestMapping(value = "/admin/crm/project-info")
public class ProjectInfoController extends BaseController<ProjectInfo, Long> {

    @Autowired
    private ProjectInfoService projectInfoService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<ProjectInfo, Long> getEntityService() {
        return projectInfoService;
    }

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        super.initBinder(binder);
        binder.registerCustomEditor(Date.class, "startDate", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
        binder.registerCustomEditor(Date.class, "endDate", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }
    
    @MenuData("CRM:项目信息")
    @RequiresPermissions("CRM:项目信息")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        model.addAttribute("levels", EnumUtils.getEnumDataMap(ProjectInfo.LevelEnum.class));
        return "admin/crm/projectInfo-index";
    }   
    
    @RequiresPermissions("CRM:项目信息")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<ProjectInfo> findByPage(HttpServletRequest request) {
        return super.findByPage(ProjectInfo.class, request);
    }

    @RequiresPermissions("CRM:项目信息")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") ProjectInfo entity, Model model) {
        model.addAttribute("levels", EnumUtils.getEnumDataMap(ProjectInfo.LevelEnum.class));
        model.addAttribute("users", userService.findAll());

        if (entity.getUser() != null) {
            entity.setUserId(entity.getUser().getId());
        }

        return "admin/crm/projectInfo-inputBasic";
    }

    @RequiresPermissions("CRM:项目信息")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") ProjectInfo entity, Model model) {
        if (entity.getUserId() == null) {
            return OperationResult.buildFailureResult("请选择绑定用户");
        }
        User user = userService.findOne(entity.getUserId());
        if (user == null) {
            return OperationResult.buildFailureResult("该用户不存在");
        }
        entity.setUser(user);
        return super.editSave(entity);
    }

    @RequiresPermissions("CRM:项目信息")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}