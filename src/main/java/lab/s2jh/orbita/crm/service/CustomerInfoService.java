package lab.s2jh.orbita.crm.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.crm.dao.CustomerInfoDao;
import lab.s2jh.orbita.crm.entity.CustomerInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomerInfoService extends BaseService<CustomerInfo, Long> {

    @Autowired
    private CustomerInfoDao customerInfoDao;

    @Autowired
    private CustomerFollowService customerFollowService;

    @Override
    protected CustomerInfoDao getEntityDao() {
        return customerInfoDao;
    }

    public List<CustomerInfo> findAll() {
        return getEntityDao().findAll();
    }

    public void deleteAllById(Long... ids) {
        customerFollowService.deleteAllByCustomerInfo(ids);
        getEntityDao().deleteAllByIdIn(ids);
    }

    public List<CustomerInfo> searchEnabledByUserAndLevel(User user, CustomerInfo.LevelEnum level, String searchVal) {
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
                                criteriaBuilder.like(root.get("country"), finalSearchVal),
                                criteriaBuilder.like(root.get("company"), finalSearchVal),
                                criteriaBuilder.like(root.get("position"), finalSearchVal),
                                criteriaBuilder.like(root.get("remarks"), finalSearchVal),
                                criteriaBuilder.like(root.get("mobile"), finalSearchVal),
                                criteriaBuilder.like(root.get("landline"), finalSearchVal)
                        )
                );
            }

            criteriaQuery
                    .where(predicates.toArray(new Predicate[0]))
                    .orderBy(criteriaBuilder.desc(root.get("followTime")), criteriaBuilder.desc(root.get("id")));

            return criteriaQuery.getRestriction();
        });
    }

    public CustomerInfo findEnabledOne(Long id) {
        return getEntityDao().findFirstByIdAndDisabled(id, false);
    }

}
