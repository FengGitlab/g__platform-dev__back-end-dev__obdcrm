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
            data-grid-search="#grid-crm-customer-follow-index">
            <div class="form-group">
                <div class="controls controls-clearfix">
                    <input type="text" name="search['CN_content']" class="form-control input-xlarge" placeholder="内容...">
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
        <table id="grid-crm-customer-follow-index"></table>
    </div>
</div>

<script type="text/javascript">
    $(function() {
        $("#grid-crm-customer-follow-index").data("gridOptions", {
            url : WEB_ROOT + '/admin/crm/customer-follow/list',
            colModel : [ {
                label : '流水号',
                name : 'id',
                hidden : true
            }, {
                label : '用户',
                name : 'customerInfo.user.authUid',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '客户',
                name : 'customerInfo.name',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '内容',
                name : 'content',
                width : 64,
                align : 'center',
                editable: true
            }, {
                label: '时间',
                name: 'time',
                formatter: 'timestamp',
                align: 'center',
                width: 256,
                editable: true,
            }, {
                label : '来源',
                name : 'source',
                formatter : 'select',
                searchoptions : {
                    valueJsonString : '<tags:json value="${sources}"/>'
                },
                width : 64,
                align : 'center',
                editable: true
            }, {
                label : '禁用',
                name : 'disabled',
                width : 32,
                editable : true,
                align : 'center',
                formatter : 'checkbox'
            } ],
            postData: {
               "search['FETCH_customerInfo']" : "INNER"
            },
            editurl : WEB_ROOT + '/admin/crm/customer-follow/edit',
            editrulesurl : WEB_ROOT + '/admin/util/validate?clazz=${clazz}',
            delurl : WEB_ROOT + '/admin/crm/customer-follow/delete',
            fullediturl : WEB_ROOT + '/admin/crm/customer-follow/edit'
        });
    });
</script>
</body>
</html>
