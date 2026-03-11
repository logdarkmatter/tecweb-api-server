package com.ulht.tecweb.scheduler.user;


import com.ulht.tecweb.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class ConsentCodeScheduledTasks {

    private static final Logger logger = LoggerFactory.getLogger(ConsentCodeScheduledTasks.class);

    private final UserRepository userRepository;

    @Scheduled(fixedRateString = "15", timeUnit = TimeUnit.MINUTES)
    public void expiredConsentCodesJob() {
        logger.info("▶ Starting expired consent code job");

        try {
           /** List<UserEntity> expiredUsers = userRepository.findUsersWithExpiredConsentCodes(Instant.now());

            for (UserEntity user : expiredUsers) {
                user.setActivated(false);
                userRepository.save(user);
                logger.info("Deactivated user: {}", user.getUserName());
            }
*/
            logger.info("Expired consent code job completed successfully");
        } catch (Exception e) {
            logger.error("Unexpected error in expired consent code job: {}", e.getMessage(), e);
        }
    }
}
