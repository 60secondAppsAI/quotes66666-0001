package com.quotes66666.dao;

import java.util.List;
import java.util.Date;

import com.quotes66666.dao.GenericDAO;
import com.quotes66666.domain.Listing;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ListingDAO extends GenericDAO<Listing, Integer> {
  
	List<Listing> findAll();
	


}

