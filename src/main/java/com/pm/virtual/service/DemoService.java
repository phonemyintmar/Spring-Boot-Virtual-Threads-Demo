package com.pm.virtual.service;

import com.pm.virtual.db.repo.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;

@Service
@Slf4j
public class DemoService {

    private final ExecutorService platform;
    private final ExecutorService virtual;
    private final UserRepo userRepo;

    public DemoService(
            @Qualifier("platformExecutor") ExecutorService platform,
            @Qualifier("virtualExecutor") ExecutorService virtual,
            UserRepo userRepo
    ) {
        this.platform = platform;
        this.virtual = virtual;
        this.userRepo = userRepo;
    }

    public void handleWithVirtualThread() {
        log.info("[handle] => Handle with virtual thread");
        virtual.execute(userRepo::dbSleep50ms);
    }

    public void handleWithoutVirtualThread() {
        log.info("[handle] => Handle with os thread");
        platform.execute(userRepo::dbSleep50ms);
    }


}
