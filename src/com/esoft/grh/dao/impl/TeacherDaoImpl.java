package com.esoft.grh.dao.impl;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.grh.dao.TeacherDao;
import com.esoft.model.Teacher;

@Repository("teacherDao")
@Scope("singleton")
public class TeacherDaoImpl extends HibernateDaoSupport implements TeacherDao{
	
	@Autowired
	public TeacherDaoImpl(SessionFactory sessionFactory) {
		 super.setSessionFactory(sessionFactory);
	}

	@Override
	public List<Teacher> getTeacherByTypeAndLevel(String type, String level) {
		try {
			List<Teacher> teachers=(List)this.getHibernateTemplate().find("from Teacher t Where t.teacherType=? AND t.level=? AND t.status=1 ", new Object[] {type,level});
			return teachers;
		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}
		
}
