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
import com.esoft.service.BaseService;
import com.esoft.service.ProductService;
import com.esoft.vo.stocks.ProductVO;

@RestController
@RequestMapping("/service/product")
public class ProductRestService {

private static final Logger LOGGER = Logger.getLogger(ProductRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	ProductService productService;
	
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProductVO save(@RequestBody Product product) {
		LOGGER.info("Saving product:" + product); 
		try {
			if(product.getAuthor()!=null&&(product.getAuthor().getId()==null||product.getAuthor().getId()==0)){
				product.setAuthor(null);
			}
			if(product.getBrand()!=null&&(product.getBrand().getId()==null||product.getBrand().getId()==0)){
				product.setBrand(null);
			}
			if(product.getLanguage()!=null&&(product.getLanguage().getId()==null||product.getLanguage().getId()==0)){
				product.setLanguage(null);
			}
			if(product.getPublisher()!=null&&(product.getPublisher().getId()==null||product.getPublisher().getId()==0)){
				product.setPublisher(null);
			}
			if(product.getCategory()!=null&&(product.getCategory().getId()==null||product.getCategory().getId()==0)){
				product.setCategory(null);
			}
			
			baseService.save(product);
			LOGGER.info("Product saved:" + product);
			product = (Product) baseService.getById(Product.class, product.getId());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return new ProductVO(product);
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Product product) {
		LOGGER.info("Deleting product:" + product);
		String ret = "Success";
		try {
			if(product.getAuthor()!=null&&(product.getAuthor().getId()==null||product.getAuthor().getId()==0)){
				product.setAuthor(null);
			}
			if(product.getBrand()!=null&&(product.getBrand().getId()==null||product.getBrand().getId()==0)){
				product.setBrand(null);
			}
			if(product.getLanguage()!=null&&(product.getLanguage().getId()==null||product.getLanguage().getId()==0)){
				product.setLanguage(null);
			}
			if(product.getPublisher()!=null&&(product.getPublisher().getId()==null||product.getPublisher().getId()==0)){
				product.setPublisher(null);
			}
			if(product.getCategory()!=null&&(product.getCategory().getId()==null||product.getCategory().getId()==0)){
				product.setCategory(null);
			}
			baseService.delete(product);
			LOGGER.info("Product deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Product> getAll() {
		LOGGER.info("Product list Requested");
		List<Product> retList =(List) baseService.loadAll(Product.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/search/{searchText}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ProductVO> searchProducts(@PathVariable("searchText") String searchText) {
		LOGGER.info("Product list Requested");
		List<ProductVO> retList =(List) productService.getProductVos(searchText);
		return retList;
	}
	
	@RequestMapping(value = "/getProduct", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Product getProduct(@RequestBody Long productId) {

		LOGGER.info("Get getProduct:" + productId); 
		Product product = null;
		try {
			product = (Product) baseService.getById(Product.class, productId);
			LOGGER.info("Get getProduct::" + product);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return product;
		}
	}
}