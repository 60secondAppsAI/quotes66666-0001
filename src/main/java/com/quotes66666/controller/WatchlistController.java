package com.quotes66666.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.quotes66666.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.quotes66666.domain.Watchlist;
import com.quotes66666.dto.WatchlistDTO;
import com.quotes66666.dto.WatchlistSearchDTO;
import com.quotes66666.dto.WatchlistPageDTO;
import com.quotes66666.service.WatchlistService;
import com.quotes66666.dto.common.RequestDTO;
import com.quotes66666.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/watchlist")
@RestController
public class WatchlistController {

	private final static Logger logger = LoggerFactory.getLogger(WatchlistController.class);

	@Autowired
	WatchlistService watchlistService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Watchlist> getAll() {

		List<Watchlist> watchlists = watchlistService.findAll();
		
		return watchlists;	
	}

	@GetMapping(value = "/{watchlistId}")
	@ResponseBody
	public WatchlistDTO getWatchlist(@PathVariable Integer watchlistId) {
		
		return (watchlistService.getWatchlistDTOById(watchlistId));
	}

 	@RequestMapping(value = "/addWatchlist", method = RequestMethod.POST)
	public ResponseEntity<?> addWatchlist(@RequestBody WatchlistDTO watchlistDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = watchlistService.addWatchlist(watchlistDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/watchlists")
	public ResponseEntity<WatchlistPageDTO> getWatchlists(WatchlistSearchDTO watchlistSearchDTO) {
 
		return watchlistService.getWatchlists(watchlistSearchDTO);
	}	

	@RequestMapping(value = "/updateWatchlist", method = RequestMethod.POST)
	public ResponseEntity<?> updateWatchlist(@RequestBody WatchlistDTO watchlistDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = watchlistService.updateWatchlist(watchlistDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
