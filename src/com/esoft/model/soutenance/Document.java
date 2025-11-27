package com.esoft.model.soutenance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.esoft.model.BaseEntity;


@Entity
@Table(name = "DOCUMENT")
public class Document extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DOCUMENT_ID", unique = true)
	private Long id;
    
    @Column(name = "FILE_NAME")
    private String fileName;
        
    @Column(name = "PATH")
    private String path;
    
    
    @ManyToOne
    @JoinColumn(name = "TYPE_DOCUMENT_ID", nullable = false)
    private TypeDocument typeDocument;
    
    @ManyToOne
    @JoinColumn(name = "DEMANDE_SOUTENANCE_ID", nullable = true)
    private DemandeSoutenance demandeSoutenance;
    
  
    @ManyToOne
    @JoinColumn(name = "SOUTENANCE_ID", nullable = true)
    private Soutenance soutenance;
    
    
    
	public Document(Long id, String fileName, String path, TypeDocument typeDocument) {
		super();
		this.id = id;
		this.fileName = fileName;
		this.path = path;
		this.typeDocument = typeDocument;
	}

	public Document() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public TypeDocument getTypeDocument() {
		return typeDocument;
	}

	public void setTypeDocument(TypeDocument typeDocument) {
		this.typeDocument = typeDocument;
	}
	
	

}
