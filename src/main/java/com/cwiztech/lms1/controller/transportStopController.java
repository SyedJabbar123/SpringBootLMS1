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
import com.cwiztech.lms.model.TransportStop;
import com.cwiztech.lms.repository.transportStopRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/transportstop")
public class transportStopController {
	
	@Autowired
	private transportStopRepository transportstoprepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<TransportStop> get() {
		return transportstoprepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<TransportStop> getAll() {
		return transportstoprepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private TransportStop getOne(@PathVariable long id) {
		return transportstoprepository.findOne(id);
	}
	
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private TransportStop insert(@RequestBody TransportStop data) {
	    TransportStop transportstop = transportstoprepository.saveAndFlush(data);
	    return transportstop;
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
		JSONArray jsonStopList = new JSONArray(data);
		JSONArray jsonAPIResponse = new JSONArray();
				
		for (int i=0; i<jsonStopList.length(); i++) {
			jsonAPIResponse.put(insertupdateAll(jsonStopList.get(i).toString()));
		}
		return jsonAPIResponse.toString();
	}
	
	private String insertupdateAll(String data) throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		JSONObject jsonObject = new JSONObject(data);
		
		if (!jsonObject.has("transportstop_NAME") || jsonObject.isNull("transportstop_NAME"))
			return "transportstop_NAME is missing!";
		TransportStop stop = new TransportStop();
		
		if (jsonObject.has("transportstop_ID") && !jsonObject.isNull("transportstop_ID"))
			stop.setTRANSPORTSTOP_ID(jsonObject.getLong("transportstop_ID"));
		stop.setTRANSPORTSTOP_NAME(jsonObject.getString("transportstop_NAME"));
		
		if (jsonObject.has("location_ID") && !jsonObject.isNull("location_ID"))
			stop.setLOCATION_ID(jsonObject.getLong("location_ID"));
		// Updated to use getDouble() to match your table's Datatype
		if (jsonObject.has("transportstop_LATITUDE") && !jsonObject.isNull("transportstop_LATITUDE"))
			stop.setTRANSPORTSTOP_LATITUDE(jsonObject.getDouble("transportstop_LATITUDE"));
		if (jsonObject.has("transportstop_LONGITUDE") && !jsonObject.isNull("transportstop_LONGITUDE"))
			stop.setTRANSPORTSTOP_LONGITUDE(jsonObject.getDouble("transportstop_LONGITUDE"));
		stop.setISACTIVE(jsonObject.getString("isactive"));
		
		stop = transportstoprepository.saveAndFlush(stop);
		return mapper.writeValueAsString(stop);
	}
}



