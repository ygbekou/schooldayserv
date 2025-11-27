package com.esoft.grh.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.esoft.grh.dao.HourlyCostDao;
import com.esoft.grh.service.HourlyCostService;
import com.esoft.model.grh.Avantage;
import com.esoft.model.grh.HourlyCost;

@Repository("hourlyCostDao")
@Scope("singleton")
public class HourlyCostDaoImpl extends HibernateDaoSupport implements HourlyCostDao {
	@Autowired
    public HourlyCostDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

	@Override
	public HourlyCost getHourlyCostByTypeByLevelByTimeSheetEntryType(String type,String level,Long timeSheetEntryTypeId) {
        List<HourlyCost> hourlyCosts = new ArrayList<>();
        try {
        	
        	hourlyCosts =(List) getHibernateTemplate().find("from HourlyCost hc Where hc.teacherType=? AND hc.level=? AND hc.timeSheetEntryType=? AND hc.status=1",new Object[] {type,level,timeSheetEntryTypeId});
        	return hourlyCosts.get(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    
    
}
