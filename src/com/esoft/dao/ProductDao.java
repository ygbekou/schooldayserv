package com.esoft.dao;

import java.util.List;

import com.esoft.vo.ProductCopyUserVO;
import com.esoft.vo.ProductCopyVO;
import com.esoft.vo.stocks.ProductVO;

public interface ProductDao {

	public List<ProductVO> getProductVos(String searchText);
	
	public List<ProductCopyVO> getProductCopyVos(Long productId);
	
	public List<ProductCopyUserVO> getProductCopyUserVos(Long userId);

	public List getProductCopyVos(Long productId, short status);
	
	public List<ProductCopyUserVO> getProductCopyUserVos(boolean isReminder);
	
	public void updateProductCopyUserLatestRemindDate(List<ProductCopyUserVO> productCopyUsers);
	
}
