package com.cwiztech.lms.model;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLTRANSPORTTRUCK")
public class TransportTruck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TRANSPORTTRUCK_ID")
    private Long TRANSPORTTRUCK_ID;

    @Column(name = "PRODUCTITEM_ID")
    private Long PRODUCTITEM_ID;

    @Column(name = "TRANSPORTTRUCK_NO")
    private String TRANSPORTTRUCK_NO;

    @Column(name = "TRUCKREGISTRATION_DATE")
    private String TRUCKREGISTRATION_DATE;

    @Column(name = "TRANSPORTTRUCK_LOADWEIGHT")
    private Double TRANSPORTTRUCK_LOADWEIGHT;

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

	public Long getTRANSPORTTRUCK_ID() {
		return TRANSPORTTRUCK_ID;
	}

	public void setTRANSPORTTRUCK_ID(Long tRANSPORTTRUCK_ID) {
		TRANSPORTTRUCK_ID = tRANSPORTTRUCK_ID;
	}

	public Long getPRODUCTITEM_ID() {
		return PRODUCTITEM_ID;
	}

	public void setPRODUCTITEM_ID(Long pRODUCTITEM_ID) {
		PRODUCTITEM_ID = pRODUCTITEM_ID;
	}

	public String getTRANSPORTTRUCK_NO() {
		return TRANSPORTTRUCK_NO;
	}

	public void setTRANSPORTTRUCK_NO(String tRANSPORTTRUCK_NO) {
		TRANSPORTTRUCK_NO = tRANSPORTTRUCK_NO;
	}

	public String getTRUCKREGISTRATION_DATE() {
		return TRUCKREGISTRATION_DATE;
	}

	public void setTRUCKREGISTRATION_DATE(String tRUCKREGISTRATION_DATE) {
		TRUCKREGISTRATION_DATE = tRUCKREGISTRATION_DATE;
	}

	public Double getTRANSPORTTRUCK_LOADWEIGHT() {
		return TRANSPORTTRUCK_LOADWEIGHT;
	}

	public void setTRANSPORTTRUCK_LOADWEIGHT(Double tRANSPORTTRUCK_LATITUDE) {
		TRANSPORTTRUCK_LOADWEIGHT = tRANSPORTTRUCK_LATITUDE;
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
