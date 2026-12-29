package lab.s2jh.orbita.crm.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.crm.entity.ScheduleInfo;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ScheduleInfoDao extends BaseDao<ScheduleInfo, Long> {

    List<ScheduleInfo> findAllByUserAndDisabledOrderByStartTimeDesc(User user, Boolean disabled);

    @Query("FROM ScheduleInfo WHERE user = ?1 AND (startTime BETWEEN ?2 AND ?3 OR endTime BETWEEN ?2 AND ?3) AND disabled = false ORDER BY startTime DESC")
    List<ScheduleInfo> findAllEnabledByUserAndTime(
            User user,
            Date start,
            Date end
    );

    void deleteAllByIdIn(Long... ids);

}