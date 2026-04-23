package bean;

public class Subject implements java.io.Serializable {
	private String SCHOOL_CD;
	private String SUBJECT_CD;
	private String SUBJECT_NAME;
	public String getSCHOOL_CD() {
		return SCHOOL_CD;
	}
	public void setSCHOOL_CD(String sCHOOL_CD) {
		SCHOOL_CD = sCHOOL_CD;
	}
	public String getSUBJECT_CD() {
		return SUBJECT_CD;
	}
	public void setSUBJECT_CD(String sUBJECT_CD) {
		SUBJECT_CD = sUBJECT_CD;
	}
	public String getSUBJECT_NAME() {
		return SUBJECT_NAME;
	}
	public void setSUBJECT_NAME(String sUBJECT_NAME) {
		SUBJECT_NAME = sUBJECT_NAME;
	}
	
}