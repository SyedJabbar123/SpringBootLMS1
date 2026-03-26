package com.cwiztech.lms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLROUTESTOP")
public class RouteStop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long ROUTESTOP_ID;
	
	@Column(name = "ROUTESTOP_NAME")
	private String ROUTESTOP_NAME;
	
	@Column(name = "TRANSPORTROUTE_ID" )
	private long TRANSPORTROUTE_ID;

	// NEW: To hold the rich JSON details of the Route
	@Transient
	private String TRANSPORTROUTE_DETAIL;
	
	@Column(name = "LOCATION_ID")
	private Long LOCATION_ID;

	// NEW: To hold the rich JSON details of the Location
	@Transient
	private String LOCATION_DETAIL;

	@Column(name = "ISACTIVE")
	private String ISACTIVE;
	
	@JsonIgnore
	@Column(name = "MODIFIED_BY")
	private long MODIFIED_BY;
	
	@JsonIgnore
	@Column(name = "MODIFIED_WHEN")
	private String MODIFIED_WHEN;

	@JsonIgnore
	@Column(name = "MODIFIED_WORKSTATION")
	private String MODIFIED_WORKSTATION;

	public long getROUTESTOP_ID() {
		return ROUTESTOP_ID;
	}

	public void setROUTESTOP_ID(long rOUTESTOP_ID) {
		ROUTESTOP_ID = rOUTESTOP_ID;
	}

	public String getROUTESTOP_NAME() {
		return ROUTESTOP_NAME;
	}

	public void setROUTESTOP_NAME(String rOUTESTOP_NAME) {
		ROUTESTOP_NAME = rOUTESTOP_NAME;
	}

	public long getTRANSPORTROUTE_ID() {
		return TRANSPORTROUTE_ID;
	}

	public void setTRANSPORTROUTE_ID(long tRANSPORTROUTE_ID) {
		TRANSPORTROUTE_ID = tRANSPORTROUTE_ID;
	}

	public String getTRANSPORTROUTE_DETAIL() {
		return TRANSPORTROUTE_DETAIL;
	}

	public void setTRANSPORTROUTE_DETAIL(String tRANSPORTROUTE_DETAIL) {
		TRANSPORTROUTE_DETAIL = tRANSPORTROUTE_DETAIL;
	}

	public Long getLOCATION_ID() {
		return LOCATION_ID;
	}

	public void setLOCATION_ID(Long lOCATION_ID) {
		LOCATION_ID = lOCATION_ID;
	}

	public String getLOCATION_DETAIL() {
		return LOCATION_DETAIL;
	}

	public void setLOCATION_DETAIL(String lOCATION_DETAIL) {
		LOCATION_DETAIL = lOCATION_DETAIL;
	}

	public String getISACTIVE() {
		return ISACTIVE;
	}

	public void setISACTIVE(String iSACTIVE) {
		ISACTIVE = iSACTIVE;
	}

	@JsonIgnore 
	public long getMODIFIED_BY() {
		return MODIFIED_BY;
	}

	public void setMODIFIED_BY(long mODIFIED_BY) {
		MODIFIED_BY = mODIFIED_BY;
	}

	@JsonIgnore 
	public String getMODIFIED_WHEN() {
		return MODIFIED_WHEN;
	}

	public void setMODIFIED_WHEN(String mODIFIED_WHEN) {
		MODIFIED_WHEN = mODIFIED_WHEN;
	}

	@JsonIgnore 
	public String getMODIFIED_WORKSTATION() {
		return MODIFIED_WORKSTATION;
	}

	public void setMODIFIED_WORKSTATION(String mODIFIED_WORKSTATION) {
		MODIFIED_WORKSTATION = mODIFIED_WORKSTATION;
	}
}