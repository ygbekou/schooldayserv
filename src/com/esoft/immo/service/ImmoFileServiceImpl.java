package com.esoft.immo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.immo.dao.ImmoFileDAOImpl;

@Service("immoFileService")
public class ImmoFileServiceImpl implements ImmoFileService {

	 @Autowired
	 @Qualifier(value = "immoFileDao")
	 private ImmoFileDAOImpl dao; 
	
	@Override
	public List<Object> getNotAssignatedFile() {
		
		return dao.getNotAssignatedFile();
	}

}
