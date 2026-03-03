package com.fabulous.weatherforecastpj.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Weather Forecast API",
                version = "1.0",
                description = "Tài liệu API cho web thời tiết"
        ),
        // Áp dụng bảo mật cho toàn bộ các API hiển thị trên Swagger
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Nhập Token JWT vào đây đễ gọi các API bị khóa"
)
public class SwaggerConfig {
}
