package com.abilists.bean.model.works;

import java.io.Serializable;
import java.util.List;

public class UserTasksProjectModel extends UserTasksModel implements Serializable {

	private static final long serialVersionUID = 1L;

	private String upName;
	private List<UserFilesModel> subUserFilesList;

	public String getUpName() {
		return upName;
	}
	public void setUpName(String upName) {
		this.upName = upName;
	}
	public List<UserFilesModel> getSubUserFilesList() {
		return subUserFilesList;
	}
	public void setSubUserFilesList(List<UserFilesModel> subUserFilesList) {
		this.subUserFilesList = subUserFilesList;
	}

}
