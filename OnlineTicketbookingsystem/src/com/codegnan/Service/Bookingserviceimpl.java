package com.codegnan.Service;

import java.util.List;

import com.codegnan.Exception.BookingNotFoundException;
import com.codegnan.dao.BookingDao;
import com.codegnan.dao.BookingDaoImpl;
import com.codegnan.model.Booking;

public class Bookingserviceimpl implements Bookingservice {
BookingDao emp=new BookingDaoImpl();
	@Override
	public void add(Object obj) {
		emp.save(obj);
		
	}

	@Override
	public List<Booking> getAll() {
		return emp.findAll();
	}

	@Override
	public Booking getById1(String id) throws BookingNotFoundException {

		return emp.findById1(id);
		
	}

	@Override
	public Booking update(Booking booking1) throws BookingNotFoundException {
		//String a=emp.modifyrecord(id);
		return emp.modifyrecord(booking1);
		//System.out.println(emp.modifyrecord(id));
		//return null;
	}

	@Override
	public void delete(String id) throws BookingNotFoundException {
		emp.removerecord(id);
	}

}
