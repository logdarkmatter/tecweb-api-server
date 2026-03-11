package com.ulht.tecweb.config;

import com.ulht.tecweb.converter.location.DistrictDTOToDistrictEntityConverter;
import com.ulht.tecweb.converter.location.DistrictEntityToDistrictDTOConverter;
import com.ulht.tecweb.converter.user.UserDTOToUserEntityConverter;
import com.ulht.tecweb.converter.user.UserEntityToAccountDTOConverter;
import com.ulht.tecweb.converter.user.UserEntityToAdminUserDTOConverter;
import com.ulht.tecweb.converter.user.UserEntityToUserDTOConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.support.DefaultFormattingConversionService;

@Configuration
public class ConverterConfig {

    public ConverterConfig() {
        DefaultFormattingConversionService conversionService = new DefaultFormattingConversionService();
        conversionService.addConverter(new DistrictDTOToDistrictEntityConverter());
        conversionService.addConverter(new DistrictEntityToDistrictDTOConverter());
        conversionService.addConverter(new UserDTOToUserEntityConverter());
        conversionService.addConverter(new UserEntityToUserDTOConverter());
        conversionService.addConverter(new UserEntityToAdminUserDTOConverter());
        conversionService.addConverter(new UserEntityToAccountDTOConverter());
    }
}
