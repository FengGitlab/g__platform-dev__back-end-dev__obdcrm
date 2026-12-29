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
@Table(name = "crm_schedule_info")
@MetaData("日程信息")
public class ScheduleInfo extends BaseNativeEntity {

    @JsonView(JsonViews.Public.class)
    @MetaData("标题")
    @Column(nullable = false)
    private String title;

    @JsonView(JsonViews.Public.class)
    @MetaData("内容")
    @Lob
    private String content;

    @JsonView(JsonViews.Public.class)
    @MetaData("开始时间")
    @Column(nullable = false)
    private Date startTime;

    @JsonView(JsonViews.Public.class)
    @MetaData("结束时间")
    @Column(nullable = false)
    private Date endTime;

    @JsonView(JsonViews.Admin.class)
    @MetaData("绑定用户")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @JsonView(JsonViews.Admin.class)
    @Transient
    private Long userId;

    @JsonView(JsonViews.Admin.class)
    @MetaData("禁用标识")
    @Column(nullable = false)
    private Boolean disabled = false;

}
