package lab.s2jh.orbita.crm.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.crm.dao.ProjectInfoDao;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ProjectInfoService extends BaseService<ProjectInfo, Long> {

    @Autowired
    private ProjectInfoDao projectInfoDao;

    @Override
    protected ProjectInfoDao getEntityDao() {
        return projectInfoDao;
    }

    public void deleteAllById(Long... ids) {
        getEntityDao().deleteAllByIdIn(ids);
    }

    public List<ProjectInfo> findAll() {
        return getEntityDao().findAll();
    }

    public List<ProjectInfo> searchEnabledByUserAndLevelAndStatus(User user, ProjectInfo.LevelEnum level, String searchVal) {
        return getEntityDao().findAll((root, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.equal(root.get("disabled"), false));
            predicates.add(criteriaBuilder.equal(root.get("user"), user));

            if (level != null) {
                predicates.add(criteriaBuilder.equal(root.get("level"), level));
            }

            if (StringUtils.isNotBlank(searchVal)) {
                String finalSearchVal = "%" + searchVal.replaceAll("\\s+", "%") + "%";
                predicates.add(
                        criteriaBuilder.or(
                                criteriaBuilder.like(root.get("name"), finalSearchVal),
                                criteriaBuilder.like(root.get("remarks"), finalSearchVal),
                                criteriaBuilder.like(root.get("principal"), finalSearchVal),
                                criteriaBuilder.like(root.get("company"), finalSearchVal),
                                criteriaBuilder.like(root.get("contact"), finalSearchVal)
                        )
                );
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

    public ProjectInfo findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }

}
