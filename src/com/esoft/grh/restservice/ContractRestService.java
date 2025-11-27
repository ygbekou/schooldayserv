/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.Teacher;
import com.esoft.model.User;
import com.esoft.model.grh.Contract;
import com.esoft.model.grh.Employee;
import com.esoft.service.BaseService;
import com.esoft.vo.ContractDetailVO;
import com.esoft.vo.TimeSheetEntryGroupDto;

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


@RestController
@RequestMapping("/service/contract")
public class ContractRestService{

  private static final Logger LOGGER = Logger.getLogger(ContractRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    Contract save(@RequestBody Contract contract) {
        LOGGER.info("Saving Contract:" + contract);
        try {
        	String number = ""+ System.currentTimeMillis();
        	
        	contract.setNumber(number);
            baseService.save(contract);
            LOGGER.info("Contract saved:" + contract);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return contract;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody Contract contract) {
        LOGGER.info("Deleting Contract:" + contract);
        String ret = "Success";
        try {
            baseService.delete(contract);
            LOGGER.info("Contract deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<Contract> getAll() {
        LOGGER.info("Contract list Requested");
        List<Contract> retList = (List) baseService.loadAll(Contract.class);
        return retList;
    }
    
    @RequestMapping(value = "/getByType", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    List<Contract> getContractByType(@RequestBody Long typeId) {

        LOGGER.info("Get Contract for Subject Id:" + typeId);
        List<Contract> contracts = null;
        try {
            contracts = (List) baseService.findActiveByParentsIds(Contract.class, "contractType", typeId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return contracts;
        }
    }
    
    @RequestMapping(value = "/getByEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Contract getByEmployee(@RequestBody Employee employee) {
		LOGGER.info("Contract Requested for employeeId: " + employee.getId());
		Contract contract = (Contract) baseService.findByParents(Contract.class, "employee", employee.getId(), null, null);
		if(contract == null) {
			contract = new Contract();
		}
		return contract;
	}
    
    @RequestMapping(value = "/getByTeacher", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Contract getByTeacher(@RequestBody Teacher teacher) {
		LOGGER.info("Contract Requested for teacherId: " + teacher.getId());
		Contract contract = (Contract) baseService.findByParents(Contract.class, "teacher", teacher.getId(), null, null);
		if(contract == null) {
			contract = new Contract();
		}
		return contract;
	}
    
    
    //Recuperation des infortions sur contracts des enseignants
    @RequestMapping(value = "/list/byuser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ContractDetailVO> getEmployeeOrTeacherContractsDetailByIdUser(@PathVariable("userId") Long userId) {
		List<ContractDetailVO> retList = (List) baseService.getEmployeeOrTeacherContractsDetailByIdUser(userId);		
		return retList;
	}
    

    
}
