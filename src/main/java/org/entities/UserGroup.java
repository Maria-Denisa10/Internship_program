package org.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "user_groups")
public class UserGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String groupname;

    @Column(name = "status")
    private String status;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public UserGroup() {
    }


    public UserGroup(String email, String groupname, String status) {
        this.email = email;
        this.groupname = groupname;
        this.status = status;
    }


    public Long getId() { return id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGroupname() { return groupname; }
    public void setGroupname(String groupname) { this.groupname = groupname; }
}
