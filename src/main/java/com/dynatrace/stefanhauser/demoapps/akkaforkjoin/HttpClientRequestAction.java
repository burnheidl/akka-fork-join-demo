package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import org.apache.http.HttpHeaders;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

public class HttpClientRequestAction {

    public static void runHTTPRequest() {
        try {
            CloseableHttpClient httpClient = HttpClients.createDefault();

            try {
                HttpGet request = new HttpGet("http://example.com/");
                request.addHeader(HttpClientRequestAction.class.getName(), "stha");
                request.addHeader(HttpHeaders.USER_AGENT, "blubb");

                CloseableHttpResponse response = httpClient.execute(request);
                response.close();
            } finally {
                httpClient.close();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
