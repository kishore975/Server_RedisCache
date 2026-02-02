package com.practice.redisCacheServer.controller;

import java.util.Collection;
import java.util.Map;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.practice.redisCacheServer.model.Country;

@RestController
public class RedisController {
	
	private HashOperations<String, String, Country> hashOperations=null;

	public RedisController(RedisTemplate<String, Country> rt) {
		super();
		this.hashOperations = rt.opsForHash();
	}
	
	@PostMapping("/addCountry")
	public String addCountry(@RequestBody Country country) {
		hashOperations.put("CountrieS", String.valueOf(country.getCId()), country);
		return "Country Added.";
	}

	@GetMapping("/getCountries")
	public Collection<Country> getCountries() {
		Map<String, Country> countriesEntries= hashOperations.entries("CountrieS");
		Collection<Country> vals=countriesEntries.values();
		return vals;
	}

}
