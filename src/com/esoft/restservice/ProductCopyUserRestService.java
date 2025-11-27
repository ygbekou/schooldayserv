package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.User;
import com.esoft.model.stocks.Product;
import com.esoft.model.stocks.ProductCopy;
import com.esoft.model.stocks.ProductCopyUser;
import com.esoft.service.BaseService;
import com.esoft.service.ProductService;
import com.esoft.vo.ProductCopyUserVO;
import com.esoft.vo.ProductCopyVO;

@RestController
@RequestMapping("/service/productCopyUser")
public class ProductCopyUserRestService {

	private static final Logger LOGGER = Logger.getLogger(ProductCopyUserRestService.class);

	@Autowired
	BaseService baseService;

	@Autowired
	ProductService productService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String save(@RequestBody ProductCopyUserVO productCopyUserVO) {
		LOGGER.info("Saving productCopyUser:" + productCopyUserVO);
		String ret = "Success";
		try {
			baseService.save(this.from(productCopyUserVO));

			// this is a return of just a return date update
			if (productCopyUserVO.getReturnDate() != null) {// this is a return
				ProductCopy pc = (ProductCopy) baseService.getById(ProductCopy.class,
						productCopyUserVO.getProductCopyId());
				if (pc != null) {
					pc.setStatus((short) 0);
					baseService.save(pc);
					Product p = pc.getProduct();
					if (p != null) {
						p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock()) + 1);
						baseService.save(p);
					}
				}
			}
			LOGGER.info("ProductCopyUser saved:" + productCopyUserVO);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Echec de sauvegarde : " + e.getMessage();
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/{userId}/saveBasket", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<ProductCopyUserVO> save(@RequestBody List<ProductCopyVO> productCopyVOs,
			@PathVariable("userId") Long userId) {
		LOGGER.info("Saving productCopys:" + productCopyVOs);
		List<ProductCopyUserVO> rets = this.productService.saveProductCopyUserVos(userId, productCopyVOs);

		for (ProductCopyUserVO productCopyUserVO : rets) {// this is a
															// reservation
			ProductCopy pc = (ProductCopy) baseService.getById(ProductCopy.class, productCopyUserVO.getProductCopyId());
			if (pc != null) {
				pc.setStatus((short) 1);
				baseService.save(pc);
				Product p = pc.getProduct();
				if (p != null) {
					p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock() - 1));
					baseService.save(p);
				}
			}
		}
		return rets;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody ProductCopyUserVO productCopyUserVO) {
		LOGGER.info("Deleting productCopyUser:" + productCopyUserVO);
		String ret = "Success";
		try {
			baseService.delete(from(productCopyUserVO));
			LOGGER.info("Product Copy User deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/userId/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ProductCopyUserVO> searchProducts(@PathVariable("userId") Long userId) {
		LOGGER.info("Product Copy User list Requested");
		List<ProductCopyUserVO> retList = (List) productService.getProductCopyUserVos(userId);
		return retList;
	}

	private ProductCopyUser from(ProductCopyUserVO pcuVo) {
		ProductCopyUser pcu = new ProductCopyUser();
		pcu.setId(pcuVo.getId());
		pcu.setIssueDate(pcuVo.getIssueDate());
		pcu.setDueDate(pcuVo.getDueDate());
		pcu.setReturnDate(pcuVo.getReturnDate());
		pcu.setFine(pcuVo.getFine());
		pcu.setWaivedFine(pcuVo.getWaivedFine());

		// Set ProductCopy
		ProductCopy pc = new ProductCopy();
		pc.setId(pcuVo.getProductCopyId());
		pcu.setProductCopy(pc);

		// Set User
		User user = new User();
		user.setId(pcuVo.getUserId());
		pcu.setUser(user);

		return pcu;
	}

}