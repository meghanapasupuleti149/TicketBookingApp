package com.cat.service;

import java.util.List;

import com.cat.model.Tourist;

public interface ITouristMngmt 
{
	public String registerTourist(Tourist tourist);
	
	public  List<Tourist> fetchAllTourists();
	
	public Tourist fetchInfoById(Integer id);
	
	public String updateTouristByDetails(Tourist tourist);
	
	public String updateTouristById(Integer id,Double budgetHike);
	
	public String deleteTouristById(Integer id);
}
