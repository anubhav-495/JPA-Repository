package com.travel.repositry;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.travel.sbean.Travel;
@Repository
public interface TravelRepository extends CrudRepository<Travel, Long> {

}
