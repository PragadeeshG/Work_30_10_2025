package com.test1;

public class RepoAccessUsers {
	private long repoId;
	private String userAccessPSID;
	private String userAccessName;
	private String userAccessEmail;
	private Integer actionOrder;
	private String actionRole;
	private String dlName;
	private boolean isActive;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RepoAccessUsers() {

	}

	public RepoAccessUsers(long repoId, String userAccessPSID, String userAccessName, String userAccessEmail,
			Integer actionOrder, String actionRole, String dlName, boolean isActive, String creationDate,
			String modifiedDate, String entityState) {
		super();
		this.repoId = repoId;
		this.userAccessPSID = userAccessPSID;
		this.userAccessName = userAccessName;
		this.userAccessEmail = userAccessEmail;
		this.actionOrder = actionOrder;
		this.actionRole = actionRole;
		this.dlName = dlName;
		this.isActive = isActive;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getRepoId() {
		return repoId;
	}

	public void setRepoId(long repoId) {
		this.repoId = repoId;
	}

	public String getUserAccessPSID() {
		return userAccessPSID;
	}

	public void setUserAccessPSID(String userAccessPSID) {
		this.userAccessPSID = userAccessPSID;
	}

	public String getUserAccessName() {
		return userAccessName;
	}

	public void setUserAccessName(String userAccessName) {
		this.userAccessName = userAccessName;
	}

	public String getUserAccessEmail() {
		return userAccessEmail;
	}

	public void setUserAccessEmail(String userAccessEmail) {
		this.userAccessEmail = userAccessEmail;
	}

	public Integer getActionOrder() {
		return actionOrder;
	}

	public void setActionOrder(Integer actionOrder) {
		this.actionOrder = actionOrder;
	}

	public String getActionRole() {
		return actionRole;
	}

	public void setActionRole(String actionRole) {
		this.actionRole = actionRole;
	}

	public String getDlName() {
		return dlName;
	}

	public void setDlName(String dlName) {
		this.dlName = dlName;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
