package kr.kro.projectbpm.common.config;

import kr.kro.projectbpm.common.intercepter.GlobalInterceptor;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.Context;
import org.apache.catalina.connector.Connector;
import org.apache.tomcat.util.descriptor.web.SecurityCollection;
import org.apache.tomcat.util.descriptor.web.SecurityConstraint;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {
    private final GlobalInterceptor globalInterceptor;

    /**
     * 글로벌 인터셉터를 등록
     * 모든 요청에 대해 공통적으로 처리할 로직 정의
     *
     * @param registry 인터셉터 레지스트리
     * @see GlobalInterceptor
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(globalInterceptor);
    }

    /**
     * HTTP 요청을 HTTPS로 리다이렉트하는 Tomcat 설정을 정의
     * 보안을 강화하고, 모든 트래픽을 암호화된 연결로 강제함 (내장 톰캣만)
     *
     * @return TomcatServletWebServerFactory Tomcat 객체, 서버의 설정을 포함
     */
    @Bean
    public TomcatServletWebServerFactory redirectHttpToHttps() {
        TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory() {
            @Override
            protected void postProcessContext(Context context) {
                SecurityConstraint securityConstraint = new SecurityConstraint();
                securityConstraint.setUserConstraint("CONFIDENTIAL");
                SecurityCollection collection = new SecurityCollection();
                collection.addPattern("/*");
                securityConstraint.addCollection(collection);
                context.addConstraint(securityConstraint);
            }
        };

        Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
        connector.setScheme("http");
        connector.setPort(8080);
        connector.setSecure(false);
        connector.setRedirectPort(443);
        tomcat.addAdditionalTomcatConnectors(connector);

        return tomcat;
    }
}
