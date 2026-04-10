package com.example.demo.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.entity.RemedioEntity;
import com.example.demo.interfaces.IRemedioService;

@Service
public class RemedioServiceImpl implements IRemedioService {

    private final String BASE_URL = "http://localhost:6789/api/v1/entities/remedio";
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<RemedioEntity> findAll() {
        try {
            RemedioEntity[] remediosArray = restTemplate.getForObject(BASE_URL + "/", RemedioEntity[].class);
            if (remediosArray != null) {
                return Arrays.asList(remediosArray);
            }
            return Collections.emptyList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public RemedioEntity findById(Long id) {
        try {
            return restTemplate.getForObject(BASE_URL + "/" + id, RemedioEntity.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public RemedioEntity save(RemedioEntity remedio) {
        try {
            if (remedio.getId() != null && remedio.getId() > 0) {
                restTemplate.put(BASE_URL + "/" + remedio.getId(), remedio);
                return remedio;
            } else {
                return restTemplate.postForObject(BASE_URL + "/", remedio, RemedioEntity.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            restTemplate.delete(BASE_URL + "/" + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}