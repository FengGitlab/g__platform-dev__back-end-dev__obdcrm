package lab.s2jh.orbita.crm.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.crm.entity.CustomerFollow;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerFollowDao extends BaseDao<CustomerFollow, Long> {

    List<CustomerFollow> findAllByCustomerInfo_IdAndDisabledOrderByTimeDescIdDesc(Long customerId, Boolean disabled);

    void deleteAllByIdIn(Long... ids);

    void deleteAllByCustomerInfo_IdIn(Long... ids);

    CustomerFollow findFirstByIdAndDisabled(Long id, Boolean disabled);

}