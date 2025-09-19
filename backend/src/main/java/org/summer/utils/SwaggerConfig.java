package org.summer.utils;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.ExternalDocumentation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("实训项目API文档")//文档标题
                        .description("实训项目后台接口说明文档")//文档描述
                        .version("v1.0.0")//文档版本
                        .contact(new Contact()
                                .name("陈梦月")))//作者
                .externalDocs(new ExternalDocumentation()//文档扩展信息
                        .url("http://localhost:8089/summer/doc.html"));//文档扩展链接
    }
}

