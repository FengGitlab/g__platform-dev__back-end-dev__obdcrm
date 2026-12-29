<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
<div class="row search-form-default">
    <div class="col-md-12">
        <form method="get" class="form-inline form-validation form-search form-search-init control-label-sm"
            data-grid-search="#grid-crm-customer-info-index">
            <div class="form-group">
                <div class="controls controls-clearfix">
                    <input type="text" name="search['CN_name_OR_company_OR_position']" class="form-control input-xlarge" placeholder="姓名 , 公司 , 职位...">
                </div>
            </div>
            <div class="form-group search-group-btn">
                <button class="btn green" type="submmit">
                    <i class="m-icon-swapright m-icon-white"></i>&nbsp; 查&nbsp;询
                </button>
                <button class="btn default" type="reset">
                    <i class="fa fa-undo"></i>&nbsp; 重&nbsp;置
                </button>
            </div>
        </form>
    </div>
</div>
<div class="row">
    <div class="col-md-12">
        <table id="grid-crm-customer-info-index"></table>
    </div>
</div>

<script type="text/javascript">
    $(function() {
        $("#grid-crm-customer-info-index").data("gridOptions", {
            url : WEB_ROOT + '/admin/crm/customer-info/list',
            colModel : [ {
                label : '流水号',
                name : 'id',
                hidden : true
            }, {
                label : '姓名',
                name : 'name',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '备注',
                name : 'remarks',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '国家',
                name : 'country',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '公司',
                name : 'company',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '职位',
                name : 'position',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '移动电话',
                name : 'mobile',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '固定电话',
                name : 'landline',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '等级',
                name : 'level',
                formatter : 'select',
                searchoptions : {
                    valueJsonString : '<tags:json value="${levels}"/>'
                },
                width : 32,
                align : 'center',
                editable: true
            }, {
                label : '绑定用户',
                name : 'user.authUid',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label: '跟进时间',
                name: 'followTime',
                formatter: 'timestamp',
                align: 'center',
                width: 256,
                editable: true,
            }, {
                label : '禁用',
                name : 'disabled',
                width : 32,
                editable : true,
                align : 'center',
                formatter : 'checkbox'
            } ],
            postData: {
               "search['FETCH_user']" : "LEFT"
            },
            editurl : WEB_ROOT + '/admin/crm/customer-info/edit',
            editrulesurl : WEB_ROOT + '/admin/util/validate?clazz=${clazz}',
            delurl : WEB_ROOT + '/admin/crm/customer-info/delete',
            fullediturl : WEB_ROOT + '/admin/crm/customer-info/edit'
        });
    });
</script>
</body>
</html>
