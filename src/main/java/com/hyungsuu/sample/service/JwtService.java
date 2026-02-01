package com.hyungsuu.sample.service;



import com.hyungsuu.common.exception.GlobalException;
import com.hyungsuu.sample.vo.JwtTokenReqVo;
import com.hyungsuu.sample.vo.JwtTokenResVo;
import com.hyungsuu.sample.vo.RefreshTokenReqVo;





public interface JwtService {


	JwtTokenResVo generateJwtToken(JwtTokenReqVo jwtTokenReqVo) throws GlobalException, Exception;

	JwtTokenResVo getRefreshJwtToken(RefreshTokenReqVo refreshTokenReqVo) throws GlobalException, Exception;
	
	
}
