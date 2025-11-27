package com.esoft.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.model.StudentTuitionVO;
import com.esoft.util.Utils;
import com.esoft.vo.ProductCopyUserVO;
import com.esoft.vo.ProductCopyVO;
import com.esoft.vo.stocks.ProductVO;

@Repository("productDao")
@Scope("singleton")
public class ProductDaoImpl extends HibernateDaoSupport implements ProductDao {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	public ProductDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}

	
	public ProductDaoImpl() {

	}

	public List<ProductVO> getProductVos(String searchText) {

		String sql = "SELECT PR.PRODUCT_ID,RM.NAME LOCATION, PR.NAME, PR.PRODUCT_CODE, PR.ISBN, PR.PAGES, PR.LANGUAGE_ID, LG.NAME AS LANGUAGE_NAME, "
				+ "PR.EDITION, PR.RETURNABLE, PR.AUTHOR_ID, CONCAT(AU.LAST_NAME, ' ', AU.FIRST_NAME) AS AUTHOR_NAME, PR.PUBLISHER_ID, "
				+ "PU.NAME AS PUBLISHER_NAME, "
				+ "PR.PUBLICATION_YEAR, PR.CATEGORY_ID, CAT.NAME AS CATEGORY_NAME, PR.BRAND_ID, BR.NAME AS BRAND_NAME, PR.DESCRIPTION, "
				+ "PR.STATUS, PR.PIC, PR.QTY, PR.QTY_IN_STOCK, PR.MIN_QTY " + "FROM PRODUCT PR "
				+ "LEFT OUTER JOIN CATEGORY CAT ON PR.CATEGORY_ID = CAT.CATEGORY_ID "
				+ "LEFT OUTER JOIN LANGUAGE LG ON PR.LANGUAGE_ID = LG.LANGUAGE_ID "
				+ "LEFT OUTER JOIN PUBLISHER PU ON PR.PUBLISHER_ID = PU.PUBLISHER_ID "
				+ "LEFT OUTER JOIN AUTHOR AU ON PR.AUTHOR_ID = AU.AUTHOR_ID "
				+ "LEFT OUTER JOIN BRAND BR ON PR.BRAND_ID = BR.BRAND_ID "
				+ "LEFT OUTER JOIN ROOM RM ON (PR.ROOM_ID=RM.ROOM_ID) "
				+ "WHERE PR.NAME LIKE :searchText OR PR.ISBN LIKE :searchText "
				+ "OR AU.LAST_NAME LIKE :searchText OR AU.FIRST_NAME LIKE :searchText "
				+ "OR PU.NAME LIKE :searchText OR CAT.NAME LIKE :searchText ";

		SqlParameterSource namedParameters = new MapSqlParameterSource("searchText", "%" + searchText + "%");
		List<ProductVO> products = getNamedParameterJdbcTemplate().query(sql, namedParameters, new ProductRowMapper());

		return products;
	}

	public List<ProductCopyVO> getProductCopyVos(Long productId) {

		String sql = "SELECT PC.PRODUCT_COPY_ID, PC.CODE, PC.STATUS, PR.PRODUCT_ID, PR.NAME AS PRODUCT_NAME "
				+ "FROM PRODUCT_COPY PC " + "JOIN PRODUCT PR ON PC.PRODUCT_ID = PR.PRODUCT_ID "
				+ "WHERE PR.PRODUCT_ID = :productId ";

		SqlParameterSource namedParameters = new MapSqlParameterSource("productId", productId);
		List<ProductCopyVO> productCopies = getNamedParameterJdbcTemplate().query(sql, namedParameters,
				new ProductCopyRowMapper());

		return productCopies;
	}

	public List<ProductCopyUserVO> getProductCopyUserVos(Long userId) {

		String sql = "SELECT PCU.PRODUCT_COPY_USER_ID, PC.PRODUCT_COPY_ID, PC.CODE AS PRODUCT_COPY_CODE, "
				+ "		P.PRODUCT_ID, P.NAME PRODUCT_NAME, P.ISBN, U.USER_ID, U.FIRST_NAME, U.LAST_NAME, "
				+ "		U.MIDDLE_NAME, PCU.ISSUE_DATE, PCU.DUE_DATE, PCU.RETURN_DATE, PCU.FINE, PCU.WAIVED_FINE, U.E_MAIL "
				+ "FROM PRODUCT_COPY_USER PCU "
				+ "INNER JOIN PRODUCT_COPY PC ON PCU.PRODUCT_COPY_ID = PC.PRODUCT_COPY_ID "
				+ "INNER JOIN PRODUCT P ON PC.PRODUCT_ID = P.PRODUCT_ID "
				+ "INNER JOIN USERS U ON PCU.USER_ID = U.USER_ID " + "WHERE U.USER_ID = :userId";

		SqlParameterSource namedParameters = new MapSqlParameterSource("userId", userId);
		List<ProductCopyUserVO> productCopyUsers = getNamedParameterJdbcTemplate().query(sql, namedParameters,
				new ProductCopyUserRowMapper());

		return productCopyUsers;
	}
	
	public List<ProductCopyUserVO> getProductCopyUserVos(boolean isReminder) {
		

		Long daysBetweenPayAlerts = Utils.getConfig("DAYS_BETWEEN_INVENTORY_ALERT") != null
				? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_INVENTORY_ALERT")) : 7;

		String sql = "SELECT PCU.PRODUCT_COPY_USER_ID, PC.PRODUCT_COPY_ID, PC.CODE AS PRODUCT_COPY_CODE, "
				+ "		P.PRODUCT_ID, P.NAME PRODUCT_NAME, P.ISBN, U.USER_ID, U.FIRST_NAME, U.LAST_NAME, "
				+ "		U.MIDDLE_NAME, PCU.ISSUE_DATE, PCU.DUE_DATE, PCU.RETURN_DATE, PCU.FINE, PCU.WAIVED_FINE, U.E_MAIL "
				+ "FROM PRODUCT_COPY_USER PCU "
				+ "INNER JOIN PRODUCT_COPY PC ON PCU.PRODUCT_COPY_ID = PC.PRODUCT_COPY_ID "
				+ "INNER JOIN PRODUCT P ON PC.PRODUCT_ID = P.PRODUCT_ID "
				+ "INNER JOIN USERS U ON PCU.USER_ID = U.USER_ID " 
				+ "WHERE PCU.RETURN_DATE IS NULL AND JOB_TYPE_TYPE "
				+ "AND (PCU.LAST_REMIND_DATE IS NULL OR DATE_ADD(PCU.LAST_REMIND_DATE, INTERVAL "
				+ daysBetweenPayAlerts + " DAY) <= CURDATE()) "
				+ "ORDER BY PCU.DUE_DATE ";

		if (isReminder) {
			sql = sql.replace("JOB_TYPE_TYPE",
					" PCU.DUE_DATE <= CURDATE() + 3 ");
		} else {
			sql = sql.replace("JOB_TYPE_TYPE", " PCU.DUE_DATE <= CURDATE() ");
		}
		
		SqlParameterSource namedParameters = new MapSqlParameterSource();
		List<ProductCopyUserVO> productCopyUsers = getNamedParameterJdbcTemplate().query(sql, namedParameters,
				new ProductCopyUserRowMapper());

		return productCopyUsers;
	}
	

	private class ProductCopyUserRowMapper implements RowMapper<ProductCopyUserVO> {

		public ProductCopyUserVO mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
			boolean isOverDue = false;
			if (resultSet.getDate("RETURN_DATE") == null && new Date().after(resultSet.getDate("DUE_DATE"))) {
				isOverDue = true;
			}

			ProductCopyUserVO productCopyUser = new ProductCopyUserVO(resultSet.getLong("PRODUCT_COPY_USER_ID"),
					resultSet.getLong("PRODUCT_COPY_ID"), resultSet.getString("PRODUCT_COPY_CODE"),
					resultSet.getLong("PRODUCT_ID"), resultSet.getString("PRODUCT_NAME"), resultSet.getString("ISBN"),
					resultSet.getLong("USER_ID"), resultSet.getString("FIRST_NAME"), resultSet.getString("LAST_NAME"),
					resultSet.getString("MIDDLE_NAME"), resultSet.getDate("ISSUE_DATE"), resultSet.getDate("DUE_DATE"),
					isOverDue, resultSet.getDate("RETURN_DATE"), resultSet.getDouble("FINE"),
					resultSet.getDouble("WAIVED_FINE"), resultSet.getString("E_MAIL"));
			return productCopyUser;

		}
	}

	private class ProductCopyRowMapper implements RowMapper<ProductCopyVO> {

		public ProductCopyVO mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
			ProductCopyVO productCopy = new ProductCopyVO(resultSet.getLong("PRODUCT_COPY_ID"),
					resultSet.getString("CODE"), resultSet.getShort("STATUS"), resultSet.getLong("PRODUCT_ID"),
					resultSet.getString("PRODUCT_NAME"));
			return productCopy;
		}
	}

	private class ProductRowMapper implements RowMapper<ProductVO> {

		public ProductVO mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
			ProductVO product = new ProductVO(resultSet.getLong("PRODUCT_ID"), resultSet.getString("PRODUCT_CODE"),
					resultSet.getString("NAME"), resultSet.getString("ISBN"), resultSet.getInt("PAGES"),
					resultSet.getInt("PUBLICATION_YEAR"), resultSet.getString("EDITION"),
					resultSet.getShort("RETURNABLE"), resultSet.getLong("AUTHOR_ID"),
					resultSet.getString("AUTHOR_NAME"), resultSet.getLong("PUBLISHER_ID"),
					resultSet.getString("PUBLISHER_NAME"), resultSet.getLong("LANGUAGE_ID"),
					resultSet.getString("LANGUAGE_NAME"), resultSet.getLong("BRAND_ID"),
					resultSet.getString("BRAND_NAME"), resultSet.getString("PIC"), resultSet.getInt("QTY"),
					resultSet.getInt("QTY_IN_STOCK"), resultSet.getInt("MIN_QTY"), resultSet.getString("DESCRIPTION"),
					resultSet.getShort("STATUS"), resultSet.getLong("CATEGORY_ID"),
					resultSet.getString("CATEGORY_NAME"));
			return product;
		}
	}

	private NamedParameterJdbcTemplate getNamedParameterJdbcTemplate() {
		return namedParameterJdbcTemplate;
	}

	public List<ProductCopyVO> getProductCopyVos(Long productId, short status) {

		String sql = "SELECT PC.PRODUCT_COPY_ID, PC.CODE, PC.STATUS, PR.PRODUCT_ID, PR.NAME AS PRODUCT_NAME "
				+ "FROM PRODUCT_COPY PC " + "JOIN PRODUCT PR ON PC.PRODUCT_ID = PR.PRODUCT_ID "
				+ "WHERE PR.PRODUCT_ID = :productId " + "AND PC.STATUS = :status";

		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("productId", productId);
		namedParameters.addValue("status", status);  		 
		
		List<ProductCopyVO> productCopies = getNamedParameterJdbcTemplate().query(sql, namedParameters,
				new ProductCopyRowMapper());

		return productCopies;
	}
	
	public void updateProductCopyUserLatestRemindDate(List<ProductCopyUserVO> productCopyUsers) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		session.doWork(new Work() {
			public void execute(Connection connection) throws SQLException {
				PreparedStatement ps = connection
						.prepareStatement("UPDATE PRODUCT_COPY_USER SET LAST_REMIND_DATE = SYSDATE() "
								+ "WHERE PRODUCT_COPY_USER_ID = ? ");
				for (ProductCopyUserVO pcuvo : productCopyUsers) {
					ps.setLong(1, pcuvo.getId());
					ps.executeUpdate();
				}
			}
		});
	}

}
