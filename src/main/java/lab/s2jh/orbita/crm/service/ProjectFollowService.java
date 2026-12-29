package lab.s2jh.orbita.crm.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.orbita.crm.dao.ProjectFollowDao;
import lab.s2jh.orbita.crm.entity.ProjectFollow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class ProjectFollowService extends BaseService<ProjectFollow, Long> {

    @Autowired
    private ProjectFollowDao ProjectFollowDao;

    @Override
    protected ProjectFollowDao getEntityDao() {
        return ProjectFollowDao;
    }

    @Override
    public ProjectFollow save(ProjectFollow entity) {
        entity.getProjectInfo().setFollowTime(new Date());
        return super.save(entity);
    }

    public List<ProjectFollow> findEnabledByProject(Long projectId) {
        return getEntityDao().findAllByProjectInfo_IdAndDisabledOrderByTimeDescIdDesc(projectId, false);
    }

    public void deleteAllById(Long... ids) {
        getEntityDao().deleteAllByIdIn(ids);
    }

    public void deleteAllByProjectInfo(Long... ids) {
        getEntityDao().deleteAllByProjectInfo_IdIn(ids);
    }

    public ProjectFollow findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }


}
