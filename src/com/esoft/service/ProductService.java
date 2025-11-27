package com.esoft.service;

import java.util.List;

import com.esoft.model.BaseEntity;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.vo.ProductCopyUserVO;
import com.esoft.vo.ProductCopyVO;
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SyllabusVO;
import com.esoft.vo.stocks.ProductVO;

public interface ProductService  extends BaseService {
	public List<ProductVO> getProductVos(String searchText);
	
	public List<ProductCopyVO> getProductCopyVos(Long productId);
	
	public List<ProductCopyUserVO> getProductCopyUserVos(Long userId);
	
	public List<ProductCopyUserVO> saveProductCopyUserVos(Long userId, List<ProductCopyVO> productCopies);

	public List getProductCopyVos(Long productId, short status);
	
	public List<ProductCopyUserVO> getProductCopyUserVos(boolean isReminder);
	
	public void updateProductCopyUserLatestRemindDate(List<ProductCopyUserVO> productCopyUsers);

}
