package lab.s2jh.orbita.crm.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.orbita.crm.dao.CustomerFollowDao;
import lab.s2jh.orbita.crm.entity.CustomerFollow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class CustomerFollowService extends BaseService<CustomerFollow, Long> {

    @Autowired
    private CustomerFollowDao CustomerFollowDao;

    @Override
    protected CustomerFollowDao getEntityDao() {
        return CustomerFollowDao;
    }

    @Override
    public CustomerFollow save(CustomerFollow entity) {
        entity.getCustomerInfo().setFollowTime(new Date());
        return super.save(entity);
    }

    public List<CustomerFollow> findEnabledByCustomer(Long customerId) {
        return getEntityDao().findAllByCustomerInfo_IdAndDisabledOrderByTimeDescIdDesc(customerId, false);
    }

    public void deleteAllById(Long... ids) {
        getEntityDao().deleteAllByIdIn(ids);
    }

    public void deleteAllByCustomerInfo(Long... ids) {
        getEntityDao().deleteAllByCustomerInfo_IdIn(ids);
    }

    public CustomerFollow findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }


}
