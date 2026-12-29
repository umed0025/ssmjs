package sandbox.spring.mvc.json.string;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.JstlView;
import org.springframework.web.servlet.view.UrlBasedViewResolver;

/**
 * 日本語などのマルチバイト文字を扱うアプリケーションでは、API ごとの指定漏れに備え、
 * String の既定の文字コードを全体で UTF-8 にしておくとよい。
 *
 * <pre>
 * &#64;Override
 * public void configureMessageConverters(HttpMessageConverters.ServerBuilder builder) {
 * 	builder.withStringConverter(new StringHttpMessageConverter(StandardCharsets.UTF_8));
 * }
 * </pre>
 *
 * ここでは /test/ng の文字化けを再現するため、設定していない。
 * 設定しても、String の中身が JSON だとは Spring に伝わらず、text/plain で返ることがある。
 * JSON を返す API には、この設定とは別に produces を指定する。
 */
@Configuration
@EnableWebMvc
@ComponentScan("sandbox")
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
		registry.addResourceHandler("/*").addResourceLocations("/");
	}

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/").setViewName("forward:/index.html");
	}

	@Bean
	public UrlBasedViewResolver viewResolver() {
		UrlBasedViewResolver resolver = new UrlBasedViewResolver();
		resolver.setViewClass(JstlView.class);
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		resolver.setOrder(3);
		return resolver;
	}
}
