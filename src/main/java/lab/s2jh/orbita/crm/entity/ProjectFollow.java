package lab.s2jh.orbita.crm.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.DateJsonSerializer;
import lab.s2jh.core.web.json.JsonViews;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "crm_project_follow")
@MetaData("项目跟进")
public class ProjectFollow extends BaseNativeEntity {

    @JsonView(JsonViews.Public.class)
    @MetaData("内容")
    @Lob
    @Column(nullable = false)
    private String content;

    @JsonView(JsonViews.Public.class)
    @JsonSerialize(using = DateJsonSerializer.class)
    @MetaData("时间")
    @Column(nullable = false)
    private Date time = new Date();

    @JsonView(JsonViews.Admin.class)
    @MetaData("项目")
    @ManyToOne
    @JoinColumn(name = "project_info_id", nullable = false)
    private ProjectInfo projectInfo;

    @Transient
    private Long projectId;

    @JsonView(JsonViews.Public.class)
    @MetaData("来源")
    @Column(nullable = false)
    private SourceEnum source;

    @JsonView(JsonViews.Admin.class)
    @MetaData("禁用标识")
    @Column(nullable = false)
    private Boolean disabled = false;

    public enum SourceEnum {

        @MetaData("我方")
        US,

        @MetaData("客户")
        CUSTOMER,

    }

}
