package org.hartford.springbootdemo.controller;

import org.hartford.springbootdemo.model.Flight;
import org.hartford.springbootdemo.service.FlightService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Controller+Responsebody
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;
    public FlightController(FlightService flightService) {
        this.flightService = flightService;

    }

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight){
        return flightService.save(flight);
    }

    @DeleteMapping("/{id}")
    public boolean removeFlight(@PathVariable int id){
        return flightService.deleteById(id);
    }

    @GetMapping
    public List<Flight> getAllFLights(){
        return flightService.findAll();
    }

    @GetMapping("{id}")
    public Flight getFlightById(@PathVariable int id){
        return flightService.findById(id);
    }

    @GetMapping("/findBySourceDestDept/{source}/{destination}/{departureDate}")
    public List<Flight> getFlightBySourceDestinationDeparture(@PathVariable String source, @PathVariable String destination, @PathVariable String departureDate){
        return flightService.findBySourceAndDestinationAndDepartureDate(source,destination,departureDate);
    }

    @GetMapping("/sortBySource")
    public List<Flight> findFlightBySource(){
        return flightService.sortFlightBySource();
    }

    @GetMapping("/sortByDepartureDate")
    public List<Flight> findFlightByDepartureDate(){
        return flightService.sortFlightByDepartureDate();
    }

    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable int id, @RequestBody Flight flight){
        return flightService.updateFlight(id, flight);
    }

}
