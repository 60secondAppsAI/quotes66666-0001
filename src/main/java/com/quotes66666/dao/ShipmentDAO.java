package com.quotes66666.dao;

import java.util.List;
import java.util.Date;

import com.quotes66666.dao.GenericDAO;
import com.quotes66666.domain.Shipment;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ShipmentDAO extends GenericDAO<Shipment, Integer> {
  
	List<Shipment> findAll();
	


}

