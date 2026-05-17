package org.example.deg;

import org.example.deg.model.LogManager;
import org.example.deg.model.UserManager;

public class AppContext {
    private final UserManager userManager;
    private final LogManager logManager;

    public AppContext(UserManager userManager, LogManager logManager) {
        this.userManager = userManager;
        this.logManager = logManager;
    }

    public UserManager getUserManager() {
        return userManager;
    }

    public LogManager getLogManager() {
        return logManager;
    }
}
