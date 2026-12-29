package lab.s2jh.orbita.crm.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.crm.entity.ProjectFollow;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectFollowDao extends BaseDao<ProjectFollow, Long> {

    List<ProjectFollow> findAllByProjectInfo_IdAndDisabledOrderByTimeDescIdDesc(Long customerId, Boolean disabled);

    void deleteAllByIdIn(Long... ids);

    void deleteAllByProjectInfo_IdIn(Long... ids);

    ProjectFollow findFirstByIdAndDisabled(Long id, Boolean disabled);

}