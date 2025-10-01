package tech.sangteco.srping.security.authentication.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import tech.sangteco.srping.security.authentication.model.DemoUser;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DemoUserDetailsService implements UserDetailsService {

    private final Map<String, DemoUser> users;

    public DemoUserDetailsService(DemoUser... users) {
        this.users = Arrays.stream(users)
                .collect(Collectors.toUnmodifiableMap(DemoUser::getUsername, Function.identity()));
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = users.get(username);
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        return new DemoUser(user);
    }
}
