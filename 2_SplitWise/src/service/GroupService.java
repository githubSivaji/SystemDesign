package service;

import entity.Group;
import entity.GroupMember;
import entity.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
public class GroupService {

    private Map<String, Group> groups = new ConcurrentHashMap<>();

    // Create Group
    public Group createGroup(String groupId, String name, User createdBy) {

        if (groups.containsKey(groupId)) {
            throw new IllegalArgumentException("Group ID already exists");
        }

        Group group = new Group(groupId, name, createdBy);

        // Automatically add creator as a group member
        GroupMember creator = new GroupMember(
                UUID.randomUUID().toString(), createdBy
        );

        group.getMembers().add(creator);

        groups.put(groupId, group);

        return group;
    }

    // Add Member
    public void addMember(String groupId, User user) {

        Group group = getGroupById(groupId);

        synchronized (group) {

            for (GroupMember member : group.getMembers()) {

                if (member.getUser().getUserId().equals(user.getUserId())
                        && member.isActive()) {
                    throw new IllegalArgumentException(
                            "User is already a member of this group"
                    );
                }
            }

            GroupMember groupMember = new GroupMember(
                    UUID.randomUUID().toString(), user
            );

            group.getMembers().add(groupMember);
        }
    }

    // Remove Member
    public void removeMember(String groupId, String userId) {

        Group group = getGroupById(groupId);

        synchronized (group) {

            for (GroupMember member : group.getMembers()) {

                if (member.getUser().getUserId().equals(userId)
                        && member.isActive()) {

                    member.leaveGroup();
                    return;
                }
            }

            throw new IllegalArgumentException(
                    "Active group membership not found"
            );
        }
    }

    // Get Group by ID
    public Group getGroupById(String groupId) {

        Group group = groups.get(groupId);

        if (group == null) {
            throw new IllegalArgumentException("Group not found");
        }

        return group;
    }

    // Get All Groups for a User
    public List<Group> getGroupsForUser(String userId) {

        List<Group> result = new ArrayList<>();

        for (Group group : groups.values()) {

            synchronized (group) {

                boolean isMember = group.getMembers().stream()
                        .anyMatch(member ->
                                member.getUser().getUserId().equals(userId)
                                        && member.isActive()
                        );

                if (isMember) {
                    result.add(group);
                }
            }
        }

        return result;
    }

    // Get All Groups
    public List<Group> getAllGroups() {
        return new ArrayList<>(groups.values());
    }
}