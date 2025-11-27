package com.esoft.service;

import java.util.Date;
import java.util.List;

import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esoft.dao.BaseDao;
import com.esoft.dao.ProductDao;
import com.esoft.model.User;
import com.esoft.model.stocks.ProductCopy;
import com.esoft.model.stocks.ProductCopyUser;
import com.esoft.vo.ProductCopyUserVO;
import com.esoft.vo.ProductCopyVO;
import com.esoft.vo.stocks.ProductVO;

@Service("productService")
public class ProductServiceImpl  extends BaseServiceImpl implements ProductService {

	@Autowired
	@Qualifier("productDao")
	private ProductDao productDao;
	
	@Autowired
	@Qualifier("baseDao")
	private BaseDao baseDao;

	public List<ProductVO> getProductVos(String searchText) {
		return this.productDao.getProductVos(searchText);
	}
	
	public List<ProductCopyVO> getProductCopyVos(Long productId) {
		return this.productDao.getProductCopyVos(productId);
	}
	
	public List<ProductCopyUserVO> getProductCopyUserVos(Long userId) {
		return this.productDao.getProductCopyUserVos(userId);
	}
	
	public List<ProductCopyUserVO> getProductCopyUserVos(boolean isReminder) {
		return this.productDao.getProductCopyUserVos(isReminder);
	}
	
	@Transactional(readOnly = false)
	public List<ProductCopyUserVO> saveProductCopyUserVos(Long userId, List<ProductCopyVO> productCopies) {
		for (ProductCopyVO productCopyVO :  productCopies) {
			baseDao.save(this.from(userId, productCopyVO));
		}
		
		return this.getProductCopyUserVos(userId);
	}
	
	private ProductCopyUser from(Long userId, ProductCopyVO pcVo) {
		ProductCopyUser pcu = new ProductCopyUser();
		pcu.setIssueDate(new Date());
		pcu.setDueDate(LocalDate.now().plusDays(14).toDate());

		// Set ProductCopy
		ProductCopy pc = new ProductCopy();
		pc.setId(pcVo.getId());
		pcu.setProductCopy(pc);
		
		// Set User
		User user = new User();
		user.setId(userId);
		pcu.setUser(user);
		
		return pcu;
	}

	@Override
	public List getProductCopyVos(Long productId, short status) {
		// TODO Auto-generated method stub
		return this.productDao.getProductCopyVos(productId, status);
	}
	
	public void updateProductCopyUserLatestRemindDate(List<ProductCopyUserVO> productCopyUsers) {
		this.productDao.updateProductCopyUserLatestRemindDate(productCopyUsers);
	}
	
}
