package com.niveshmitra.niveshmitrawebhook.config;

import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.*;
import java.security.cert.X509Certificate;

public class SSLUtils {
	 public static RestTemplate getUnsafeRestTemplate() {
	        try {
	            // Trust all certificates
	            TrustManager[] trustAllCerts = new TrustManager[]{
	                new X509TrustManager() {
	                    public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
	                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
	                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
	                }
	            };

	            // Create SSL context and set it to ignore certificates
	            SSLContext sslContext = SSLContext.getInstance("TLS");
	            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

	            // Ignore hostname verification
	            HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
	            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());

	            // Create RestTemplate that uses default SSL settings (now modified)
	            SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
	            return new RestTemplate(factory);

	        } catch (Exception e) {
	            e.printStackTrace();
	            return new RestTemplate();
	        }
	    }
}
