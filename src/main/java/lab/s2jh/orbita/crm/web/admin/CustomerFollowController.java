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
import lab.s2jh.orbita.crm.entity.CustomerFollow;
import lab.s2jh.orbita.crm.entity.CustomerInfo;
import lab.s2jh.orbita.crm.service.CustomerFollowService;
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

@MetaData("CRM:客户跟进管理")
@Controller
@RequestMapping(value = "/admin/crm/customer-follow")
public class CustomerFollowController extends BaseController<CustomerFollow, Long> {

    @Autowired
    private CustomerFollowService customerFollowService;

    @Autowired
    private CustomerInfoService customerInfoService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<CustomerFollow, Long> getEntityService() {
        return customerFollowService;
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        super.initBinder(binder);
        binder.registerCustomEditor(Date.class, "time", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }
    
    @MenuData("CRM:客户跟进")
    @RequiresPermissions("CRM:客户跟进")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        model.addAttribute("sources", EnumUtils.getEnumDataMap(CustomerFollow.SourceEnum.class));
        return "admin/crm/customerFollow-index";
    }   
    
    @RequiresPermissions("CRM:客户跟进")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<CustomerFollow> findByPage(HttpServletRequest request) {
        return super.findByPage(CustomerFollow.class, request);
    }

    @RequiresPermissions("CRM:客户跟进")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") CustomerFollow entity, Model model) {
        model.addAttribute("customers", customerInfoService.findAll());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("sources", EnumUtils.getEnumDataMap(CustomerFollow.SourceEnum.class));

        if (entity.getCustomerInfo() != null) {
            entity.setCustomerId(entity.getCustomerInfo().getId());
        }

        return "admin/crm/customerFollow-inputBasic";
    }

    @RequiresPermissions("CRM:客户跟进")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") CustomerFollow entity, Model model) {
        if (entity.getCustomerId() == null) {
            return OperationResult.buildFailureResult("请选择客户");
        }
        CustomerInfo customerInfo = customerInfoService.findOne(entity.getCustomerId());
        if (customerInfo == null) {
            return OperationResult.buildFailureResult("该客户不存在");
        }
        entity.setCustomerInfo(customerInfo);
        return super.editSave(entity);
    }

    @RequiresPermissions("CRM:客户跟进")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }

}