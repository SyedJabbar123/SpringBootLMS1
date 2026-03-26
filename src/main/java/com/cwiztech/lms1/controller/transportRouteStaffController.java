package com.cwiztech.lms1.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cwiztech.lms.model.TransportRouteStaff;
import com.cwiztech.lms.repository.transportRouteStaffRepository;

@RestController
@CrossOrigin
@RequestMapping("/transportroutestaff")
public class transportRouteStaffController {

    @Autowired
    private transportRouteStaffRepository transportRouteStaffRepository;

    @RequestMapping(method = RequestMethod.GET)
    public List<TransportRouteStaff> get() {
        return transportRouteStaffRepository.findAll();
    }

    @RequestMapping(value = "/all", method = RequestMethod.GET)
    public List<TransportRouteStaff> getAll() {
        return transportRouteStaffRepository.findAll();
    }
}
