package com.esoft.immo.restservice;

import java.text.SimpleDateFormat;
import java.util.Date;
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

import com.esoft.model.immo.Assignment;
import com.esoft.model.immo.Material;
import com.esoft.model.immo.MaterialAcquired;
import com.esoft.model.immo.MaterialsAcquired;
import com.esoft.model.immo.Place;
import com.esoft.model.immo.Reception;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/materialsAcquired")
public class MaterialsAcquiredRestService {
	private static final Logger LOGGER = Logger.getLogger(MaterialsAcquiredRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MaterialsAcquired save(@RequestBody MaterialsAcquired materialsAcquired) {
		LOGGER.info("Saving MaterialsAcquired:" + materialsAcquired); 
		try {
			
			//Quantité à générer
			int quantite = 0;
			if(materialsAcquired.getId() == null) {//mode ajout
				quantite = materialsAcquired.getQuantity().intValue();
			}else {//mode modification
				MaterialsAcquired alreadyMaterialsAcquiredSave = (MaterialsAcquired) baseService.findByColumn(MaterialsAcquired.class, "id", materialsAcquired.getId());
				if(alreadyMaterialsAcquiredSave.getQuantity().intValue() < materialsAcquired.getQuantity().intValue()) {
					quantite =  materialsAcquired.getQuantity().intValue() - alreadyMaterialsAcquiredSave.getQuantity().intValue();
				}
			}
			
			
			if(quantite != 0) {//Enregistrer Materiels en gros(MaterialsAcquired) et Generer les materiels
				
				//Calcul du prix total des materiels enregistrés
				List<MaterialsAcquired> retListMaterial = (List) baseService.findByParentsIds(MaterialsAcquired.class,"material",materialsAcquired.getMaterial().getId());
				double amountTotal = 0;
				if(materialsAcquired.getId() == null) {
					amountTotal += materialsAcquired.getAmountTotal().doubleValue();
				}
				for(int i = 0; i < retListMaterial.size(); i++) {
					if(materialsAcquired.getId() != null && retListMaterial.get(i).getId().intValue() == materialsAcquired.getId().intValue()) {
						amountTotal += retListMaterial.get(i).getAmountTotal().doubleValue();
					}else {
						amountTotal += retListMaterial.get(i).getAmountTotal().doubleValue();
					}
				}
				
				
				
				if(amountTotal <= materialsAcquired.getReception().getAmountTotal().doubleValue()) {

					baseService.save(materialsAcquired);
					LOGGER.info("MaterialsAcquired saved:" + materialsAcquired);
					
					if(materialsAcquired.getId() != null) {
						//Mis à jour des prix des anciens materiels enregistres lors de la mise du materialsAcquired
						List<MaterialAcquired> retListMaterialAcquireds = (List) baseService.findByParentsIds(MaterialAcquired.class,"materialsAcquired",materialsAcquired.getId());
						for(int i = 0; i < retListMaterialAcquireds.size(); i++) {
							baseService.save(
									retListMaterialAcquireds.get(i)
									.setOriginValue(materialsAcquired.getUnitPrice())
									.setAmountPurchase(materialsAcquired.getAmountPurchase()/materialsAcquired.getQuantity())
									.setAmountCustoms(materialsAcquired.getAmountCustoms()/materialsAcquired.getQuantity())
							);
						}
					}
					
					
					Place placeInitial = null;
					try {
						//Recherche le Lieu "Magasin"
						placeInitial = (Place) baseService.findByColumn(Place.class, "name", "magasin");
						
						if(placeInitial == null) {
							placeInitial = (new Place())
									.setCode("MAGASIN")
									.setName("MAGASIN")
									.setDescription("MAGASIN");
							baseService.save(placeInitial);
						}
					}catch (Exception e) {
						e.printStackTrace();
					}
					
					
					for(int i = 0; i < quantite; i++) {
						try {
							MaterialAcquired m = (new MaterialAcquired())
									.setIsAffected(false)
									.setOriginValue(materialsAcquired.getUnitPrice())
									.setAmountPurchase(materialsAcquired.getAmountPurchase()/materialsAcquired.getQuantity())
									.setAmountCustoms(materialsAcquired.getAmountCustoms()/materialsAcquired.getQuantity())
									.setMaterialsAcquired(materialsAcquired);
							baseService.save(m);
							m.setIdentificationCode(this.getIdentificationCodeMaterial(materialsAcquired) + m.getId().intValue());
							baseService.save(m);
							
							try {
								//Mettre le materiel au magasin
								Assignment assignInit = (new Assignment())
										.setAssignmentDate(materialsAcquired.getReception().getReceptionDate())
										.setIsUnassign(true)
										.setMaterialAcquired(m)
										.setPlace(placeInitial);
								baseService.save(assignInit);
							}catch (Exception e) {
								e.printStackTrace();
							}
							
						}catch (Exception e) {
							e.printStackTrace();
						}
						
					} 
				}else {
					System.out.println("amount super "+amountTotal);
				}
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return materialsAcquired;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody MaterialsAcquired materialsAcquired) {
		LOGGER.info("Deleting MaterialsAcquired:" + materialsAcquired);
		String ret = "Success";
		try {
			baseService.delete(materialsAcquired);
			LOGGER.info("MaterialsAcquired deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialsAcquired> getAll() {
		LOGGER.info("MaterialsAcquired list Requested");
		List<MaterialsAcquired> retList =(List) baseService.loadAll(MaterialsAcquired.class); 
		return retList;
	}
	
	@RequestMapping(value = "/getByIdReception/{idReception}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialsAcquired> getByIdReception(@PathVariable("idReception") Long idReception) {
		LOGGER.info("MaterialsAcquired list Requested");
		List<MaterialsAcquired> retList = (List) baseService.findByParentsIds(MaterialsAcquired.class,"reception", idReception);
		
		return retList;
	}
	
	private String getIdentificationCodeMaterial(MaterialsAcquired materialsAcquired) {
		String identifiant=null;
		try {			
			String compte=materialsAcquired.getMaterial().getAccountingAccount().getAccountNumber().toUpperCase();
			
			//List<MaterialAcquired> retListAllMaterials = (List) baseService.loadAll(MaterialAcquired.class);
			//List<MaterialsAcquired> retListMaterial = (List) baseService.findByParentsIds(MaterialsAcquired.class,"material",materialsAcquired.getMaterial().getId());
			
			//String purchaseOrderNumberReception = materialsAcquired.getReception().getPurchaseOrderNumber();//.getFolder().getIdentificationCode();		
			//String SlipNumberReception = materialsAcquired.getReception().getSlipNumber();
			String codeMaterial = materialsAcquired.getMaterial().getCode().toUpperCase();
			
			String vendorName = materialsAcquired.getVendor().getName().replaceAll("[^a-zA-Z0-9]", "").replace(" ", "").toUpperCase();
			if(vendorName.length() >= 5) {
				vendorName = vendorName.substring(0, 5);
			}else {
				vendorName = vendorName.substring(0, vendorName.length());
			}
			
			//int niemMaterialInAll = retListAllMaterials.size()+1;
			//int niemMaterialMaterials = retListMaterial.size()+1;
			
			identifiant = "IPNET/"+vendorName+"/"+compte+"/"+codeMaterial+"/"+materialsAcquired.getId().intValue()+"/";
		} catch (Exception e) {
			System.out.println("Material acquired identifiant code generation Error "+e.getMessage());
			e.printStackTrace();
		}
		
		return identifiant;
	}
	
	
}
