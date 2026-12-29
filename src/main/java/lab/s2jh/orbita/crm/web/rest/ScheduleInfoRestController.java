package lab.s2jh.orbita.crm.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.security.AuthUserDetails;
import lab.s2jh.core.util.DateUtils;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.entity.ScheduleInfo;
import lab.s2jh.orbita.crm.service.ScheduleInfoService;
import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("rest/schedule")
public class ScheduleInfoRestController {

    @Autowired
    private ScheduleInfoService scheduleInfoService;

    @Autowired
    private UserService userService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Date.class, "startTime", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_TIME_FORMAT), true));
        binder.registerCustomEditor(Date.class, "endTime", new CustomDateEditor(new SimpleDateFormat(DateUtils.DEFAULT_TIME_FORMAT), true));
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
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date
    ) {
        User user = getUser();
        if (user == null) {
            return OperationResult.buildFailureResult("请先登录");
        }

        if (date == null) {
            return OperationResult.buildSuccessResult(scheduleInfoService.findEnabledByUser(user));
        }

        Date start = new Date(date.getTime());
        Date end = new Date(date.getTime() + 24L * 60 * 60 * 1000);

        return OperationResult.buildSuccessResult(scheduleInfoService.findAllEnabledByUserAndTime(user, start, end));
    }

    @ModelAttribute
    public void prepareModel(
            HttpServletRequest request,
            Model model,
            @RequestParam(value = "id", required = false) Long id
    ) {
        if ("POST".equalsIgnoreCase(request.getMethod()) && id != null) {
            model.addAttribute(scheduleInfoService.findOne(id));
        }
    }

    @PostMapping
    @JsonView(JsonViews.Public.class)
    public OperationResult add(@ModelAttribute ScheduleInfo scheduleInfo) {
        User user = getUser();
        if (user == null) {
            return OperationResult.buildFailureResult("请先登录");
        }

        scheduleInfo.setUser(user);
        scheduleInfoService.save(scheduleInfo);
        return OperationResult.buildSuccessResult("保存成功");
    }

    @PostMapping("/delete")
    @JsonView(JsonViews.Public.class)
    public OperationResult remove(@RequestParam Long... ids) {
        scheduleInfoService.deleteAllById(ids);
        return OperationResult.buildSuccessResult("删除成功");
    }

}
