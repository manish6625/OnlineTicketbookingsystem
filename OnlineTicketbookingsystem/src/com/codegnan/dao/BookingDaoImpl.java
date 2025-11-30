package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.Exception.BookingNotFoundException;
import com.codegnan.model.Booking;

public class BookingDaoImpl implements BookingDao {
	List<Booking> booking = new ArrayList<>();

	@Override
	public void save(Object obj) {
		booking.add((Booking) obj);
		System.out.println(booking);
	}

	@Override
	public List<Booking> findAll() {
		return booking;

	}

	@Override
	public Booking findById1(String id) throws BookingNotFoundException {
		for (Booking e : booking) {
			if (e.getEventid() == id) {
				return e;
			}
		}
		throw new BookingNotFoundException("Event with Id : "+id + "Not Found");

	}

	@Override
	public Booking modifyrecord(Booking booking1) throws BookingNotFoundException {
		for (int i = 0; i < booking.size(); i++) {
			if (booking.get(i).getEventid() == ((Booking) booking1).getEventid()) {
				booking.set(i, (Booking) booking1);
				// System.out.println(booking1);
				return booking1;
			}
		}
		throw new BookingNotFoundException("Booking with Id:" +booking1.getEventid()+
				"Not Found cannot update");

	}

	@Override
	public void removerecord(String id) throws BookingNotFoundException {
		boolean found = false;
		for (int i = 0; i < booking.size(); i++) {
			if (booking.get(i).getEventid() == id) {
				booking.remove(i);
				found = true;
				break;
			}
		}
		if (!found) {
			throw new BookingNotFoundException("Employee with id"
					+id+ "not found cannot update");
		}
		

	}

}
