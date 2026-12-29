package lab.s2jh.orbita.crm.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.crm.entity.ProjectInfo;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectInfoDao extends BaseDao<ProjectInfo, Long> {

    void deleteAllByIdIn(Long... ids);

    ProjectInfo findFirstByIdAndDisabled(Long id, Boolean disabled);

}