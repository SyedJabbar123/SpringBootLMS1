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
import com.cwiztech.lms.model.RouteStop;
import com.cwiztech.lms.repository.routeStopRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@CrossOrigin
@RequestMapping("/routestop")
public class routeStopController {
	
	@Autowired
	private routeStopRepository routestoprepository;
	
	@RequestMapping(method = RequestMethod.GET)
	private List<RouteStop> get() {
		return routestoprepository.findActive();
	}
	@RequestMapping(value = "/all", method = RequestMethod.GET)
	private List<RouteStop> getAll() {
		return routestoprepository.findAll();
	}
	@RequestMapping(value = "/{id}", method = RequestMethod.GET)
	private RouteStop getOne(@PathVariable long id) {
		return routestoprepository.findOne(id);
	}
	
	@RequestMapping(value = "/old", method = RequestMethod.POST)
	private RouteStop insert(@RequestBody RouteStop data) {
	    return routestoprepository.saveAndFlush(data);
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
		JSONArray jsonRouteStops = new JSONArray(data);
		JSONArray jsonAPIResponse = new JSONArray();
				
		for (int i=0; i<jsonRouteStops.length(); i++) {
			jsonAPIResponse.put(insertupdateAll(jsonRouteStops.get(i).toString()));
		}
		return jsonAPIResponse.toString();
	}
	
	private String insertupdateAll(String data) throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		JSONObject jsonRouteStop = new JSONObject(data);
		
		// Validation based on your table columns
		if (!jsonRouteStop.has("routestop_NAME") || jsonRouteStop.isNull("routestop_NAME"))
			return "routestop_NAME is missing!";
		if (!jsonRouteStop.has("transportroute_ID") || jsonRouteStop.isNull("transportroute_ID"))
			return "transportroute_ID is missing!";
		RouteStop routestop = new RouteStop();
		
		// Map JSON fields to RouteStop Model setters
		if (jsonRouteStop.has("routestop_ID") && !jsonRouteStop.isNull("routestop_ID"))
			routestop.setROUTESTOP_ID(jsonRouteStop.getLong("routestop_ID"));
		routestop.setROUTESTOP_NAME(jsonRouteStop.getString("routestop_NAME"));
		routestop.setTRANSPORTROUTE_ID(jsonRouteStop.getLong("transportroute_ID"));
		
		if (jsonRouteStop.has("location_ID") && !jsonRouteStop.isNull("location_ID"))
			routestop.setLOCATION_ID(jsonRouteStop.getLong("location_ID"));
		
		routestop.setISACTIVE(jsonRouteStop.getString("isactive"));
		
		routestop = routestoprepository.saveAndFlush(routestop);
		return mapper.writeValueAsString(routestop);
	}
}

