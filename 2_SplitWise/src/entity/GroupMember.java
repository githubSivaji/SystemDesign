package entity;

import java.time.LocalDateTime;


public class GroupMember {

    private String membershipId;
    private User user;
    private LocalDateTime joinedAt;
    private LocalDateTime leftAt;
    private boolean active;

    public GroupMember(String membershipId, User user) {
        this.membershipId = membershipId;
        this.user = user;
        this.joinedAt = LocalDateTime.now();
        this.active = true;
        this.leftAt = null;
    }

    // Getters and Setters

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }

    public LocalDateTime getLeftAt() {
        return leftAt;
    }

    public void setLeftAt(LocalDateTime leftAt) {
        this.leftAt = leftAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Business method

    public void leaveGroup() {
        this.active = false;
        this.leftAt = LocalDateTime.now();
    }
}
