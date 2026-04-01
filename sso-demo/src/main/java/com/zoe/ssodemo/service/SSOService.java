package com.zoe.ssodemo.service;

import com.zoe.ssodemo.model.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class SSOService {
    @Value("${sso.loginUrl}")
    private String loginUrl;

    @Value("${sso.username}")
    private String username;

    @Value("${sso.password}")
    private String password;

    // 用户表单信息提交登录，并获取返回结果中的sessionid
    public Result login() {
        Result result;
        String userFormData = "username=" + username + "&password=" + password;
        try {
            HttpResponse httpResponse = httpRequest(loginUrl, null, userFormData);
            int statusCode = httpResponse.statusCode();
            switch (statusCode) {
                case 200:
                    String sessionid = httpResponse.body().toString();
                    result = new Result("success", "登录成功", sessionid);
                    break;
                default:
                    result = new Result("fail", "登录失败", null);
            }
        } catch (IOException e) {
            result = new Result("fail", "登录失败 IOException ===> " + e.getMessage(), null);
        } catch (InterruptedException e) {
            result = new Result("fail", "登录失败 InterruptedException ===> " + e.getMessage(), null);
        }
        return result;
    }

    public HttpResponse httpRequest(String url, String sessionid, String formData) throws IOException, InterruptedException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", sessionid)
                .POST(HttpRequest.BodyPublishers.ofString(formData))
                .build();
        return HttpClient.newBuilder().build()
                .send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }
}