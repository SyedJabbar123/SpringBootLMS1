package com.cwiztech.lms.model;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLTRANSPORTROUTESTAFF")
public class TransportRouteStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long TRANSPORTROUTESTAFF_ID;

    @Column(name = "TRANSPORTROUTESTAFF_DATE")
    private String TRANSPORTROUTESTAFF_DATE;

    @Column(name = "TRANSPORTROUTE_ID")
    private Long TRANSPORTROUTE_ID;

    @Column(name = "TRANSPORTSTAFF_ID")
    private Long TRANSPORTSTAFF_ID;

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

	public Long getTRANSPORTROUTESTAFF_ID() {
		return TRANSPORTROUTESTAFF_ID;
	}

	public void setTRANSPORTROUTESTAFF_ID(Long tRANSPORTROUTESTAFF_ID) {
		TRANSPORTROUTESTAFF_ID = tRANSPORTROUTESTAFF_ID;
	}

	public String getTRANSPORTROUTESTAFF_DATE() {
		return TRANSPORTROUTESTAFF_DATE;
	}

	public void setTRANSPORTROUTESTAFF_DATE(String tRANSPORTROUTESTAFF_DATE) {
		TRANSPORTROUTESTAFF_DATE = tRANSPORTROUTESTAFF_DATE;
	}

	public Long getTRANSPORTROUTE_ID() {
		return TRANSPORTROUTE_ID;
	}

	public void setTRANSPORTROUTE_ID(Long tRANSPORTROUTE_ID) {
		TRANSPORTROUTE_ID = tRANSPORTROUTE_ID;
	}

	public Long getTRANSPORTSTAFF_ID() {
		return TRANSPORTSTAFF_ID;
	}

	public void setTRANSPORTSTAFF_ID(Long tRANSPORTSTAFF_ID) {
		TRANSPORTSTAFF_ID = tRANSPORTSTAFF_ID;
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
