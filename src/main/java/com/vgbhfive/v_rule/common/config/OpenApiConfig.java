package com.vgbhfive.v_rule.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger / OpenAPI 文档配置
 * 访问地址：
 *   Swagger UI : http://localhost:8080/swagger-ui/index.html
 *   OpenAPI JSON: http://localhost:8080/v3/api-docs
 * 生产环境可在 application-public.yml 中将 springdoc.api-docs.enabled / swagger-ui.enabled 置为 false 关闭。
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("v_rule API 文档")
                        .version("1.0.0")
                        .description("v_rule 规则引擎系统接口文档")
                        .contact(new Contact().name("vgbhfive")));
    }

    /**
     * 为所有接口统一追加 token 请求头，避免逐个接口重复声明。
     * 登录类接口（普通登录、MCP 密钥登录）不需要 token，自动跳过。
     */
    @Bean
    public OperationCustomizer tokenHeaderCustomizer() {
        return (operation, handlerMethod) -> {
            String methodName = handlerMethod.getMethod().getName();
            if ("login".equals(methodName) || "mcpLogin".equals(methodName)) {
                return operation;
            }
            operation.addParametersItem(new HeaderParameter()
                    .name("token")
                    .description("登录令牌（需登录的接口必填，登录接口可留空）")
                    .required(false));
            return operation;
        };
    }
}
