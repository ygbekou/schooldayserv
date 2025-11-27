package com.esoft.restservice; 

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
 
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.Payment;
import com.esoft.model.SchoolYear;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentTuition;
import com.esoft.model.Tuition;
import com.esoft.service.BaseService;
import com.esoft.vo.AnyVO;

@RestController
@RequestMapping("/service/tuition")

public class TuitionRestService {

	private static final Logger LOGGER = Logger.getLogger(TuitionRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Tuition createTuition(@RequestBody Tuition tuition) {

		LOGGER.info("Saving Tuition:" + tuition); 
		try {
			baseService.save(tuition);
			LOGGER.info("Tuition saved:" + tuition);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tuition;
		}
	}

	@RequestMapping(value = "/getTuition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Tuition getTuition(@RequestBody Long tuitionId) {

		LOGGER.info("Get Tuition:" + tuitionId); 
		Tuition tuition=null;
		try {
			tuition = (Tuition)baseService.getById(Tuition.class, tuitionId);
			LOGGER.info("Tuition saved:" + tuition);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tuition;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Tuition tuition) {
		LOGGER.info("Deleting Tuition:" + tuition);
		String ret = "Success";
		try {
			List<StudentTuition> sts = (List) baseService.loadByParentsIds(StudentTuition.class, "tuition", tuition.getId(), null, null);
			if(sts.isEmpty()){
				baseService.delete(tuition);
				ret = "Success";
			}else{
				ret = "Failure";
			}
			LOGGER.info("Tuition deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Tuition> getAll() {
		LOGGER.info("Tuition list Requested");
		List<Tuition> list = (List) baseService.loadAll(Tuition.class);
		List<Tuition> retList = new ArrayList<>();
		for(Tuition tu: list){
			if(tu.getDisableTuitionGeneration()==null || tu.getDisableTuitionGeneration()==false){
				retList.add(tu);
			}
		}
		if(retList.isEmpty())
			return list;
		//Collections.sort(retList);
		return retList;
	}
	
	//Méthode pour régler les payements d'une liste étudiant d'une année scolaire donnée
	@RequestMapping(value = "/saveStudentTuitionBySchooYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> saveStudentTuitionBySchooYear(@RequestBody SchoolYear schoolYear) {
		List<String> errors = new ArrayList<String>();
		List<AnyVO> listSt = new ArrayList<AnyVO>(); 
		Payment newP = new Payment();
		Double tuitionAmount = 0d;
		Tuition tt = new Tuition();
		Long sttId = 0L;
		LOGGER.info("Saving StudentTuition:" + schoolYear.getId()); 
		try {
			
			List<AnyVO> list = baseService.getStudentTuitionByYear(schoolYear.getId());
			
			
		if(list != null || !list.isEmpty()){
			// parcourir la liste des montants et des identifiants student_tuition_id
			for(AnyVO sttAny : list){
				
				sttId = sttAny.getId1() == null ? 0L: (Long)sttAny.getId1();
				
				StudentTuition stt = (StudentTuition)baseService.getById(StudentTuition.class, sttAny.getId1() == null ? 0L: (Long)sttAny.getId1());
				if(stt != null){
					tt = stt.getTuition();
					
					// vérifier que la tranche existe
					if(tt != null){
						
					AnyVO an = new AnyVO();
				
	
				List<Payment> pays = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id",sttAny.getId1());
				if(pays != null || !pays.isEmpty()){
					System.out.println("il y a des payements");
					// recherche de la tranche étudiant
					
					// recuperation du montant de la tranche de l'étudiant
					
					
						tuitionAmount = tt.getAmount();
					
					Double paymentAmount = 0d;
					// faire la somme des payments liés à la tranche, et prendre une décision
					for(Payment pay : pays){
						
						paymentAmount += pay.getAmount();
					}
					if( tuitionAmount!=null && paymentAmount < tuitionAmount){
						Double diff = tuitionAmount - paymentAmount;
						System.out.println("différence positive "+ diff);
							newP.setAmount(diff);
							newP.setRebate(0d);
							newP.setPaymentDate(new Date());
							newP.setStudentTuition(stt);
							newP.setEnable(true);
							baseService.save(newP);
							// informations liées à l'étudiant
							an.setString1(stt.getTuition().getTuitionType().getName());
							an.setString2(stt.getStudent().getLastName());
							an.setString3(stt.getStudent().getFirstName());
							an.setString4(sttAny.getString1());
							an.setDate1(stt.getTuition().getDueDate());
							an.setDate2(stt.getTuition().getDueDate());
							an.setVal1(diff);
							an.setString5("Succes");
							listSt.add(an);
						
					}else{
						errors.add("Vérifier bien le montant à payer et le montant payé");
					}
				}
				// Au cas ou l'étudiant n'avait rien payé
				else{
					System.out.println("il n'y a pas de payements");
					newP.setAmount(sttAny.getVal1());
					newP.setRebate(0d);
					newP.setPaymentDate(new Date());
					newP.setStudentTuition(stt);
					newP.setEnable(true);
					baseService.save(newP);
					// informations liées à l'étudiant
					an.setString1(stt.getTuition().getTuitionType().getName());
					an.setString2(stt.getStudent().getLastName());
					an.setString3(stt.getStudent().getFirstName());
					an.setString4(sttAny.getString1());
					an.setDate1(stt.getTuition().getDueDate());
					an.setVal1(sttAny.getVal1());
					an.setString5("Succes");
					listSt.add(an);
				}
				}
					// si la tranche affectée à l'étudiant est supprimée
					else{
						
					}
			}
			
			}
			
			
		}
		System.out.println(listSt.size());
		if(listSt.isEmpty()){
			listSt = null;
		}
		
		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			return listSt;
		}
		
	}

}