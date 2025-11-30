package com.codegnan.controller;

import java.util.List;

import com.codegnan.Exception.BookingNotFoundException;
import com.codegnan.Service.Bookingservice;
import com.codegnan.Service.Bookingserviceimpl;
import com.codegnan.model.Booking;

public class Bookingcontroller {

	public static void main(String[] args) {
		Bookingservice book=new Bookingserviceimpl();
		book.add(new Booking("A25","Manish Reddy","Hyderabad","23rd Nov 8.30 a.m"));
		book.add(new Booking("B18","Vivek","chennai","24th Nov 7.30pm "));
		book.add(new Booking("C15","sai charan","Banglore ","25th Nov 10 p.m"));
		System.out.println("Booking added successfully");
		
		System.out.println("All ids");
		System.out.println("---------------------------------");
		List<Booking>book1=book.getAll();
		for(Booking emp:book1) {
			System.out.println(emp);
		}
		
		//get employee by id 2
		System.out.println("---------------------------------");

		System.out.println("Fetching Employee with ID:B18");

		try {
			Booking fetchemployee=book.getById1("B18");
			System.out.println(fetchemployee);
		} catch (BookingNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("---------------------------------");

		//update the employee with id 3
		System.out.println("update the employee with id C15");

		try {
			Booking updated=book.update(new Booking("C15","sai prasad","kerala","26th Nov 5.00 a.m"));
			System.out.println(updated);
		} catch (BookingNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("---------------------------------");

		System.out.println("delete the bookings with id C15");


		try {
			book.delete("C15");
			System.out.println("deleted successfully");
			System.out.println("---------------------------------");

		} catch (BookingNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("After all mofication booking list");
		//System.out.println("---------------------------------");
		List<Booking>booking=book.getAll();
		for(Booking emp:booking) {
			System.out.println(emp);
		}
		
	}

}
