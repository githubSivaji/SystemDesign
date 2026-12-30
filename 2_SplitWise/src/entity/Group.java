package entity;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public class Group {
    private String groupId;
    private String groupName

    private List<GroupMember> membersList;

    private List<Expense> expenses;

    private User createdBy;
    private LocalDateTime createdAt;

    public Group(String groupId, String groupName,User createdBy) {
   this.groupId = groupId;
   this.createdBy = createdBy;
   this.groupName = groupName;
   this.createdAt = LocalDateTime.now();

    }

    public Collection<GroupMember> getMembers() {
        return  membersList;
    }

}
