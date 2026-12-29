package lab.s2jh.orbita.crm.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.DateJsonSerializer;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.module.auth.entity.User;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "crm_project_info")
@MetaData("项目信息")
public class ProjectInfo extends BaseNativeEntity {

    @JsonView(JsonViews.Public.class)
    @MetaData("名称")
    @Column(length = 64, nullable = false)
    private String name;

    @JsonView(JsonViews.Public.class)
    @MetaData("备注")
    private String remarks;

    @JsonView(JsonViews.Public.class)
    @MetaData("公司")
    private String company;

    @JsonView(JsonViews.Public.class)
    @MetaData("负责人")
    private String principal;

    @JsonView(JsonViews.Public.class)
    @MetaData("联系方式")
    private String contact;

    @JsonSerialize(using = DateJsonSerializer.class)
    @JsonView(JsonViews.Public.class)
    @MetaData("开始日期")
    private Date startDate;

    @JsonSerialize(using = DateJsonSerializer.class)
    @JsonView(JsonViews.Public.class)
    @MetaData("结束日期")
    private Date endDate;

    @JsonView(JsonViews.Public.class)
    @MetaData("等级")
    @Column(nullable = false)
    private LevelEnum level = LevelEnum.A;

    @JsonView(JsonViews.Admin.class)
    @MetaData("绑定用户")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @JsonView(JsonViews.Admin.class)
    @MetaData("跟进时间")
    private Date followTime;

    @JsonView(JsonViews.Admin.class)
    @Transient
    private Long userId;

    @JsonView(JsonViews.Admin.class)
    @MetaData("禁用标识")
    @Column(nullable = false)
    private Boolean disabled = false;

    public enum LevelEnum {
        A, B, C, D;
    }

}
