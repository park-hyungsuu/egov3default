package com.hyungsuu.sample.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hyungsuu.sample.dao.CommonDAO;
//import com.hyungsuu.sample.dao.CommonDAO;
import com.hyungsuu.sample.service.JwtService;
import com.hyungsuu.sample.service.UserService;
import com.hyungsuu.sample.vo.JwtTokenReqVo;
import com.hyungsuu.sample.vo.JwtTokenResVo;
import com.hyungsuu.sample.vo.RefreshTokenReqVo;
import com.hyungsuu.sample.vo.UserReqVo;
import com.hyungsuu.sample.vo.UserResVo;

import com.hyungsuu.common.exception.GlobalException;
import com.hyungsuu.common.util.JwtTokenUtil;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("jwtService")
public class JwtServiceImpl extends EgovAbstractServiceImpl implements JwtService {

	@Autowired
    private CommonDAO commonDAO;

	
//	@Value("${jwt.expTime}")
//	private int jwtExpTime;
	
	@Value("${jwt.expTime}")
	private int jwtExpTime;
	
	@Value("${jwt.secret.Key}")	
	private String secret;

//	private String jwtExpTime;
//	@Value("${jwt.expTime}")
//    public void setJwtExpTime(String jwtExpTime) {
//        this.jwtExpTime = jwtExpTime;
//    }
//	
	
	@Autowired
	private MessageSource messageSource;
	
	@Transactional
	public JwtTokenResVo generateJwtToken(JwtTokenReqVo jwtTokenReqVo) throws GlobalException, Exception  {
	
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		try {
			rtnMap = commonDAO.selectOne("User.selectUserAndPass", jwtTokenReqVo);
//	
		} catch (Exception e) { // MicroService 처리 중 기타 예외 발생 시
			log.info("GlobalException ==>" +"||"+e.getMessage() +"||"+e.toString() );
			throw e;
		}

		// 데이타가 없는 경우
		if (rtnMap == null) {
			throw new GlobalException("600", "aaaa");
		}
		JwtTokenResVo jwtTokenResVo = new JwtTokenResVo();
		String jwtToken = null;
//		Date date = new Date(System.currentTimeMillis());
		long date = System.currentTimeMillis();
	
			jwtToken = JwtTokenUtil.generateToken(jwtTokenReqVo.getUserId(), (String)rtnMap.get("userAuth"), jwtExpTime, date);

			jwtTokenResVo.setJwtToken(jwtToken);
	
		return jwtTokenResVo;

	}

	@Override
	public JwtTokenResVo getRefreshJwtToken(RefreshTokenReqVo refreshTokenReqVo) throws GlobalException, Exception {
		Map<String, Object> rtnMap = new HashMap<String, Object>();
		try {
			rtnMap = commonDAO.selectOne("User.selectUser", refreshTokenReqVo);
	
		} catch (Exception e) { // MicroService 처리 중 기타 예외 발생 시
			log.info("GlobalException ==>" +"||"+e.getMessage() +"||"+e.toString() );
			throw e;
		}

		// 데이타가 없는 경우
		if (rtnMap == null) {
			throw new GlobalException("600", "aaaa");
		}
		JwtTokenResVo jwtTokenResVo = new JwtTokenResVo();
		String jwtToken = null;
		
//		Date date = new Date(System.currentTimeMillis());
		long date = System.currentTimeMillis();
		jwtToken = JwtTokenUtil.generateToken(refreshTokenReqVo.getUserId(), (String)rtnMap.get("userAuth"), jwtExpTime, date);
		jwtTokenResVo.setJwtToken(jwtToken);

		return jwtTokenResVo;
	}
}
