package com.esoft.restservice;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.esoft.model.College;
import com.esoft.model.Cycle;
import com.esoft.model.Level;
import com.esoft.service.BaseService;
import com.esoft.vo.AnyVO;

@RestController
@RequestMapping("/service/cycle")
public class CycleRestService {

	private static final Logger LOGGER = Logger.getLogger(CycleRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Cycle save(@RequestBody Cycle cycle) {
		LOGGER.info("Saving Cycle:" + cycle);
		try {
			baseService.save(cycle);
			LOGGER.info("Cycle saved:" + cycle);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return cycle;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Cycle cycle) {
		LOGGER.info("Deleting Cycle:" + cycle);
		String ret = "Success";
		try {
			baseService.delete(cycle);
			LOGGER.info("Cycle deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Cycle> getAll() {
		LOGGER.info("Cycle list Requested");
		List<Cycle> retList = (List) baseService.loadAll(Cycle.class);
		return retList;
	}

	@RequestMapping(value = "/getAllWithCollge", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Cycle> getAllWithCollge() {
		LOGGER.info("Cycle list Requested");
		List<Cycle> retList = new ArrayList<>();
		//List<Cycle> retList = (List) baseService.loadAll(Cycle.class);
		List<Cycle> listeBruite = (List) baseService.loadAllOrderByColumnAsc(Cycle.class, "ordreAffichageMenuSiteWeb");
		for(Cycle c: listeBruite){
			if(c.getPublier()){
				retList.add(c);
			}
		}
		
//		List<Cycle> retList = (List) baseService.loadAllOrderByColumnAsc(Cycle.class, "ordreAffichageMenuSiteWeb");
		
		List<Cycle> bad = new ArrayList<Cycle>();
		for (Cycle col : retList) {
			// remove formation professionnelles
			boolean brk = false;
			//List<College> colls = (List) baseService.loadAllByColumn(College.class, "cycle.id", col.getId());
			List<College> colls = baseService.getActiveCollegeFormationsProfessionnellesEtEcolesByCycle(col);
			for (College colg : colls) {
				if (colg.getCollegeType()==1) { 
					bad.add(col);
					brk = true;
					break;
				}
			}
			if (!brk)
				col.setColleges(colls);
		}
		retList.removeAll(bad);
		return retList;
	}

	@RequestMapping(value = "/getCycle", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Cycle getCycle(@RequestBody Long cycleId) {

		LOGGER.info("Get getCycle:" + cycleId);
		Cycle cycle = null;
		try {
			cycle = (Cycle) baseService.getById(Cycle.class, cycleId);
			LOGGER.info("Get getCycle::" + cycle);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return cycle;
		}
	}
	
	@RequestMapping(value = "/getCyclesBySchoolyear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getCyclesBySchoolyear(@RequestBody Long schoolYearId) {

		LOGGER.info("Get cycles like:" + schoolYearId); 
		 List<AnyVO> cycles=null;
		try {
			cycles =  baseService.getCyclesBySchoolyear(schoolYearId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return cycles;
		}
	}
	
	@RequestMapping(value = "/getLevelsBySchoolyearAndCycle", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getLevelsBySchoolyearAndCycle(@RequestBody AnyVO searchString) {

		LOGGER.info("Get levels like:" + searchString); 
		 List<AnyVO> levels=null;
		try {
			levels =  baseService.getLevelsBySchoolyearAndCycle(searchString.getId1(), searchString.getId2());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}
	
	@RequestMapping(value = "/getLevelsBySchoolyearAndCycleFromScoolday", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getLevelsBySchoolyearAndCycleFromScoolday(@RequestBody AnyVO searchString) {

		LOGGER.info("Get levels like:" + searchString); 
		 List<AnyVO> levels=null;
		try {
			levels =  baseService.getLevelsBySchoolyearAndCycleFromScoolday(searchString.getId1(), searchString.getId2());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}
	
	@RequestMapping(value = "/getLevelsBySchoolyearAndCycleOnSite", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getLevelsBySchoolyearAndCycleOnSite(@RequestBody AnyVO searchString) {

		LOGGER.info("Get levels like:" + searchString); 
		 List<AnyVO> levels=null;
		try {
			levels =  baseService.getLevelsBySchoolyearAndCycleOnSite(searchString.getId1(), searchString.getId2());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}
	
	@RequestMapping(value = "/getProspectByStatusAndLevel", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getProspectByStatusAndLevel(@RequestBody AnyVO searchString) {

		LOGGER.info("Get levels like:" + searchString); 
		 List<AnyVO> levels=null;
		try {
			levels =  baseService.getProspectByStatusAndLevel(searchString);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}

}