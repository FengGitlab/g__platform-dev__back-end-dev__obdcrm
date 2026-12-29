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
import lab.s2jh.orbita.crm.entity.CustomerInfo;
import lab.s2jh.orbita.crm.service.CustomerInfoService;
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

@MetaData("CRM:客户信息管理")
@Controller
@RequestMapping(value = "/admin/crm/customer-info")
public class CustomerInfoController extends BaseController<CustomerInfo, Long> {

    @Autowired
    private CustomerInfoService customerInfoService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<CustomerInfo, Long> getEntityService() {
        return customerInfoService;
    }

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        super.initBinder(binder);
        binder.registerCustomEditor(Date.class, "followTime", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_TIME_FORMAT), true));
    }

    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @MenuData("CRM:客户信息")
    @RequiresPermissions("CRM:客户信息")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        model.addAttribute("levels", EnumUtils.getEnumDataMap(CustomerInfo.LevelEnum.class));
        return "admin/crm/customerInfo-index";
    }

    @RequiresPermissions("CRM:客户信息")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<CustomerInfo> findByPage(HttpServletRequest request) {
        return super.findByPage(CustomerInfo.class, request);
    }

    @RequiresPermissions("CRM:客户信息")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") CustomerInfo entity, Model model) {
        model.addAttribute("levels", EnumUtils.getEnumDataMap(CustomerInfo.LevelEnum.class));
        model.addAttribute("users", userService.findAll());

        if (entity.getUser() != null) {
            entity.setUserId(entity.getUser().getId());
        }

        return "admin/crm/customerInfo-inputBasic";
    }

    @RequiresPermissions("CRM:客户信息")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") CustomerInfo entity, Model model) {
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

    @RequiresPermissions("CRM:客户信息")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}