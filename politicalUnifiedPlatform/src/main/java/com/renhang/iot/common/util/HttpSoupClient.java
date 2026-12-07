package com.renhang.iot.common.util;
import java.nio.charset.Charset;

import org.apache.http.HttpEntity;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 虹口区协同办公统一认证平台单点登录认证-WebService SOAP1.1 方法调用
 */
public class HttpSoupClient {
	private static final Logger logger = LoggerFactory.getLogger(HttpSoupClient.class);

	public static String doPostSoap(String url, String soap, String SOAPAction) {
		// 请求体
		String retStr = "";
		// 创建HttpClientBuilder
		HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
		HttpPost httpPost = new HttpPost(url);
		// 设置请求和传输超时时间
		RequestConfig requestConfig = RequestConfig.custom().setSocketTimeout(20000).setConnectTimeout(20000).build();
		httpPost.setConfig(requestConfig);
		try (CloseableHttpClient closeableHttpClient = httpClientBuilder.build();) {
			httpPost.setHeader("Content-Type", "text/xml;charset=UTF-8");
			httpPost.setHeader("SOAPAction", SOAPAction);
			StringEntity data = new StringEntity(soap, Charset.forName("UTF-8"));
			httpPost.setEntity(data);
			CloseableHttpResponse response = closeableHttpClient.execute(httpPost);
			HttpEntity httpEntity = response.getEntity();
			if (httpEntity != null) {
				// 打印响应内容
				retStr = EntityUtils.toString(httpEntity, "UTF-8");
				// logger.info("doPostSoap response: " + retStr);
			}
		} catch (Exception e) {
			logger.error("doPostSoap", e);
		}
		return retStr;
	}
}
