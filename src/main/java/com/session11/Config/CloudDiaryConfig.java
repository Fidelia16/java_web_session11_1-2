package com.session11.Config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudDiaryConfig {
    private static final String CloudName="dijrte92g";
    private static final String API_key="292597787218681";
    private static final String API_secret="ZW-QsMUHYQv5-f7UWpPym012M-k";
    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name", CloudName,
                "api_key", API_key, "api_secret", API_secret));
    }
}
