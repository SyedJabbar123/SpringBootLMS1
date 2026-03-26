package com.cwiztech.lms.model;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLTRANSPORTROUTETRUCK") 
public class TransportRouteTruck {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "TRANSPORTROUTETRUCK_ID") 
    private Long TRANSPORTROUTETRUCK_ID;

    @Column(name = "TRANSPORTROUTETRUCK_DATE")
    private String TRANSPORTROUTETRUCK_DATE;

    @Column(name = "TRANSPORTROUTE_ID")
    private Long TRANSPORTROUTE_ID;

    @Column(name = "TRANSPORTTRUCK_ID")
    private Long TRANSPORTTRUCK_ID;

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

	public Long getTRANSPORTROUTETRUCK_ID() {
		return TRANSPORTROUTETRUCK_ID;
	}

	public void setTRANSPORTROUTETRUCK_ID(Long tRANSPORTROUTETRUCK_ID) {
		TRANSPORTROUTETRUCK_ID = tRANSPORTROUTETRUCK_ID;
	}

	public String getTRANSPORTROUTETRUCK_DATE() {
		return TRANSPORTROUTETRUCK_DATE;
	}

	public void setTRANSPORTROUTETRUCK_DATE(String tRANSPORTROUTETRUCK_DATE) {
		TRANSPORTROUTETRUCK_DATE = tRANSPORTROUTETRUCK_DATE;
	}

	public Long getTRANSPORTROUTE_ID() {
		return TRANSPORTROUTE_ID;
	}

	public void setTRANSPORTROUTE_ID(Long tRANSPORTROUTE_ID) {
		TRANSPORTROUTE_ID = tRANSPORTROUTE_ID;
	}

	public Long getTRANSPORTTRUCK_ID() {
		return TRANSPORTTRUCK_ID;
	}

	public void setTRANSPORTTRUCK_ID(Long tRANSPORTTRUCK_ID) {
		TRANSPORTTRUCK_ID = tRANSPORTTRUCK_ID;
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
