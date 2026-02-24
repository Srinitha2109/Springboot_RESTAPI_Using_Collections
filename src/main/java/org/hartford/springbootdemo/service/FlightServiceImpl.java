package org.hartford.springbootdemo.service;

import org.hartford.springbootdemo.dao.FlightDao;
import org.hartford.springbootdemo.dao.FlightDaoImpl;
import org.hartford.springbootdemo.model.Flight;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class FlightServiceImpl implements FlightService{
    FlightDao flightDao = new FlightDaoImpl();

    @Override
    public Flight save(Flight flight) {
        if(flight == null || flight.getSource() == null || flight.getSource().isEmpty() ||
                flight.getDestination() == null || flight.getDestination().isEmpty() ||
                flight.getDepartureDate() == null || flight.getDepartureDate().isEmpty()){
            return null;
        }
        return flightDao.save(flight);
    }

    @Override
    public boolean deleteById(int id) {
        if(id <= 0){
            return false;
        }
        return flightDao.deleteById(id);
    }

    @Override
    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    @Override
    public Flight findById(int id) {
        if(id <= 0){
            return null;
        }
        return flightDao.findById(id);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        if(source == null || source.isEmpty() ||
                destination == null || destination.isEmpty() ||
                departureDate == null || departureDate.isEmpty()){
            return null;
        }
        return flightDao.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }

    @Override
    public List<Flight> sortFlightBySource() {
        return flightDao.sortFlightBySource();
    }

    @Override
    public List<Flight> sortFlightByDepartureDate() {
        return flightDao.sortFlightByDepartureDate();
    }

    @Override
    public Flight updateFlight(int id, Flight flight) {
        if(id <= 0 || flight == null){
            return null;
        }
        return flightDao.updateFlight(id, flight);
    }
}
