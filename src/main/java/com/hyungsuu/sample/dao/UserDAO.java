package com.hyungsuu.sample.dao;

import java.util.HashMap;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


@Repository
public class UserDAO {

	@Autowired
	private SqlSessionTemplate sqlSession;
	
	public HashMap<String, Object> selectSample() {
			return sqlSession.selectOne("Common.selectCommon");
	}
	
}