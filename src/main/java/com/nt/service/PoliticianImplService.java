package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.Politician;
import com.nt.repository.IPoliticianRepository;

@Service
public class PoliticianImplService implements IPoliticianService {
	@Autowired
	private IPoliticianRepository iPoliticianRepo;

/*	@Override
	public String registerPolitician(Politician p) {
		Politician save = iPoliticianRepo.save(p);
		return" politician is saved!!"+save;
	}*/

	@Override
	public Iterable<Politician> showPoliticianBySorting(boolean asc, String... props) {
		//prepare the sort object
		Sort sort = Sort.by(asc? Sort.Direction.ASC:Sort.Direction.DESC,props);//missing Sort
		
		//Sort sort = Sort.by(Sort.Direction.ASC, "name"); 
		//use Repo
		Iterable<Politician> all = iPoliticianRepo.findAll(sort);

		return all;
	}

	@Override
	public Page<Politician> showPoliticianInfoPageno(int pageNo, int pageSize, boolean ascOrder, String prop) {
		//prepare the sort object
		Sort sort=Sort.by(ascOrder?Sort.Direction.ASC:Sort.Direction.DESC, prop);
		//prepare the pagable object
		PageRequest pagable=PageRequest.of(pageNo, pageSize);
		//use the repo
		Page<Politician>page=iPoliticianRepo.findAll(pagable);
		return page;
	}

	

}
