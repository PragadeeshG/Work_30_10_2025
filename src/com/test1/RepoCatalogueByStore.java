package com.test1;

public class RepoCatalogueByStore {
	private long rcByStoreOpsCode;
	private long systemCode;
	private long repoaCode;
	private String xReference;
	private String jsonData;
	private String repoaName;
	private String workflowId;
	private String remarks;
	private String description;
	private long availability;
	private boolean isActive;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RepoCatalogueByStore() {

	}

	public RepoCatalogueByStore(long rcByStoreOpsCode, long systemCode, long repoaCode, String xReference,
			String jsonData, String repoaName, String workflowId, String remarks, String description, long availability,
			boolean isActive, String creationDate, String modifiedDate, String entityState) {
		super();
		this.rcByStoreOpsCode = rcByStoreOpsCode;
		this.systemCode = systemCode;
		this.repoaCode = repoaCode;
		this.xReference = xReference;
		this.jsonData = jsonData;
		this.repoaName = repoaName;
		this.workflowId = workflowId;
		this.remarks = remarks;
		this.description = description;
		this.availability = availability;
		this.isActive = isActive;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getRcByStoreOpsCode() {
		return rcByStoreOpsCode;
	}

	public void setRcByStoreOpsCode(long rcByStoreOpsCode) {
		this.rcByStoreOpsCode = rcByStoreOpsCode;
	}

	public long getSystemCode() {
		return systemCode;
	}

	public void setSystemCode(long systemCode) {
		this.systemCode = systemCode;
	}

	public long getRepoaCode() {
		return repoaCode;
	}

	public void setRepoaCode(long repoaCode) {
		this.repoaCode = repoaCode;
	}

	public String getxReference() {
		return xReference;
	}

	public void setxReference(String xReference) {
		this.xReference = xReference;
	}

	public String getJsonData() {
		return jsonData;
	}

	public void setJsonData(String jsonData) {
		this.jsonData = jsonData;
	}

	public String getRepoaName() {
		return repoaName;
	}

	public void setRepoaName(String repoaName) {
		this.repoaName = repoaName;
	}

	public String getWorkflowId() {
		return workflowId;
	}

	public void setWorkflowId(String workflowId) {
		this.workflowId = workflowId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public long getAvailability() {
		return availability;
	}

	public void setAvailability(long availability) {
		this.availability = availability;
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
