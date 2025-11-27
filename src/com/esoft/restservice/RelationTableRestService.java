package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Arrays;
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

import com.esoft.model.College;
import com.esoft.model.CollegeDocument;
import com.esoft.model.DocumentType;
import com.esoft.model.EventType;
import com.esoft.model.ExamType;
import com.esoft.model.ExpenseType;
import com.esoft.model.TermGroup;
import com.esoft.model.TuitionType;
import com.esoft.service.BaseService;
import com.esoft.vo.LookUpTableVO;
import com.esoft.vo.RelationAssignmentVO;
import com.esoft.vo.RelationTableVO;

@RestController
@RequestMapping("/service/relationTable")
public class RelationTableRestService {

	private static final Logger LOGGER = Logger.getLogger(RelationTableRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	ServletContext context;
	
	
	@RequestMapping(value = "{entity}/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody RelationTableVO save(@RequestBody RelationTableVO relationTable, 
			@PathVariable("entity") String entity) {
		LOGGER.info("Saving Relation Table:" + relationTable); 
		try {
			saveEntity(entity, relationTable);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return relationTable;
		}
	}
	
	@RequestMapping(value = "{entity}/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody LookUpTableVO lookUpTable, 
			@PathVariable("entity") String entity) {
		LOGGER.info("Saving Look Up Table:" + lookUpTable); 
		try {
			if ("EVENT_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), EventType.class);
			} else if ("EXAM_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), ExamType.class);
			} else if ("TUITION_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TuitionType.class);
			} else if ("TERM_GROUP".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TermGroup.class);
			} else if ("DOCUMENT_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), DocumentType.class);
			} else if ("EXPENSE_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), ExpenseType.class);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			return "Failure";
		} finally {
			return "Success";
		}
	}
	
	
	@RequestMapping(value = "{entity}/getChildAll", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody RelationAssignmentVO getAll(@RequestBody LookUpTableVO parent,
			@PathVariable("entity") String entity) {
		LOGGER.info("RelationTable list Requested");
		
		List<LookUpTableVO> unAssignedItems = new ArrayList<>();
		List<LookUpTableVO> assignedItems = new ArrayList<>();
		if ("COLLEGE|DOCUMENT_TYPE".equals(entity)) {
			List<DocumentType> unAssignedDocuments = (List) baseService.loadAll(DocumentType.class);
			List<DocumentType> assignedDocuments = new ArrayList<>();
			List<CollegeDocument> collegeDocs = (List) baseService.loadByParentsIds(CollegeDocument.class, 
					"college", parent.getId(), null, null);
			for (DocumentType unAssDoc : unAssignedDocuments) {
				unAssignedItems.add(new LookUpTableVO(unAssDoc.getId(), unAssDoc.getName()));
			}
			
			for (CollegeDocument collegeDocument : collegeDocs) {
				assignedItems.add(new LookUpTableVO(collegeDocument.getDocumentType().getId(), 
						collegeDocument.getDocumentType().getName()));
			}
			
			unAssignedItems.removeAll(assignedItems);
		} 
		
		RelationAssignmentVO assignVO = new RelationAssignmentVO();
		assignVO.setAssignedItems(assignedItems);
		assignVO.setUnAssignedItems(unAssignedItems);
		
		return assignVO;
	}

	
	private void saveEntity(String entity, RelationTableVO relationTable) {
		if ("COLLEGE|DOCUMENT_TYPE".equals(entity)) {
			College college = new College(relationTable.getParent().getId());
			
			List<CollegeDocument> collegeDocs = (List) baseService.loadByParentsIds(CollegeDocument.class, 
					"college", relationTable.getParent().getId(), null, null);
			
			List<LookUpTableVO> assignedItems = new ArrayList<>();
			
			for (CollegeDocument collegeDocument : collegeDocs) {
				assignedItems.add(new LookUpTableVO(collegeDocument.getDocumentType().getId(), 
						collegeDocument.getDocumentType().getName()));
			}
			
			assignedItems.removeAll(Arrays.asList(relationTable.getChilds()));
			
			for (LookUpTableVO lt : relationTable.getChilds()) {
				DocumentType documentType = new DocumentType(lt.getId(), lt.getName());
				CollegeDocument collegeDocument = new CollegeDocument();
				collegeDocument.setCollege(college);
				collegeDocument.setDocumentType(documentType);

				CollegeDocument cd = (CollegeDocument) baseService.findByParents(CollegeDocument.class,
						"college", college.getId(), "documentType", documentType.getId());

				if (cd == null) {
					baseService.save(collegeDocument);
				}
			}
			
			for (LookUpTableVO lt : assignedItems) {
				DocumentType documentType = new DocumentType(lt.getId(), lt.getName());
				CollegeDocument cd = (CollegeDocument) baseService.findByParents(CollegeDocument.class,
						"college", college.getId(), "documentType", documentType.getId());

				if (cd != null) {
					baseService.delete(cd);
				}
			}
		} 
	}

}