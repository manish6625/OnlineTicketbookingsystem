package com.codegnan.Service;

import java.util.List;

import com.codegnan.Exception.BookingNotFoundException;
import com.codegnan.model.Booking;

public interface Bookingservice {

	public void add(Object obj);//create or save event objects
	public List<Booking> getAll();// show all events
	//search the booking by id
	public Booking  getById1(String id)throws BookingNotFoundException;
	//update the event through id
	public Booking update(Booking booking1)throws BookingNotFoundException;
	//delete the event using id
	public void delete(String id)throws BookingNotFoundException;
}
