package org.hartford.springbootdemo.dao;

import org.hartford.springbootdemo.model.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@Component
public class FlightDaoImpl implements FlightDao{

    private List<Flight> flights = new ArrayList<>();

    @Override
    public Flight save(Flight flight) {
        flights.add(flight);
        return flight;
    }

    @Override
    public boolean deleteById(int id) {
        Iterator<Flight> it = flights.iterator();
        while(it.hasNext()){
            Flight f = it.next();
            if(f.getFlightId() == id){
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Flight> findAll() {
        return new ArrayList<>(flights);
    }

    @Override
    public Flight findById(int id) {
        for(Flight f : flights){
            if(f.getFlightId() == id){
                return f;
            }
        }
        return null;
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        for(Flight f:flights){
            if(f.getSource().equals(source) && f.getDestination().equals(destination) && f.getDepartureDate().equals(departureDate)){
                return flights;
            }
        }
        return null;
    }

    @Override
    public List<Flight> sortFlightBySource() {
        Collections.sort(flights,(f1,f2)->f1.getSource().compareTo(f2.getSource()));
//       flights.forEach(System.out::println);
       return flights;
    }

    @Override
    public List<Flight> sortFlightByDepartureDate() {
        Collections.sort(flights,(f1,f2)->f1.getDepartureDate().compareTo(f2.getDepartureDate()));
        return flights;
    }

    @Override
    public Flight updateFlight(int id, Flight flight) {
        for(int i = 0; i < flights.size(); i++){
            if(flights.get(i).getFlightId() == id){
                flights.set(i, flight);
                return flight;
            }
        }
        return null;
    }
}
