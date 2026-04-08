package com.eazybytes.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	public void configureApiVersioning(ApiVersionConfigurer apiVersioningConfigure) {
		//apiVersioningConfigure.usePathSegment(2).addSupportedVersions("1.0", "2.0", "3.0");
		//apiVersioningConfigure.useQueryParam("version").addSupportedVersions("1.0","2.0","3.0").setDefaultVersion("1.0");
		//apiVersioningConfigure.useRequestHeader("version").addSupportedVersions("1.0","2.0","3.0").setDefaultVersion("1.0");
		apiVersioningConfigure.useMediaTypeParameter(MediaType.parseMediaType("application/vnd.eazyapp+json"), "v").addSupportedVersions("1.0","2.0","3.0").setDefaultVersion("1.0");
	}
}
