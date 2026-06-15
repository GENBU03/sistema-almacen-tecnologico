package com.idat.almacen.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.idat.almacen.model.Usuario;
import com.idat.almacen.repository.UsuarioRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findByUsername(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        // Convertir el rol del usuario a autoridad de Spring Security
        return new User(
                usuario.getUsername(),
                usuario.getPassword(),
                usuario.getEstado() != null && usuario.getEstado() == 1, // cuenta activa?
                true,
                true,
                true,
                Collections.singletonList(
                        new SimpleGrantedAuthority(usuario.getRol().getNombre())
                )
        );
    }
}
