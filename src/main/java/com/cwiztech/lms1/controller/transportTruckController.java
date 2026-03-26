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
import com.cwiztech.lms.model.TransportTruck;
import com.cwiztech.lms.repository.transportTruckRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/transporttruck")
public class transportTruckController {
	
	@Autowired
	private transportTruckRepository transporttruckrepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<TransportTruck> get() {
		return transporttruckrepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<TransportTruck> getAll() {
		return transporttruckrepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private TransportTruck getOne(@PathVariable long id) {
		return transporttruckrepository.findOne(id);
	}
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private TransportTruck insert(@RequestBody TransportTruck data) {
	    TransportTruck transporttruck = transporttruckrepository.saveAndFlush(data);
	    return transporttruck;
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
		JSONArray jsonTruckList = new JSONArray(data);
		JSONArray jsonAPIResponse = new JSONArray();
				
		for (int i=0; i<jsonTruckList.length(); i++) {
			jsonAPIResponse.put(insertupdateAll(jsonTruckList.get(i).toString()));
		}
		return jsonAPIResponse.toString();
	}
	
	private String insertupdateAll(String data) throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		JSONObject jsonObject = new JSONObject(data);
		
		// Validation for required fields based on table
		if (!jsonObject.has("transporttruck_NO") || jsonObject.isNull("transporttruck_NO"))
			return "transporttruck_NO is missing!";
		TransportTruck truck = new TransportTruck();
		
		// Handle ID for updates
		if (jsonObject.has("transporttruck_ID") && !jsonObject.isNull("transporttruck_ID"))
			truck.setTRANSPORTTRUCK_ID(jsonObject.getLong("transporttruck_ID"));
		truck.setPRODUCTITEM_ID(jsonObject.getLong("productitem_ID"));
		truck.setTRANSPORTTRUCK_NO(jsonObject.getString("transporttruck_NO"));
		truck.setTRUCKREGISTRATION_DATE(jsonObject.getString("truckregistration_DATE"));
		
		// Mapping Load Weight (usually numeric)
		if (jsonObject.has("transporttruck_LOADWEIGHT") && !jsonObject.isNull("transporttruck_LOADWEIGHT"))
			truck.setTRANSPORTTRUCK_LOADWEIGHT(jsonObject.getDouble("transporttruck_LOADWEIGHT"));
		truck.setISACTIVE(jsonObject.getString("isactive"));
		
		truck = transporttruckrepository.saveAndFlush(truck);
		return mapper.writeValueAsString(truck);
	}
}








