package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entity.RemedioEntity;

public interface IPersonaService {
	List<RemedioEntity> findAll();
	RemedioEntity findById(Long id);
	RemedioEntity save (RemedioEntity persona);
	void deleteById(Long id);
	
}
