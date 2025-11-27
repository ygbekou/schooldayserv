package com.esoft.util;

public enum FileUploaderFolder {
	COURSE_ASSIGNMENT("course_assignment"),
	COURSE_ASSIGNMENT_RESPONSE("course_assignment_response");
	
	private String folder;

	FileUploaderFolder(String folder) {
        this.folder = folder;
    }

    public String folder() {
        return folder;
    }
}
