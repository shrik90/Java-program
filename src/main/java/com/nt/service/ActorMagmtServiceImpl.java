package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.ActorEntity;
import com.nt.repository.IActorRepository;
import com.nt.vo.ActorVO;

@Service
public class ActorMagmtServiceImpl implements IActorMagmtService {
@Autowired
	private IActorRepository actorRepo;
	@Override
	public List<ActorVO> showAllActors() {
	List<ActorEntity>	listEnties= actorRepo.findAll();
		List<ActorVO> listVO= new ArrayList<>();
		listEnties.forEach(entity->{
		ActorVO vo= new ActorVO()	;
		BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
			
		});
		return listVO;
		
		
	}
	@Override
	public String registerActor(ActorVO vo) {
		// convert VO class object to entity class object
		ActorEntity entity = new ActorEntity();
		BeanUtils.copyProperties(vo, entity);
		//meta data property
		entity.setCreatedBy(System.getProperty("os.name"));
		//use repo
		int idVal=actorRepo.save(entity).getAid();
		return"Actor Object is Saved with Id val :: "+idVal;
	}
	@Override
	public ActorVO showActorById(int id) {
		//load the object 
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("Invalid Id"));
		// convert entity class obj to VO class object
		ActorVO vo = new ActorVO();
		
		BeanUtils.copyProperties(entity,vo);
		return vo;
	}
	@Override
	public String updateActor(ActorVO vo) {
		// load Actor obj data
	ActorEntity entity =actorRepo.findById(vo.getAid()).orElseThrow(()->new  ActorNotFoundException("invalid id") );
				
	// convert VO obj to entity object
     BeanUtils.copyProperties(vo, entity);
		// update the object
     actorRepo.save(entity);
     //return LVM
		return vo.getAid()+" Actor Details Are Updated";
	}
	@Override
	public String deleteActor(int id) {
		ActorEntity entity= actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("Invalid Actor Id"));
		
		actorRepo.delete(entity);	
				return id +" Actor is Deleted" ;
	}

}
