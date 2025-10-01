package tech.sangteco.srping.security.authentication.model;

import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class DemoUser implements UserDetails, CredentialsContainer {

    private final String username;

    private String password;

    private final Collection<? extends GrantedAuthority> authorities;

    private final String email;

    public DemoUser(String username, String password, String email, List<String> roles) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.authorities = roles.stream()
                .map(r -> r.startsWith("ROLE_") ? new SimpleGrantedAuthority(r) : new SimpleGrantedAuthority("ROLE_" + r))
                .toList();
    }

    public DemoUser (DemoUser other){
        this.username = other.getUsername();
        this.password = other.getPassword().replace("{noop}", "");
        this.email = other.getEmail();
        this.authorities = other.getAuthorities();
    }

    @Override
    public void eraseCredentials() {
        this.password = null;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    @Override
    public String getPassword() {
        return "{noop}" + this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    public String getEmail() {
        return this.email;
    }
}
