package com.cwiztech.lms1.controller;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.cwiztech.lms.model.TransportRouteStaff;
import com.cwiztech.lms.repository.transportRouteStaffRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/transportroutestaff")
public class transportRouteStaffController {
	
	@Autowired
	private transportRouteStaffRepository transportroutestaffrepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<TransportRouteStaff> get() {
		return transportroutestaffrepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<TransportRouteStaff> getAll() {
		return transportroutestaffrepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private TransportRouteStaff getOne(@PathVariable long id) {
		return transportroutestaffrepository.findOne(id);
	}
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private TransportRouteStaff insert(@RequestBody TransportRouteStaff data) {
	    TransportRouteStaff transportroutestaff = transportroutestaffrepository.saveAndFlush(data);
	    return transportroutestaff;
	}
	
	@RequestMapping(method = RequestMethod.POST)
	private String insert(@RequestBody String data) throws JsonProcessingException {
		return insertupdateAll(data);
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	private String update(@RequestBody String data) throws JsonProcessingException {
		return insertupdateAll(data);
	}
	@RequestMapping(method = RequestMethod.PUT)
	private String insertupdate(@RequestBody String data) throws JsonProcessingException {
		JSONArray jsonStaffList = new JSONArray(data);
		JSONArray jsonAPIResponse = new JSONArray();
				
		for (int i=0; i<jsonStaffList.length(); i++) {
			jsonAPIResponse.put(insertupdateAll(jsonStaffList.get(i).toString()));
		}
		return jsonAPIResponse.toString();
	}
	
	private String insertupdateAll(String data) throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		JSONObject jsonObject = new JSONObject(data);
		
		// Validation based on your table columns
		if (!jsonObject.has("transportroute_ID") || jsonObject.isNull("transportroute_ID"))
			return "transportroute_ID is missing!";
		if (!jsonObject.has("transportstaff_ID") || jsonObject.isNull("transportstaff_ID"))
			return "transportstaff_ID is missing!";
		TransportRouteStaff routestaff = new TransportRouteStaff();
		
		// If updating, include the ID to prevent duplicates
		if (jsonObject.has("transportroutestaff_ID") && !jsonObject.isNull("transportroutestaff_ID"))
			routestaff.setTRANSPORTROUTESTAFF_ID(jsonObject.getLong("transportroutestaff_ID"));
		routestaff.setTRANSPORTROUTESTAFF_DATE(jsonObject.getString("transportroutestaff_DATE"));
		routestaff.setTRANSPORTROUTE_ID(jsonObject.getLong("transportroute_ID"));
		routestaff.setTRANSPORTSTAFF_ID(jsonObject.getLong("transportstaff_ID"));
		routestaff.setISACTIVE(jsonObject.getString("isactive"));
		
		routestaff = transportroutestaffrepository.saveAndFlush(routestaff);
		return mapper.writeValueAsString(routestaff);
	}
}


