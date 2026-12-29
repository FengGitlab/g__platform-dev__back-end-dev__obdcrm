package lab.s2jh.orbita.crm.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.crm.dao.ScheduleInfoDao;
import lab.s2jh.orbita.crm.entity.ScheduleInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class ScheduleInfoService extends BaseService<ScheduleInfo, Long> {

    @Autowired
    private ScheduleInfoDao scheduleInfoDao;

    @Override
    protected ScheduleInfoDao getEntityDao() {
        return scheduleInfoDao;
    }

    public List<ScheduleInfo> findAll() {
        return getEntityDao().findAll();
    }

    public List<ScheduleInfo> findEnabledByUser(User user) {
        return getEntityDao().findAllByUserAndDisabledOrderByStartTimeDesc(user, false);
    }

    public List<ScheduleInfo> findAllEnabledByUserAndTime(User user, Date start, Date end) {
        return getEntityDao().findAllEnabledByUserAndTime(user, start, end);
    }

    public void deleteAllById(Long... ids) {
        getEntityDao().deleteAllByIdIn(ids);
    }

}
