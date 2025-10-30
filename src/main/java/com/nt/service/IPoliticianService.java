package com.nt.service;



import org.springframework.data.domain.Page;

import com.nt.entity.Politician;

public interface IPoliticianService {
	//public String registerPolitician(Politician p);
	public Iterable<Politician> showPoliticianBySorting(boolean asc,String...props); 
	public Page<Politician> showPoliticianInfoPageno(int pageNo,int pageSize,boolean ascOrder,String prop);
}
