package com.check.service;

import org.springframework.stereotype.Service;

@Service
public class AddService {
	
	public int add(int i,int j)
	{
		int res=i+j;
		return res;
	}
}
