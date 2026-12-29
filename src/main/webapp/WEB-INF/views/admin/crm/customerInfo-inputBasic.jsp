<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
<form:form class="form-horizontal form-bordered form-label-stripped form-validation"
    action="${ctx}/admin/crm/customer-info/edit" method="post" modelAttribute="entity"
    data-editrulesurl="${ctx}/admin/util/validate?clazz=${clazz}">
    <form:hidden path="id" />
    <form:hidden path="version" />
    <div class="form-actions">
        <button class="btn blue" type="submit" data-grid-reload="#grid-crm-customer-info-index">
            <i class="fa fa-check"></i> 保存
        </button>
        <button class="btn green" type="submit" data-grid-reload="#grid-crm-customer-info-index" data-post-dismiss="modal">保存并关闭
        </button>
        <button class="btn default" type="button" data-dismiss="modal">取消</button>
    </div>
    <div class="form-body">
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">姓名</label>
                    <div class="controls">
                        <form:input path="name" class="form-control"/>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">国家</label>
                    <div class="controls">
                        <form:input path="country" class="form-control"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">备注</label>
                    <div class="controls">
                        <form:input path="remarks" class="form-control"/>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">公司</label>
                    <div class="controls">
                        <form:input path="company" class="form-control"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">移动电话</label>
                    <div class="controls">
                        <form:input path="mobile" class="form-control"/>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">职位</label>
                    <div class="controls">
                        <form:input path="position" class="form-control"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">固定电话</label>
                    <div class="controls">
                        <form:input path="landline" class="form-control"/>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">等级</label>
                    <div class="controls">
                        <form:select path="level" items="${levels}" class="form-control"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">跟进时间</label>
                    <div class="controls">
                        <form:input path="followTime" class="form-control" data-picker="date-time"
                                    data-format="yyyy-mm-dd hh:ii:ss"/>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">绑定用户</label>
                    <div class="controls">
                        <form:select path="userId" items="${users}" itemLabel="authUid" itemValue="id" class="form-control"/>
                    </div>
                </div>
            </div>
        </div>
        <div class="row">
            <div class="col-md-6">
                <div class="form-group">
                    <label class="control-label">禁用</label>
                    <div class="controls controls-radiobuttons">
                        <form:radiobuttons path="disabled" items="${applicationScope.cons.booleanLabelMap}" />
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="form-actions right">
        <button class="btn blue" type="submit" data-grid-reload="#grid-crm-customer-info-index">
            <i class="fa fa-check"></i> 保存
        </button>
        <button class="btn green" type="submit" data-grid-reload="#grid-crm-customer-info-index" data-post-dismiss="modal">保存并关闭
        </button>
        <button class="btn default" type="button" data-dismiss="modal">取消</button>
    </div>
</form:form>
</body>
</html>