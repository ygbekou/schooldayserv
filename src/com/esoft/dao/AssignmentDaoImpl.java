package com.esoft.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.vo.AssignmentResponseVO;

@Repository("assignmentDao")
@Scope("singleton")
public class AssignmentDaoImpl extends HibernateDaoSupport implements AssignmentDao {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	public AssignmentDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}

	public AssignmentDaoImpl() {

	}

	public List<AssignmentResponseVO> getAssignmentResponse(Long assignmentId) {

		String sql = "SELECT AR.ASSIGNMENT_RESPONSE_ID, A.ASSIGNMENT_ID, C.COURSE_ID, ST.STUDENT_ID, ST.MATRICULE, ST.FIRST_NAME, ST.MIDDLE_NAME, "
				+ "ST.LAST_NAME, A.NAME, AR.DESCRIPTION "
				+ "FROM STUDENT ST "
				+ "JOIN STUDENT_COURSE SC ON ST.STUDENT_ID = SC.STUDENT_ID "
				+ "JOIN COURSE C ON SC.COURSE_ID = C.COURSE_ID "
				+ "JOIN ASSIGNMENT A ON C.COURSE_ID = A.COURSE_ID "
				+ "LEFT OUTER JOIN ASSIGNMENT_RESPONSE AR ON A.ASSIGNMENT_ID = AR.ASSIGNMENT_ID AND ST.STUDENT_ID = AR.STUDENT_ID "
				+ "WHERE A.ASSIGNMENT_ID = :assignmentId ";

		SqlParameterSource namedParameters = new MapSqlParameterSource("assignmentId", assignmentId);
		List<AssignmentResponseVO> products = this.namedParameterJdbcTemplate.query(sql, 
				namedParameters, new AssignmentResponseRowMapper());

		return products;
	}
	
	private class AssignmentResponseRowMapper implements RowMapper<AssignmentResponseVO> {

		public AssignmentResponseVO mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
			AssignmentResponseVO assignmentResponse = new AssignmentResponseVO(resultSet.getLong("ASSIGNMENT_RESPONSE_ID"),
					resultSet.getLong("ASSIGNMENT_ID"), resultSet.getLong("COURSE_ID"), resultSet.getLong("STUDENT_ID"),
					resultSet.getString("NAME"), resultSet.getString("DESCRIPTION"), resultSet.getString("MATRICULE"),
					resultSet.getString("FIRST_NAME"), resultSet.getString("LAST_NAME"), resultSet.getString("MIDDLE_NAME"));
			return assignmentResponse;
		}
	}
}
