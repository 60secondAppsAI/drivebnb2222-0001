package com.drivebnb2222.dao;

import java.util.List;
import java.util.Date;

import com.drivebnb2222.dao.GenericDAO;
import com.drivebnb2222.domain.TravelCredit;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface TravelCreditDAO extends GenericDAO<TravelCredit, Integer> {
  
	List<TravelCredit> findAll();
	


}

