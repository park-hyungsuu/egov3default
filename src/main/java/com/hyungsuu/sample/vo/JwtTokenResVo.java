package com.hyungsuu.sample.vo;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import org.apache.ibatis.type.Alias;

import com.hyungsuu.common.vo.BaseResponseVo;


import lombok.Data;

@SuppressWarnings("serial")
@Data
@Alias("jwtTokenResVo")
public class JwtTokenResVo extends BaseResponseVo implements Serializable {

	@NotNull
	private String jwtToken;
}
