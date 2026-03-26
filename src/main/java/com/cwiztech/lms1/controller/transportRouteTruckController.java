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
import com.cwiztech.lms.model.TransportRouteTruck;
import com.cwiztech.lms.repository.transportRouteTruckRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/transportroutetruck")
public class transportRouteTruckController {
	
	@Autowired
	private transportRouteTruckRepository transportroutetruckrepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<TransportRouteTruck> get() {
		return transportroutetruckrepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<TransportRouteTruck> getAll() {
		return transportroutetruckrepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private TransportRouteTruck getOne(@PathVariable long id) {
		return transportroutetruckrepository.findOne(id);
	}
	
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private TransportRouteTruck insert(@RequestBody TransportRouteTruck data) {
	    TransportRouteTruck transportroutetruck = transportroutetruckrepository.saveAndFlush(data);
	    return transportroutetruck;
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
		
		// Validation based on your table columns
		if (!jsonObject.has("transportroute_ID") || jsonObject.isNull("transportroute_ID"))
			return "transportroute_ID is missing!";
		if (!jsonObject.has("transporttruck_ID") || jsonObject.isNull("transporttruck_ID"))
			return "transporttruck_ID is missing!";
		TransportRouteTruck routetruck = new TransportRouteTruck();
		
		// Map JSON fields to Model
		if (jsonObject.has("transportroutetruck_ID") && !jsonObject.isNull("transportroutetruck_ID"))
			routetruck.setTRANSPORTROUTETRUCK_ID(jsonObject.getLong("transportroutetruck_ID"));
		routetruck.setTRANSPORTROUTETRUCK_DATE(jsonObject.getString("transportroutetruck_DATE"));
		routetruck.setTRANSPORTROUTE_ID(jsonObject.getLong("transportroute_ID"));
		routetruck.setTRANSPORTTRUCK_ID(jsonObject.getLong("transporttruck_ID"));
		routetruck.setISACTIVE(jsonObject.getString("isactive"));
		
		routetruck = transportroutetruckrepository.saveAndFlush(routetruck);
		return mapper.writeValueAsString(routetruck);
	}
}
