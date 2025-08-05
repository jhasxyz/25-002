package app.orbit.core.global.security.login.service;

import app.orbit.core.domain.user.db.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public record UserLoginDetails(
    Long id,
    String name,
    String password,
    Collection<? extends GrantedAuthority> authorities
) implements UserDetails {

    public static UserLoginDetails create(User user) {
        List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority(user.getRoleType().name()));

        return new UserLoginDetails(user.getId(), user.getName(), user.getPassword(), authorities);
    }

    @Override
    public String getUsername() {
        return this.name;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }
}