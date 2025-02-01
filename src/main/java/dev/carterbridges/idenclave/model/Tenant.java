package dev.carterbridges.idenclave.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant extends BaseEntity {
    
    @NaturalId
    @Column(unique = true, nullable = false)
    private String name;
    
    @Column(unique = true, nullable = false)
    private String domain;
    
    private String description;
    
    @Column(name = "is_active", nullable = false)
    private boolean active = true;
    
    @OneToMany(mappedBy = "tenant", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<User> users = new HashSet<>();
    
    @OneToMany(mappedBy = "tenant", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Role> roles = new HashSet<>();
    
    public void addUser(User user) {
        users.add(user);
        user.setTenant(this);
    }
    
    public void removeUser(User user) {
        users.remove(user);
        user.setTenant(null);
    }
    
    public void addRole(Role role) {
        roles.add(role);
        role.setTenant(this);
    }
    
    public void removeRole(Role role) {
        roles.remove(role);
        role.setTenant(null);
    }
}
