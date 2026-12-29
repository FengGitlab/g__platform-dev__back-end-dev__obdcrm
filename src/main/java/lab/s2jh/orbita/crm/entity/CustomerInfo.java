package lab.s2jh.orbita.crm.entity;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.module.auth.entity.User;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "crm_customer_info")
@MetaData("客户信息")
public class CustomerInfo extends BaseNativeEntity {

    @JsonView(JsonViews.Public.class)
    @MetaData("姓名")
    @Column(length = 64)
    private String name;

    @JsonView(JsonViews.Public.class)
    @MetaData("备注")
    private String remarks;

    @JsonView(JsonViews.Public.class)
    @MetaData("国家")
    @Column(length = 32)
    private String country;

    @JsonView(JsonViews.Public.class)
    @MetaData("公司")
    @Column(length = 64)
    private String company;

    @JsonView(JsonViews.Public.class)
    @MetaData("职位")
    @Column(length = 64)
    private String position;

    @JsonView(JsonViews.Public.class)
    @MetaData("移动电话")
    @Column(length = 16)
    private String mobile;

    @JsonView(JsonViews.Public.class)
    @MetaData("固定电话")
    @Column(length = 16)
    private String landline;

    @JsonView(JsonViews.Public.class)
    @MetaData("等级")
    @Column(length = 64, nullable = false)
    private LevelEnum level = LevelEnum.A;

    @JsonView(JsonViews.Admin.class)
    @MetaData("绑定用户")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @JsonView(JsonViews.Admin.class)
    @Transient
    private Long userId;

    @JsonView(JsonViews.Admin.class)
    @MetaData("跟进时间")
    private Date followTime;

    @JsonView(JsonViews.Admin.class)
    @MetaData("禁用标识")
    @Column(nullable = false)
    private Boolean disabled = false;

    public enum LevelEnum {
        A, B, C, D;
    }

}
