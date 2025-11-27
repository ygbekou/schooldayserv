package com.esoft.restservice;

import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.stocks.Product;
import com.esoft.model.stocks.ProductCopy;
import com.esoft.service.BaseService;
import com.esoft.service.ProductService;
import com.esoft.vo.ProductCopyVO;
import com.esoft.vo.stocks.ProductVO;

@RestController
@RequestMapping("/service/productCopy")
public class ProductCopyRestService {

	private static final Logger LOGGER = Logger.getLogger(ProductCopyRestService.class);

	@Autowired
	BaseService baseService;

	@Autowired
	ProductService productService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProductCopyVO save(@RequestBody ProductCopyVO productCopyVO) {
		LOGGER.info("Saving productCopy:" + productCopyVO);
		try {
			boolean isLost = false;
			boolean isRecovered = false;
			if (productCopyVO.getId() != null) {// check if declared lost
				ProductCopy pc = (ProductCopy) baseService.getById(ProductCopy.class, productCopyVO.getId());
				if (pc.getStatus() != 2 && productCopyVO.getStatus() == 2) {
					isLost = true;
				}
				if (pc.getStatus() == 2 && productCopyVO.getStatus() != 2) {
					isRecovered = true;
				}
			}
			baseService.save(this.from(productCopyVO));
			// increment product QTY
			if (productCopyVO.getId() == null || productCopyVO.getId() <= 0) {
				Product p = (Product) baseService.getById(Product.class, productCopyVO.getProductId());
				if (p != null) {
					p.setQty((p.getQty() == null ? 0 : p.getQty()) + 1);
					p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock()) + 1);
					baseService.save(p);
				}
			}

			if (isLost) {
				Product p = (Product) baseService.getById(Product.class, productCopyVO.getProductId());
				if (p != null) {
					p.setQty((p.getQty() == null ? 0 : p.getQty() - 1));
					p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock() - 1));
					baseService.save(p);
				}
			}

			if (isRecovered) {
				Product p = (Product) baseService.getById(Product.class, productCopyVO.getProductId());
				if (p != null) {
					p.setQty((p.getQty() == null ? 0 : p.getQty()) + 1);
					if (productCopyVO.getStatus() == 0)
						p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock()) + 1);
					baseService.save(p);
				}
			}
			LOGGER.info("ProductCopy saved:" + productCopyVO);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return productCopyVO;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody ProductCopyVO productCopyVO) {
		LOGGER.info("Deleting product:" + productCopyVO);
		String ret = "Success";
		try {
			baseService.delete(from(productCopyVO));
			// decrement product QTY
			Product p = (Product) baseService.getById(Product.class, productCopyVO.getProductId());
			if (p != null) {
				p.setQty((p.getQty() == null ? 0 : p.getQty() - 1));
				p.setQtyInStock((p.getQtyInStock() == null ? 0 : p.getQtyInStock() - 1));
				baseService.save(p);
			}
			LOGGER.info("Product Copy deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Echec : "+e.getMessage();
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/productId/{productId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ProductCopyVO> searchProducts(@PathVariable("productId") Long productId) {
		LOGGER.info("Product list Requested");
		List<ProductCopyVO> retList = (List) productService.getProductCopyVos(productId);
		return retList;
	}

	@RequestMapping(value = "/getInStockProductCopies/{productId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ProductCopyVO> getInStockProductCopies(@PathVariable("productId") Long productId) {
		LOGGER.info("Product list Requested");
		return (List) productService.getProductCopyVos(productId, (short) 0);
	}

	@RequestMapping(value = "/getProductCopy", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProductCopy getProductCopy(@RequestBody Long productCopyId) {

		LOGGER.info("Get getProductCopy:" + productCopyId);
		ProductCopy productCopy = null;
		try {
			productCopy = (ProductCopy) baseService.getById(ProductCopy.class, productCopyId);
			LOGGER.info("Get getProductCopy::" + productCopy);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return productCopy;
		}
	}

	private ProductCopy from(ProductCopyVO pcVo) {
		ProductCopy pc = new ProductCopy();
		pc.setId(pcVo.getId());
		pc.setCode(pcVo.getCode());
		pc.setStatus(pcVo.getStatus());
		Product pr = new Product();
		pr.setId(pcVo.getProductId());
		pc.setProduct(pr);
		return pc;
	}

	private ProductCopyVO from(ProductCopy pc) {
		ProductCopyVO pcVo = new ProductCopyVO(pc.getId(), pc.getCode(), pc.getStatus(), pc.getProduct().getId(),
				pc.getProduct().getName());
		return pcVo;
	}
}