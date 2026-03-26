package com.cwiztech.lms.model;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLTRANSPORTSTOP")
public class TransportStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TRANSPORTSTOP_ID")
    private Long TRANSPORTSTOP_ID;

    @Column(name = "TRANSPORTSTOP_NAME")
    private String TRANSPORTSTOP_NAME;

    @Column(name = "LOCATION_ID")
    private Long LOCATION_ID;

    @Column(name = "TRANSPORTSTOP_LATITUDE")
    private Double TRANSPORTSTOP_LATITUDE;

    @Column(name = "TRANSPORTSTOP_LONGITUDE")
    private Double TRANSPORTSTOP_LONGITUDE;

    @Column(name = "ISACTIVE")
    private String ISACTIVE;

    @JsonIgnore
    @Column(name = "MODIFIED_BY")
    private Long MODIFIED_BY;

    @JsonIgnore
    @Column(name = "MODIFIED_WHEN")
    private String MODIFIED_WHEN;

    @JsonIgnore
    @Column(name = "MODIFIED_WORKSTATION")
    private String MODIFIED_WORKSTATION;
    
    public TransportStop() {}

	public Long getTRANSPORTSTOP_ID() {
		return TRANSPORTSTOP_ID;
	}

	public void setTRANSPORTSTOP_ID(Long tRANSPORTSTOP_ID) {
		TRANSPORTSTOP_ID = tRANSPORTSTOP_ID;
	}

	public String getTRANSPORTSTOP_NAME() {
		return TRANSPORTSTOP_NAME;
	}

	public void setTRANSPORTSTOP_NAME(String tRANSPORTSTOP_NAME) {
		TRANSPORTSTOP_NAME = tRANSPORTSTOP_NAME;
	}

	public Long getLOCATION_ID() {
		return LOCATION_ID;
	}

	public void setLOCATION_ID(Long lOCATION_ID) {
		LOCATION_ID = lOCATION_ID;
	}

	public Double getTRANSPORTSTOP_LATITUDE() {
		return TRANSPORTSTOP_LATITUDE;
	}

	public void setTRANSPORTSTOP_LATITUDE(Double tRANSPORTSTOP_LATITUDE) {
		TRANSPORTSTOP_LATITUDE = tRANSPORTSTOP_LATITUDE;
	}

	public Double getTRANSPORTSTOP_LONGITUDE() {
		return TRANSPORTSTOP_LONGITUDE;
	}

	public void setTRANSPORTSTOP_LONGITUDE(Double tRANSPORTSTOP_LONGITUDE) {
		TRANSPORTSTOP_LONGITUDE = tRANSPORTSTOP_LONGITUDE;
	}

	public String getISACTIVE() {
		return ISACTIVE;
	}

	public void setISACTIVE(String iSACTIVE) {
		ISACTIVE = iSACTIVE;
	}

	@JsonIgnore
	public Long getMODIFIED_BY() {
		return MODIFIED_BY;
	}

	public void setMODIFIED_BY(Long mODIFIED_BY) {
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
