package com.codegnan.dao;

import java.util.List;

import com.codegnan.Exception.BookingNotFoundException;
import com.codegnan.model.Booking;


public interface BookingDao {
	public void save(Object obj);//create or save event objects
	public List<Booking> findAll();// show all events
	//search the booking by id
	public Booking  findById1(String id)throws BookingNotFoundException;
	//update the event through id
	public Booking modifyrecord(Booking booking1)throws BookingNotFoundException;
	//delete the event using id
	public void removerecord(String id)throws BookingNotFoundException;
	
}
