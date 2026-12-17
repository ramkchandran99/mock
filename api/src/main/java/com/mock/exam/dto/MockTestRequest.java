package com.mock.exam.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MockTestRequest {

	private long id;

	private long userId;

	private long examId;

	private int timeUtilizedInSec;

}