package com.yokke.api.config;

import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.SSLContext;

/**
 * HTTP client configuration.
 *
 * <p>By default the target DMS server may use a self-signed certificate,
 * so we configure the RestTemplate to trust all certificates (suitable for
 * internal / development environments).  In production, replace with a
 * proper TrustStore configuration.</p>
 */
@Configuration
public class RestTemplateConfig {

    @Value("${dms.ssl.skip-verify:true}")
    private boolean skipSslVerify;

    @Bean
    public RestTemplate restTemplate() throws Exception {
        if (skipSslVerify) {
            return buildTrustAllRestTemplate();
        }
        return new RestTemplate();
    }

    /**
     * Builds a RestTemplate that accepts any SSL certificate.
     * Use only in dev / behind a corporate firewall.
     */
    private RestTemplate buildTrustAllRestTemplate() throws Exception {
        SSLContext sslContext = SSLContextBuilder.create()
                .loadTrustMaterial(null, (chain, authType) -> true)
                .build();

        SSLConnectionSocketFactory sslSocketFactory =
                new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);

        CloseableHttpClient httpClient = HttpClients.custom()
                .setSSLSocketFactory(sslSocketFactory)
                .build();

        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory(httpClient);

        return new RestTemplate(factory);
    }
}
