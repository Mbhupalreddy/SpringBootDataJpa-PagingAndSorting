package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.nt.entity.Politician;
import com.nt.service.PoliticianImplService;

@Component
public class PagingAndSortingRunners implements CommandLineRunner {

@Autowired	
private PoliticianImplService politicianService;

    
	@Override
	public void run(String... args) throws Exception {
		/*try(Scanner sc=new Scanner(System.in)) {
			
			
			System.out.println("Enter Politian name");
			String name = sc.nextLine();
			System.out.println("Enter Politian address");
			String address = sc.nextLine();
			System.out.println("Enter Politian cosistency");
			String cosistency = sc.nextLine();
			System.out.println("Enter Politian age");
			Integer age= sc.nextInt();
			
			Politician poli=new Politician(); 
			poli.setPname(name);
			poli.setPaddrs(address);
			poli.setPConstitency(cosistency);
			poli.setPage(age);
			
			String registerPolitician = politicianService.registerPolitician(poli);
			System.out.println(registerPolitician);
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		
		
		
		politicianService.showPoliticianBySorting(true, "Pname").forEach(System.out::println);
		System.out.println("-------------------------");
		politicianService.showPoliticianBySorting(false, "page").forEach(System.out::println);
		
		
		try {
			Page<Politician> pg = politicianService.showPoliticianInfoPageno(1, 5, false, "page");
			System.out.println("page number"+pg.getNumber());
			System.out.println("page size"+pg.getSize());
			System.out.println("page count"+pg.getTotalPages());
			System.out.println("page elements count"+pg.getNumberOfElements());
			System.out.println("is it last page"+pg.isLast());
			System.out.println("is it first page"+pg.isFirst());
			
			
			if (!pg.isEmpty()) {
				List<Politician> list = pg.getContent();
				list.forEach(System.out::println);
				
			}else {
				System.out.println("page not found!!");
			}
			
		}catch(Exception e) {
			
		}
	}

}
