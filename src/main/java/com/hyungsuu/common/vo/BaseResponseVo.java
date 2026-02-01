package com.hyungsuu.common.vo;


import java.io.Serializable;



import javax.validation.constraints.NotNull;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@SuppressWarnings("serial")
@ApiModel(description = " BaseResponseVo")
public class BaseResponseVo implements Serializable {

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@NotNull
	private String code = "";


    @NotNull
 //   @Size(min = 31, max = 100, message = "최소 31자리에서 최대 100자리 사이의 길이만 허용됩니다.")
	@ApiModelProperty(value = "응답", required = true, example = "sucess")
    private String message;

	public void setSuccess() {
		this.code = "0000";
		this.message = "success";
	}

   public void setFail(String code, String message) {
		this.code = code;
		this.message = message;   
   }
}
