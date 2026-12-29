package lab.s2jh.orbita.crm.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.crm.entity.CustomerFollow;
import lab.s2jh.orbita.crm.entity.CustomerInfo;
import lab.s2jh.orbita.crm.service.CustomerFollowService;
import lab.s2jh.orbita.crm.service.CustomerInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("rest/follow/customer")
public class CustomerFollowRestController {

    @Autowired
    private CustomerFollowService customerFollowService;

    @Autowired
    private CustomerInfoService customerInfoService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, "time", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_DATE_FORMAT), true));
    }

    @GetMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult get(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Long customerId
    ) {
        if (id != null) {
            return OperationResult.buildSuccessResult(customerFollowService.findEnabledOne(id));
        }
        if (customerId != null) {
            return OperationResult.buildSuccessResult(customerFollowService.findEnabledByCustomer(customerId));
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
            model.addAttribute(customerFollowService.findOne(id));
        }
    }

    @PostMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult add(@ModelAttribute CustomerFollow customerFollow) {
        if (customerFollow.getCustomerId() == null) {
            return OperationResult.buildFailureResult("请关联客户");
        }
        CustomerInfo customerInfo = customerInfoService.findOne(customerFollow.getCustomerId());
        if (customerInfo == null) {
            return OperationResult.buildFailureResult("该客户不存在");
        }
        customerFollow.setCustomerInfo(customerInfo);
        customerFollowService.save(customerFollow);
        return OperationResult.buildSuccessResult("保存成功");
    }

    @PostMapping("delete")
    @JsonView(JsonViews.Public.class)
    public OperationResult remove(@RequestParam Long... ids) {
        customerFollowService.deleteAllById(ids);
        return OperationResult.buildSuccessResult("删除成功");
    }

}
