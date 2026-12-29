package lab.s2jh.orbita.crm.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.crm.entity.CustomerInfo;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerInfoDao extends BaseDao<CustomerInfo, Long> {

    void deleteAllByIdIn(Long... ids);

    CustomerInfo findFirstByIdAndDisabled(Long id, Boolean disabled);

}