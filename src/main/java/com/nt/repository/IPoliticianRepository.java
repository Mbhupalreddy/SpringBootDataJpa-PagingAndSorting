package com.nt.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nt.entity.Politician;

public interface IPoliticianRepository extends PagingAndSortingRepository<Politician, Integer> {

}
