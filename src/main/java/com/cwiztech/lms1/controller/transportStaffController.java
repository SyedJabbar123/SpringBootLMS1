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
import com.cwiztech.lms.model.TransportStaff;
import com.cwiztech.lms.repository.transportStaffRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/transportstaff")
public class transportStaffController {
	
	@Autowired
	private transportStaffRepository transportstaffrepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<TransportStaff> get() {
		return transportstaffrepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<TransportStaff> getAll() {
		return transportstaffrepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private TransportStaff getOne(@PathVariable long id) {
		return transportstaffrepository.findOne(id);
	}
	
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private TransportStaff insert(@RequestBody TransportStaff data) {
	    TransportStaff transportstaff = transportstaffrepository.saveAndFlush(data);
	    return transportstaff;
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
		if (!jsonObject.has("employee_ID") || jsonObject.isNull("employee_ID"))
			return "employee_ID is missing!";
		if (!jsonObject.has("stafftype_ID") || jsonObject.isNull("stafftype_ID"))
			return "stafftype_ID is missing!";
		TransportStaff staff = new TransportStaff();
		
		// Handle primary key for updates
		if (jsonObject.has("transportstaff_ID") && !jsonObject.isNull("transportstaff_ID"))
			staff.setTRANSPORTSTAFF_ID(jsonObject.getLong("transportstaff_ID"));
		staff.setEMPLOYEE_ID(jsonObject.getLong("employee_ID"));
		staff.setSTAFFTYPE_ID(jsonObject.getLong("stafftype_ID"));
		staff.setISACTIVE(jsonObject.getString("isactive"));
		
		staff = transportstaffrepository.saveAndFlush(staff);
		return mapper.writeValueAsString(staff);
	}
}







