package com.mock.exam.service.impl;

import org.springframework.stereotype.Service;

import com.mock.exam.repository.MockTestLogsRepository;
import com.mock.exam.service.MockTestLogsService;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class MockTestLogsServiceImpl implements MockTestLogsService {

	private final MockTestLogsRepository mockTestLogsRepository;
	private final ObjectMapper objectMapper;
	
	
	

}