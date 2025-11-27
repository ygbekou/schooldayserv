package com.esoft.restservice;
import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.esoft.model.Book;
import com.esoft.model.CampusImage;
import com.esoft.model.College;
import com.esoft.model.Document;
import com.esoft.model.Level;
import com.esoft.model.News;
import com.esoft.model.PhotoJpope;
import com.esoft.model.StudentProject;
import com.esoft.model.StudentTuition;
import com.esoft.model.StudentTuitionComment;
import com.esoft.model.Subject;
import com.esoft.model.User;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.immo.Reception;
import com.esoft.model.stocks.Product;
import com.esoft.service.BaseService;
import com.esoft.service.LoadDataService;
import com.esoft.util.Constants;
import com.esoft.util.FileUploaderFolder;

@RestController
@RequestMapping("/service/fileUploader")
public class FileUploaderRestService {

	@Autowired
	BaseService baseService;

	@Autowired
	LoadDataService loadDataService;

	@Autowired
	ServletContext context;

	@CrossOrigin
	@RequestMapping(value = "/uploadFile/{entity}/{id}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String uploadFile(@RequestParam("file") MultipartFile file,
			@PathVariable("entity") String entity, @PathVariable("id") Long id) {
		if (!file.isEmpty()) {
			try {
			
				String originalFileExtension = file.getOriginalFilename()
						.substring(file.getOriginalFilename().lastIndexOf("."));

				// transfer to upload folder
				String storageDirectory = null;
				if (context != null && entity != null) {

					// storageDirectory = context.getRealPath("/") + "/images/"
					// + entity;
					if (entity != null && entity.equals("docs")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator +entity+ File.separator+"student_docs";
					}
					else if (entity != null && entity.equals("syllabus")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"syllabus";
					}
					else if (entity != null && entity.equals("projetEtudiant")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"Projets";
					}
					else if (entity != null && entity.equals("recuPaiment")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"student_docs" + File.separator+"recusPaiement";
					}
					else if (entity != null && entity.equals("employeeDocument")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"employee_docs" + File.separator+"employeeDocument";
					}
					else if (entity.equals("exammark") 
							|| entity.equals(FileUploaderFolder.COURSE_ASSIGNMENT.folder())
							|| entity.equals(FileUploaderFolder.COURSE_ASSIGNMENT_RESPONSE.folder())) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator + entity + File.separator + id;
					} 
					else if (entity != null && entity.equals("immobilisation_commande")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"immobilisation" + File.separator+ "commande";
					}
					else if (entity != null && entity.equals("immobilisation_facture_fournisseur")) {
						storageDirectory = Constants.PIC_FOLDER + File.separator + "assets" + File.separator+"docs" + File.separator+"immobilisation" + File.separator+ "facture_fournisseur";
					}
					else {
						storageDirectory = Constants.PIC_FOLDER	 + "/assets/images/" + entity;
					}
					File dir = new File(storageDirectory);
					if (!dir.exists()) {
						dir.mkdirs();
					}

				} else {
					return "Failure";

				}
				String newFilename = null;
				if (entity != null && entity.equals("docs")) {
					newFilename = "doc_" + id + "_" + (new Date().getTime()) + "." + originalFileExtension;
				} 
				else if (entity != null && entity.equals("syllabus")) {
					Subject ns = (Subject) baseService.getById(Subject.class, id);
					//newFilename = "IPNET_SYLLABUS_" + ns.getCode() + "." + originalFileExtension;
					newFilename = "IPNET SYLLABUS " + ns.getCode() + "" + originalFileExtension;
				} 
				else if (entity != null && entity.equals("projetEtudiant")) {
					StudentProject sp = (StudentProject) baseService.getById(StudentProject.class, id);
					//newFilename = "IPNET_SYLLABUS_" + ns.getCode() + "." + originalFileExtension;
					newFilename = "IPNET_PROJET_ETUDIANT_ " + sp.getId() + "" + originalFileExtension;
				} 
				else if (entity != null && entity.equals("recuPaiment")) {
					StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, id);
					newFilename = "RECU_ETUDIANT_TRANCHE" + st.getId() + "_ETUDIANT" + st.getStudent().getId() + "_" + System.currentTimeMillis() + "" + originalFileExtension;
				} 
				else if (entity != null && entity.equals("employeeDocument")) {
				System.out.println(entity+" "+ id);
					EmployeeDocument employeeDocument = (EmployeeDocument) baseService.getById(EmployeeDocument.class, id);
					
					if(employeeDocument.getAnotherDocument()==0){
						newFilename = "DOCUMENT_CONTRAT_EMPLOYE_" + employeeDocument.getEmployee().getId() + "_" + employeeDocument.getEmployeeDocumentType().getName() +  "_" + System.currentTimeMillis() + "" + originalFileExtension;
					}else if(employeeDocument.getAnotherDocument()==1){
						newFilename = employeeDocument.getEmployeeDocumentType().getName()+ "_" + employeeDocument.getEmployee().getId() +  "_" + System.currentTimeMillis() + "" + originalFileExtension;
					}
				} 
				else if (entity.equals("exammark") 
						|| entity.equals(FileUploaderFolder.COURSE_ASSIGNMENT.folder())
						|| entity.equals(FileUploaderFolder.COURSE_ASSIGNMENT_RESPONSE.folder())) {
					newFilename = entity + "_"  + (new Date().getTime()) + originalFileExtension;
				} 
				else if (entity != null && entity.equals("immobilisation_commande")) {
					Reception ns = (Reception) baseService.getById(Reception.class, id);
					newFilename = "IMMOBILISATION_RECEPTION_BON_COMMANDE_" + ns.getPurchaseOrderNumber() + "_" + ns.getId().intValue() + "" + originalFileExtension;
				} 
				else if (entity != null && entity.equals("immobilisation_facture_fournisseur")) {
					Reception ns = (Reception) baseService.getById(Reception.class, id);
					newFilename = "IMMOBILISATION_RECEPTION_FACTURE_FOURNISSEUR_" + ns.getSupplierInvoiceNumber()  + "_" + ns.getId().intValue() + "" + originalFileExtension;
				} 
				else {
					newFilename = entity + "_" + id + ".jpg";
				}

				File newFile = new File(storageDirectory + "/" + newFilename);
				file.transferTo(newFile);

				/*if (entity != null && !(entity.equals("recuPaiment"))) {
					updateEntityImageUrl(entity, id, newFilename);
				}*/
				updateEntityImageUrl(entity, id, newFilename);

			} catch (Exception e) {
				e.printStackTrace();
				return "Failure";
			}
		} else {
			return "Failure";
		}

		return "Success";
	}

	@RequestMapping(value = "/load/{entity}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String uploadFile(@RequestParam("file") MultipartFile file,
			@PathVariable("entity") String entity) {

		String result = null;
		if (!file.isEmpty()) {
			try {
				String originalFileExtension = file.getOriginalFilename()
						.substring(file.getOriginalFilename().lastIndexOf("."));

				// transfer to upload folder
				String tempDir = null;
				if (context != null) {

					tempDir = context.getRealPath("/") + "/temp/data/" + entity;
					File dir = new File(tempDir);
					if (!dir.exists()) {
						dir.mkdirs();
					}

				} else {
					return "Failure";

				}

				File tempFile = new File(tempDir, entity + "Data" + "_" + System.currentTimeMillis() + ".xlsx");
				tempFile.createNewFile();
				file.transferTo(tempFile);

				if ("student".equals(entity)) {
					result = loadDataService.uploadStudentData(tempFile);
				} else if ("teacher".equals(entity)) {
					result = loadDataService.uploadTeacherData(tempFile);
				} else if ("exam".equals(entity)) {
					result = loadDataService.uploadExamData(tempFile);
				}

				// updateEntityImageUrl(entity, id, newFilename);

			} catch (Exception e) {
				e.printStackTrace();
				return "Failure";
			}
		} else {
			return "Failure";
		}

		return StringUtils.isEmpty(result) ? "Success" : result;
	}
	
	
	@RequestMapping(value = "/file/list/{entity}/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<LocalFile> filelist(@PathVariable("entity") String entity, @PathVariable("id") String id) {

		String storageDirectory = Constants.PIC_FOLDER + "/assets/" + entity + "/" + id;
		
		List<LocalFile> results = new ArrayList<LocalFile>();

		File[] files = new File(storageDirectory).listFiles();
		//If this pathname does not denote a directory, then listFiles() returns null. 

		if (files != null) {
			for (File file : files) {
			    if (file.isFile()) {
			        results.add(new LocalFile(id, file.getName()));
			    }
			}
		}
		return results;
	}
	
	@RequestMapping(value = "/file/delete/{entity}/{id}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody String fileName,
			@PathVariable("entity") String entity, @PathVariable("id") String id) {
		
		String storageDirectory = Constants.PIC_FOLDER + "/assets/" + entity + "/" + id;
		String filePath = storageDirectory + File.separator + fileName;
		File file = new File(filePath);
		boolean deleted = false;
		
		if (file.exists()) {
			deleted = file.delete();
		 }  
		
		if (deleted) {
			return "Success";
		} else {
			return "Failed";
		}
	}

	
	private class LocalFile implements Serializable {
		private String parentId;
		private String fileName;
		
		LocalFile (String parentId, String fileName) {
			this.parentId = parentId;
			this.fileName = fileName;
		}
		
		public String getParentId() {
			return parentId;
		}
		public String getFileName() {
			return fileName;
		}

	}
	

	private void updateEntityImageUrl(String entity, Long id, String fileName) {
		if ("news".equals(entity)) {
			News ns = (News) baseService.getById(News.class, id);
			ns.setPic(fileName);
			this.baseService.save(ns);
		} else if ("college".equals(entity)) {
			College ns = (College) baseService.getById(College.class, id);
			ns.setPic(fileName);
			this.baseService.save(ns);
		} else if ("user".equals(entity)) {
			User ns = (User) baseService.getById(User.class, id);
			ns.setPic(fileName);
			this.baseService.save(ns);
		} else if ("subject".equals(entity)) {
			Subject ns = (Subject) baseService.getById(Subject.class, id);
			ns.setPic(fileName);
			this.baseService.save(ns);
		} else if ("gallery".equals(entity)) {
			CampusImage ci = (CampusImage) baseService.getById(CampusImage.class, id);
			ci.setPic(fileName);
			this.baseService.save(ci);
		} else if ("jpope".equals(entity)) {
			PhotoJpope pj = (PhotoJpope) baseService.getById(PhotoJpope.class, id);
			pj.setPic(fileName);
			this.baseService.save(pj);
		} else if ("level".equals(entity)) {
			Level lv = (Level) baseService.getById(Level.class, id);
			lv.setPic(fileName);
			this.baseService.save(lv);
		} else if ("book".equals(entity)) {
			Book bk = (Book) baseService.getById(Book.class, id);
			bk.setPic(fileName);
			this.baseService.save(bk);
		} else if ("docs".equals(entity)) {
			Document doc = (Document) baseService.getById(Document.class, id);
			doc.setFileName(fileName);
			this.baseService.save(doc);
		} else if ("syllabus".equals(entity)) {
			Subject ns = (Subject) baseService.getById(Subject.class, id);
			ns.setSyllabus(fileName);
			this.baseService.save(ns);
		} else if ("projetEtudiant".equals(entity)) {
			StudentProject sp = (StudentProject) baseService.getById(StudentProject.class, id);
			sp.setDescriptionDocument(fileName);
			this.baseService.save(sp);
		} else if ("recuPaiment".equals(entity)) { //receivedDocument
			StudentTuition st = (StudentTuition) baseService.getById(StudentTuition.class, id);
			
			StudentTuitionComment stc = new StudentTuitionComment();
			stc.setReceivedDocument(fileName);
			stc.setStudentTuitionCommentDate(new Date());
			stc.setStudentTuition(st);
			
			this.baseService.save(stc);
		}
		else if ("employeeDocument".equals(entity)) {
			EmployeeDocument employeeDocument = (EmployeeDocument) baseService.getById(EmployeeDocument.class, id);
			
			employeeDocument.setFileName(fileName);
			employeeDocument.setModDate(new Date());
			
			this.baseService.save(employeeDocument);
		}
		else if ("product".equals(entity)) {
			Product product = (Product) baseService.getById(Product.class, id);
			product.setPic(fileName);
			this.baseService.save(product);
		}
		else if ("immobilisation_commande".equals(entity)) {
			Reception reception = (Reception) baseService.getById(Reception.class, id);
			reception.setDocPurchaseOrder(fileName);
			this.baseService.save(reception);
		}
		else if ("immobilisation_facture_fournisseur".equals(entity)) {
			Reception reception = (Reception) baseService.getById(Reception.class, id);
			reception.setDocSupplierInvoice(fileName);
			this.baseService.save(reception); 
		}
	}

}