package com.yatracoders.view.organizer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Organizer Group Chat
 *
 * Handles:
 * - Group creation
 * - Group members
 * - Add member by email
 * - Group messages
 *
 * Currently uses in-memory storage.
 * Replace storage with Firebase/DAO later.
 */
public class OrganizerGroupChat {

    // =========================================================
    // GROUP MODEL
    // =========================================================

    public static class Group {

        private final String groupId;
        private final String groupName;
        private final String description;

        private final List<Member> members;
        private final List<GroupMessage> messages;

        public Group(
                String groupId,
                String groupName,
                String description
        ) {

            this.groupId = groupId;
            this.groupName = groupName;
            this.description = description;

            this.members = new ArrayList<>();
            this.messages = new ArrayList<>();
        }

        public String getGroupId() {
            return groupId;
        }

        public String getGroupName() {
            return groupName;
        }

        public String getDescription() {
            return description;
        }

        public List<Member> getMembers() {
            return Collections.unmodifiableList(members);
        }

        public List<GroupMessage> getMessages() {
            return Collections.unmodifiableList(messages);
        }

        // -----------------------------------------------------
        // MEMBER
        // -----------------------------------------------------

        public boolean addMember(
                String name,
                String email
        ) {

            if (email == null || email.trim().isEmpty()) {
                return false;
            }

            String cleanEmail =
                    email.trim().toLowerCase();

            // Prevent duplicate member
            for (Member member : members) {

                if (
                        member.getEmail()
                                .equalsIgnoreCase(cleanEmail)
                ) {
                    return false;
                }
            }

            String cleanName =
                    name == null
                            || name.trim().isEmpty()
                            ? cleanEmail.split("@")[0]
                            : name.trim();

            members.add(
                    new Member(
                            cleanName,
                            cleanEmail
                    )
            );

            return true;
        }

        public boolean hasMember(
                String email
        ) {

            if (email == null) {
                return false;
            }

            for (Member member : members) {

                if (
                        member.getEmail()
                                .equalsIgnoreCase(
                                        email.trim()
                                )
                ) {
                    return true;
                }
            }

            return false;
        }

        // -----------------------------------------------------
        // MESSAGE
        // -----------------------------------------------------

        public void addMessage(
                String sender,
                String message
        ) {

            if (
                    message == null
                            || message.trim().isEmpty()
            ) {
                return;
            }

            messages.add(
                    new GroupMessage(
                            sender,
                            message.trim()
                    )
            );
        }
    }

    // =========================================================
    // MEMBER MODEL
    // =========================================================

    public static class Member {

        private final String name;
        private final String email;

        public Member(
                String name,
                String email
        ) {

            this.name = name;
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }
    }

    // =========================================================
    // MESSAGE MODEL
    // =========================================================

    public static class GroupMessage {

        private final String sender;
        private final String message;

        public GroupMessage(
                String sender,
                String message
        ) {

            this.sender = sender;
            this.message = message;
        }

        public String getSender() {
            return sender;
        }

        public String getMessage() {
            return message;
        }
    }

    // =========================================================
    // GROUP STORAGE
    // =========================================================

    private static final List<Group> groups =
            new ArrayList<>();

    // =========================================================
    // CREATE GROUP
    // =========================================================

    public static Group createGroup(
            String groupName,
            String description
    ) {

        if (
                groupName == null
                        || groupName.trim().isEmpty()
        ) {
            return null;
        }

        String name =
                groupName.trim();

        // Prevent duplicate group name
        for (Group group : groups) {

            if (
                    group.getGroupName()
                            .equalsIgnoreCase(name)
            ) {
                return null;
            }
        }

        String id =
                "GROUP-" +
                System.currentTimeMillis();

        Group group =
                new Group(
                        id,
                        name,
                        description == null
                                ? ""
                                : description.trim()
                );

        groups.add(group);

        return group;
    }

    // =========================================================
    // GET GROUPS
    // =========================================================

    public static List<Group> getGroups() {

        return new ArrayList<>(
                groups
        );
    }

    // =========================================================
    // FIND GROUP
    // =========================================================

    public static Group findGroup(
            String groupId
    ) {

        if (groupId == null) {
            return null;
        }

        for (Group group : groups) {

            if (
                    group.getGroupId()
                            .equals(groupId)
            ) {
                return group;
            }
        }

        return null;
    }

    // =========================================================
    // ADD MEMBER BY EMAIL
    // =========================================================

    public static boolean addMemberByEmail(
            Group group,
            String email
    ) {

        if (
                group == null
                        || email == null
                        || email.trim().isEmpty()
        ) {
            return false;
        }

        String cleanEmail =
                email.trim().toLowerCase();

        /*
         * Later:
         *
         * UserDAO.findByEmail(cleanEmail)
         *
         * Firebase:
         * users.whereEqualTo("email", cleanEmail)
         *
         * For now name is generated from email.
         */

        String generatedName =
                cleanEmail.substring(
                        0,
                        cleanEmail.indexOf("@")
                );

        return group.addMember(
                generatedName,
                cleanEmail
        );
    }

    // =========================================================
    // ADD MESSAGE
    // =========================================================

    public static void addMessage(
            Group group,
            String sender,
            String message
    ) {

        if (group == null) {
            return;
        }

        group.addMessage(
                sender,
                message
        );
    }
}