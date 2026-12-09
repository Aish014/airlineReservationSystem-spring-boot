package com.demo.service;

import java.util.ArrayList;
import java.util.List;

import com.demo.model.SourceDest;
import com.demo.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Flight;

@Service
public class FlightServiceImpl implements FlightService{
	
	@Autowired
	public FlightRepository fr;
	
	@Autowired
	public SourceDestService sds;

	@Override
	public String addFlight(Flight f) {
		String ack="";
		if(fr.existsById(f.getFlightId())) {
			ack+="Flight id exists";
		}
		else {
			fr.save(f);
			SourceDest sd = new SourceDest();
			sd.setSource(f.getSource());
			sd.setDest(f.getDest());
			String a = sds.addSourceDest(sd);
			ack+="Flight added   ";
			ack+=a;
		}
		
		return ack;
	}

	@Override
	public List<Flight> flightList(String source, String dest) {
		List<Flight> l = fr.findAll();
		List<Flight> list = new ArrayList<Flight>();
		for(Flight f : l) {
			if(f.getSource().equalsIgnoreCase(source)  &&  f.getDest().equalsIgnoreCase(dest) && f.getStatus().equalsIgnoreCase("running")) {
				list.add(f);
			}
		}
		
		return list;
	}

	@Override
	public Flight flightById(int id) {
		if(fr.existsById(id)) {
			Flight f = fr.getById(id);
			return f;
		}
		else {
			return null;
		}
	}

	@Override
	public List<Flight> allFlight() {
		List<Flight> flight = fr.findAll();
		return flight;
	}

	@Override
	public String Update(Flight f) {
		fr.save(f);
		return "Updated";
	}

	@Override
	public List<Flight> delayedFlight() {
		List<Flight> l = fr.findAll();
		
		return l;
	}

	@Override
	public List<String> sourceDestById(int id) {
		Flight f = fr.getById(id);
		List<String> l = new ArrayList<>();
		l.add(f.getSource());
		l.add(f.getDest());
		return l;
		
	}


	

}
