package com.travel.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.travel.repositry.TravelRepository;
import com.travel.sbean.Travel;

@Service
public class TravelService implements ITravelService {

	@Autowired
	TravelRepository travelRepository;

	@Override
	public String addTravel(Travel travel) {
		Travel t1 = travelRepository.save(travel);
		long tId = t1.getId();
		return "Travler id : " + tId + "Added Succesfully";
	}

	@Override
	public Iterable<Travel> getAllTravels() {
		return travelRepository.findAll();
	}

	@Override
	public Optional<Travel> findTravelById(Long id) {
		return travelRepository.findById(id);
	}

	@Override
	public boolean existsById(Long id) {
		return travelRepository.existsById(id);

	}

	@Override
	public long count() {
		return travelRepository.count();
	}

	@Override
	public void delete(Travel travel) {
		travelRepository.delete(travel);
		System.out.println(travel.getId() + "Deletd Successfully");
	}

	@Override
	public void deleteAll() {
		travelRepository.deleteAll();
		System.out.println("Deleted all Travelers Successfully");
	}

}
