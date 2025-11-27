/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.StudentTuition;
import com.esoft.model.Teacher;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Contract;
import com.esoft.model.grh.ContractBank;
import com.esoft.model.grh.Employee;
import com.esoft.service.BaseService;
import java.util.List;
import javax.servlet.ServletContext;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author kpizia
 */
@RestController
@RequestMapping("/service/contractBank")
public class ContractBankRestService {
    
    private static final Logger LOGGER = Logger.getLogger(ContractBankRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody ContractBank save(@RequestBody ContractBank contractBank) {
        LOGGER.info("Saving ContractBank:" + contractBank);

    	System.out.println(contractBank.getId() + " " + contractBank.getBank() + " " + contractBank.getContract());
    	
        try {
            
            /* Si une banque est déjà affectée à l'employé */
            if(contractBank.getId() != null) {
            	ContractBank existingContractBank = (ContractBank) baseService.getById(ContractBank.class, contractBank.getId());
            	
            	/* Si on a modifié la banque et/ou le numéro de compte */
            	if (contractBank.getBank() != existingContractBank.getBank() || 
            			contractBank.getEmployeeAccountNumber() != existingContractBank.getEmployeeAccountNumber()) {
            		
            		/* Désactivation de l'ancienne banque */
                	existingContractBank.setStatus((short) 0);
                    baseService.save(existingContractBank);
                	
                    /* Insertion d'une nouvelle ligne */
                	contractBank.setId(null); //Sinon ça fera l'update de l'ancienne ligne
                	contractBank.setStatus((short) 1);
                    baseService.save(contractBank);
            	}
            	
            }
            /* Si aucune banque n'est affectée à l'employé */
            else {
            	contractBank.setStatus((short) 1);
                baseService.save(contractBank);
            }
            
            
            LOGGER.info("ContractBank saved:" + contractBank);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return contractBank;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody ContractBank contractBank) {
        LOGGER.info("Deleting ContractBank:" + contractBank);
        String ret = "Success";
        try {
        	contractBank.setStatus((short) 0);
            baseService.save(contractBank);
            LOGGER.info("Bank deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<ContractBank> getAll() {
        LOGGER.info("Bank list Requested");
        List<ContractBank> retList = (List) baseService.loadAll(ContractBank.class);
        return retList;
    }

    @RequestMapping(value = "/getAllActiveContractBank", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody ContractBank getAllActiveContractBank(@RequestBody Employee employee) {
    	LOGGER.info("ActiveContractBank Requested");
    	
		Contract contract = (Contract) baseService.findByParents(Contract.class, "employee", employee.getId(), null, null);
		
        ContractBank activeContractBank = (ContractBank) baseService.findByActiveParents(ContractBank.class, "contract", contract.getId(), null, null);
        return activeContractBank;
    }
    
    @RequestMapping(value = "/getByEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ContractBank getByEmployee(@RequestBody Employee employee) {
		LOGGER.info("ContractBank Requested for employeeId: " + employee.getId());
		
		ContractBank contractBank = null;
		
		Contract contract = (Contract) baseService.findByParents(Contract.class, "employee", employee.getId(), null, null);
		
		if(contract != null) {
			contractBank = (ContractBank) baseService.findByActiveParents(ContractBank.class, "contract", contract.getId(), null, null);
			
			if(contractBank == null) {
				contractBank = new ContractBank();
				contractBank.setContract(contract);
			}
			
		}
		
		return contractBank;
	}

    

    @RequestMapping(value = "/getAllActiveContractBankForTeacher", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody ContractBank getAllActiveContractBankForTeacher(@RequestBody Teacher teacher) {
    	LOGGER.info("ActiveContractBank Requested");
    	
		Contract contract = (Contract) baseService.findByParents(Contract.class, "teacher", teacher.getId(), null, null);
		
        ContractBank activeContractBank = (ContractBank) baseService.findByActiveParents(ContractBank.class, "contract", contract.getId(), null, null);
        return activeContractBank;
    }
    
    @RequestMapping(value = "/getByTeacher", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ContractBank getByTeacher(@RequestBody Teacher teacher) {
		LOGGER.info("ContractBank Requested for teacherId: " + teacher.getId());
		
		ContractBank contractBank = null;
		
		Contract contract = (Contract) baseService.findByParents(Contract.class, "teacher", teacher.getId(), null, null);
		
		if(contract != null) {
			contractBank = (ContractBank) baseService.findByActiveParents(ContractBank.class, "contract", contract.getId(), null, null);
			
			if(contractBank == null) {
				contractBank = new ContractBank();
				contractBank.setContract(contract);
			}
			
		}
		
		return contractBank;
	}
}
