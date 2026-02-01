package com.hyungsuu.sample.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hyungsuu.common.exception.GlobalException;
import com.hyungsuu.common.util.CommonUtil;
import com.hyungsuu.common.util.JwtTokenUtil;
import com.hyungsuu.sample.service.JwtService;
import com.hyungsuu.sample.vo.JwtTokenReqVo;
import com.hyungsuu.sample.vo.JwtTokenResVo;
import com.hyungsuu.sample.vo.RefreshTokenReqVo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.ResponseHeader;

//import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value="/api")
public class JwtController {

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private JwtService jwtService;
	
	@Value("${jwt.expTime}")
	private int jwtExpTime;
	
	@Value("${jwt.secret.Key}")	
	private String secret;
    /**
     * @param JwtTokenReqVo
     * @param model
     * @return JwtTokenResVo
     * @throws Exception
     */

//	@ApiOperation(nickname="getJwtToken", value = "JWT 토근 조회", notes="API를 사용하기 위해 JWT 토근 조회")
    // Resquest 헤더에 값 세팅할때
//	@ApiImplicitParams({
//	@ApiImplicitParam(name="apiKeyHashcd", value="API Key Hash한 코드", required= true, dataType="string", paramType ="header"),
//	})
    // Response 헤더 값 세팅할때
//	@ApiResponses(
//			value = {
//					@ApiResponse(code = 200, message ="OK", responseContainer = "List",
//							responseHeaders = {
//									@ResponseHeader(name="apiTrnsmisNo", description="API 전문번호", response = String.class)
//					})
//			})
	
   @RequestMapping(value="/token/getJwtToken", method=RequestMethod.POST, consumes = "application/json;charset=UTF-8", produces="application/json;charset=UTF-8")
    public ResponseEntity<JwtTokenResVo> getJwtToken(@Valid @RequestBody JwtTokenReqVo jwtTokenReqVo, BindingResult bindingResult, HttpServletRequest request, HttpServletResponse response) throws GlobalException {

		try {
			log.info("getJwtToken. Start()" );
			log.info("getJwtToken. bindingResult  ==>" +  bindingResult.getErrorCount());
				CommonUtil.checkBindingResult(bindingResult);  // Request VO binding 결과 처리

			JwtTokenResVo jwtTokenResVo= jwtService.generateJwtToken(jwtTokenReqVo);

			jwtTokenResVo.setSuccess();
			return new ResponseEntity<JwtTokenResVo>(jwtTokenResVo, HttpStatus.OK);
		} catch (GlobalException ge) { // MicroService 처리 중 사용자 정의 에러 발생 시
			if(ge.getMessage() == null || ge.getMessage().equals("")) {
				ge.setMessage("fail");
			}
			throw ge;
		} catch (Exception e) { // MicroService 처리 중 기타 예외 발생 시
			e.printStackTrace();
			throw new GlobalException("600", "fail");
		} finally {
				log.info("getJwtToken. End() " );
		}
    }

	
   @RequestMapping(value="/token/getRefreshToken", method=RequestMethod.POST, consumes = "application/json;charset=UTF-8", produces="application/json;charset=UTF-8")
    public ResponseEntity<JwtTokenResVo> getRefreshJwtToken(@Valid @RequestBody RefreshTokenReqVo refreshTokenReqVo, BindingResult bindingResult, HttpServletRequest request, HttpServletResponse response) throws GlobalException {

		try {
			log.info("getRefreshToken. Start()" );
			
			log.info("getRefreshJwtToken. bindingResult  ==>" +  bindingResult.getErrorCount());
		
			CommonUtil.checkBindingResult(bindingResult);  // Request VO binding 결과 처리
		
			JwtTokenResVo jwtTokenResVo= jwtService.getRefreshJwtToken(refreshTokenReqVo);

			jwtTokenResVo.setSuccess();
			
			return new ResponseEntity<JwtTokenResVo>(jwtTokenResVo, HttpStatus.OK);
		} catch (GlobalException ge) { // MicroService 처리 중 사용자 정의 에러 발생 시
			if(ge.getMessage() == null || ge.getMessage().equals("")) {
				ge.setMessage("fail");
			}
			throw ge;
		} catch (Exception e) { // MicroService 처리 중 기타 예외 발생 시
			log.debug("getRefreshJwtToken. Exception :{}" + e);
			throw new GlobalException("600", "fail");
		} finally {
			log.info("getRefreshJwtToken. End() " );
		}
    }
}
