package org.example;

public class SoftwareTicket extends Ticket {
    private final String system;
    private final boolean securityIssue;
    private final boolean affectsLogin;

    public SoftwareTicket(int id, String requester, int priority, int daysOpen,
                          String system, boolean securityIssue, boolean affectsLogin) {
        super(id, requester, priority, daysOpen);
        this.system = system;
        this.securityIssue = securityIssue;
        this.affectsLogin = affectsLogin;
    }

    public String getSystem() {
        return system;
    }

    public boolean isSecurityIssue() {
        return securityIssue;
    }

    public boolean isAffectsLogin() {
        return affectsLogin;
    }

    @Override
    public int urgencyScore() {
        int score = getPriority() * 10 + getDaysOpen();

        if (securityIssue) {
            score += 25;
        }

        if (affectsLogin) {
            score += 15;
        }

        if (system.equalsIgnoreCase("VPN")) {
            score += 8;
        }

        return score;
    }
}