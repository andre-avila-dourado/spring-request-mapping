package br.com.airsistemasweb.spring;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/airsistemasweb")
public class UserController {

  private String response;
	@RequestMapping(value = "/{institute}/{idRepository}",  headers = {"Accept=application/json","Content-Type=application/json"}, method = RequestMethod.GET, produces = "application/json;charset=utf-8")
	public String getUser(
			@PathVariable("institute") String institute,
			@PathVariable("idRepository") String idRepository,
			@RequestParam(value = "param", required = true) String param){
		
		return response = (idRepository + " - " + institute + " - " + param);
	}

	@RequestMapping(
			value = "/{institute}/{idRepository}",  
			headers = {"Accept=application/json","Content-Type=application/json"}, 
			method = RequestMethod.POST,
			consumes = "application/json", 
			produces = "application/json")
	public String getUser(
			@RequestBody String payload) throws Exception{
		
		JSONObject request = new JSONObject(payload.toString());
		String institute = request.getJSONObject("data").get("institute").toString();
		String idRepository = request.getJSONObject("data").get("idRepository").toString();
		
		String responseJ = (institute + " - " + idRepository);
		JSONObject responseJson = new JSONObject(response.toString());
		return responseJson;
		return payload;

	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
