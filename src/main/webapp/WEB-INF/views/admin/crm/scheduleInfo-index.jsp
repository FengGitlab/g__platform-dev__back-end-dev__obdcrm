<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
<div class="row search-form-default">
    <div class="col-md-12">
        <form method="get" class="form-inline form-validation form-search form-search-init control-label-sm"
              data-grid-search="#grid-crm-schedule-info-index">
            <div class="form-group">
                <div class="controls controls-clearfix">
                    <input type="text" name="search['CN_content']" class="form-control input-xlarge"
                           placeholder="内容...">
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
        <table id="grid-crm-schedule-info-index"></table>
    </div>
</div>

<script type="text/javascript">
    $(function () {
        $("#grid-crm-schedule-info-index").data("gridOptions", {
            url: WEB_ROOT + '/admin/crm/schedule-info/list',
            colModel: [{
                label: '流水号',
                name: 'id',
                hidden: true
            }, {
                label: '标题',
                name: 'title',
                width: 64,
                align: 'center',
                editable: true
            }, {
                label: '内容',
                name: 'content',
                width: 64,
                align: 'center',
                editable: true
            }, {
                label: '开始时间',
                name: 'startTime',
                formatter: 'timestamp',
                align: 'center',
                width: 256,
                editable: true,
            }, {
                label: '结束时间',
                name: 'endTime',
                formatter: 'timestamp',
                align: 'center',
                width: 256,
                editable: true,
            }, {
                label: '绑定用户',
                name: 'user.authUid',
                width: 32,
                align: 'center',
                editable: true
            }, {
                label: '禁用',
                name: 'disabled',
                width: 32,
                editable: true,
                align: 'center',
                formatter: 'checkbox'
            }],
            postData: {
                "search['FETCH_user']": "INNER"
            },
            editurl: WEB_ROOT + '/admin/crm/schedule-info/edit',
            editrulesurl: WEB_ROOT + '/admin/util/validate?clazz=${clazz}',
            delurl: WEB_ROOT + '/admin/crm/schedule-info/delete',
            fullediturl: WEB_ROOT + '/admin/crm/schedule-info/edit'
        });
    });
</script>
</body>
</html>
