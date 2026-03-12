package com.drivebnb2222.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.drivebnb2222.domain.PropertyRule;
import com.drivebnb2222.dto.PropertyRuleDTO;
import com.drivebnb2222.dto.PropertyRuleSearchDTO;
import com.drivebnb2222.dto.PropertyRulePageDTO;
import com.drivebnb2222.dto.PropertyRuleConvertCriteriaDTO;
import com.drivebnb2222.service.GenericService;
import com.drivebnb2222.dto.common.RequestDTO;
import com.drivebnb2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyRuleService extends GenericService<PropertyRule, Integer> {

	List<PropertyRule> findAll();

	ResultDTO addPropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

    Page<PropertyRule> getAllPropertyRules(Pageable pageable);

    Page<PropertyRule> getAllPropertyRules(Specification<PropertyRule> spec, Pageable pageable);

	ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO);
	
	List<PropertyRuleDTO> convertPropertyRulesToPropertyRuleDTOs(List<PropertyRule> propertyRules, PropertyRuleConvertCriteriaDTO convertCriteria);

	PropertyRuleDTO getPropertyRuleDTOById(Integer propertyRuleId);



	
}
