/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.Parameter;
import com.esoft.model.grh.Evaluation;
import com.esoft.model.grh.PaySlip;
import com.esoft.service.BaseService;
import com.esoft.vo.RunReportVO;

import java.text.SimpleDateFormat;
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

@RestController
@RequestMapping("/service/evaluation")
public class EvaluationRestService {

    private static final Logger LOGGER = Logger.getLogger(EvaluationRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    Evaluation save(@RequestBody Evaluation evaluation) {
        LOGGER.info("Saving Evaluation:" + evaluation);
        try {
            baseService.save(evaluation);
            LOGGER.info("Evaluation saved:" + evaluation);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return evaluation;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody Evaluation evaluation) {
        LOGGER.info("Deleting Evaluation:" + evaluation);
        String ret = "Success";
        try {
            baseService.delete(evaluation);
            LOGGER.info("Evaluation deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<Evaluation> getAll() {
        LOGGER.info("Evaluation list Requested");
        List<Evaluation> retList = (List) baseService.loadAll(Evaluation.class);
        return retList;
    }

	/*
	 * Génération DE L'état récapitulatif de paiement des surveillants d'une evaluation
	 */
	@RequestMapping(value = "/printEtatRecapitulatifPaiementSurveillants", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printEtatRecapitulatifPaiementSurveillants(@RequestBody Evaluation evaluation) {
		LOGGER.info("printEtatRecapitulatifPaiementSurveillants:" + evaluation.getId());
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			
			Parameter p = new Parameter();
			p.setName("idEvaluation");
			System.out.println(evaluation.getId());
			p.setValue(evaluation.getId().toString());
			parameters.add(p);

			runReport.setParameters(parameters);
			runReport.setReportName("etatRecapitulatifPaiementSurveillants");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
 
}
