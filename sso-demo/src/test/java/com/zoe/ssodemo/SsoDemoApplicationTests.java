package com.zoe.ssodemo;

import com.zoe.ssodemo.model.Result;
import com.zoe.ssodemo.service.SSOService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

import java.io.IOException;
import java.net.http.HttpResponse;

@SpringBootTest
class SsoDemoApplicationTests {
	@Value("${sso.indexUrl}")
	private String indexUrl;

	private String sessionid;

	private SSOService ssoService;


	// 用户登录（通过单点登录
	@Test(priority = 1)
	public void login() {
		Result result = ssoService.login();
		if ("success".equals(result.getStatus())) {
			sessionid = result.getData().toString();
		}
		System.out.println("status ===> " + result.getStatus());
		System.out.println(result.getMessage());
		Assert.isTrue("success".equals(result.getStatus()), "SSO登录成功");
		Assert.isTrue("fail".equals(result.getStatus()), "SSO登录失败");
	}

	// 表单提交后页面信息加载
	@Test(priority = 2)
	public void requestIndexUrl() {
		String dataForm = "key1=value1&key2=value2";
		try {
			HttpResponse httpResponse = ssoService.httpRequest(indexUrl, sessionid, dataForm);
			System.out.println("表单数据提交成功");
			System.out.println("返回页面加载信息" + httpResponse.body().toString());
		} catch (IOException|InterruptedException e) {
			System.out.println("表单数据提交失败");
			throw new RuntimeException(e);
		}

	}
}
