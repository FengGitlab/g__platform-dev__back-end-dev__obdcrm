package lab.s2jh.orbita.crm.web.admin;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.entity.ScheduleInfo;
import lab.s2jh.orbita.crm.service.ScheduleInfoService;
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

@MetaData("CRM:日程信息管理")
@Controller
@RequestMapping(value = "/admin/crm/schedule-info")
public class ScheduleInfoController extends BaseController<ScheduleInfo, Long> {

    @Autowired
    private ScheduleInfoService scheduleInfoService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<ScheduleInfo, Long> getEntityService() {
        return scheduleInfoService;
    }

    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        super.initBinder(binder);
        binder.registerCustomEditor(Date.class, "startTime", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_TIME_FORMAT), true));
        binder.registerCustomEditor(Date.class, "endTime", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_TIME_FORMAT), true));
    }
    
    @MenuData("CRM:日程信息")
    @RequiresPermissions("CRM:日程信息")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/crm/scheduleInfo-index";
    }   
    
    @RequiresPermissions("CRM:日程信息")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<ScheduleInfo> findByPage(HttpServletRequest request) {
        return super.findByPage(ScheduleInfo.class, request);
    }

    @RequiresPermissions("CRM:日程信息")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") ScheduleInfo entity, Model model) {
        model.addAttribute("users", userService.findAll());

        if (entity.getUser() != null) {
            entity.setUserId(entity.getUser().getId());
        }

        return "admin/crm/scheduleInfo-inputBasic";
    }

    @RequiresPermissions("CRM:日程信息")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") ScheduleInfo entity,HttpServletRequest request, Model model) {
        System.err.println(JSONObject.toJSONString(entity));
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

    @RequiresPermissions("CRM:日程信息")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }

}