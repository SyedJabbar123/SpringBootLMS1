package com.cwiztech.lms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "TBLTRANSPORTSTAFF")
public class TransportStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TRANSPORTSTAFF_ID")
    private Long TRANSPORTSTAFF_ID;

    @Column(name = "EMPLOYEE_ID")
    private Long EMPLOYEE_ID;

    @Column(name = "STAFFTYPE_ID")
    private Long STAFFTYPE_ID;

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


    public Long getTRANSPORTSTAFF_ID() {
        return TRANSPORTSTAFF_ID;
    }

    public void setTRANSPORTSTAFF_ID(Long tRANSPORTSTAFF_ID) {
        TRANSPORTSTAFF_ID = tRANSPORTSTAFF_ID;
    }

    public Long getEMPLOYEE_ID() {
        return EMPLOYEE_ID;
    }

    public void setEMPLOYEE_ID(Long eMPLOYEE_ID) {
        EMPLOYEE_ID = eMPLOYEE_ID;
    }

    public Long getSTAFFTYPE_ID() {
        return STAFFTYPE_ID;
    }

    public void setSTAFFTYPE_ID(Long sTAFFTYPE_ID) {
        STAFFTYPE_ID = sTAFFTYPE_ID;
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
