package com.esoft.dao;

import java.util.List;

import com.esoft.vo.AssignmentResponseVO;

public interface AssignmentDao {

	public List<AssignmentResponseVO> getAssignmentResponse(Long assignmentId);
	
}
