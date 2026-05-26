package edu.martin.javafx.login.newgeneration.service;

import edu.martin.javafx.login.newgeneration.dao.UsuarioDAO;
import edu.martin.javafx.login.newgeneration.model.Rol;
import edu.martin.javafx.login.newgeneration.model.Usuario;
import edu.martin.javafx.login.newgeneration.util.PasswordGenerator;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Optional<Usuario> login(String username, String password) {
        String passwordHash = PasswordGenerator.hashPassword(password);
        return usuarioDAO.login(username.trim(), passwordHash);
    }

    public Usuario registrarUsuario(String username, String password, String email, LocalDate fechaNacimiento)
            throws SQLException {

        if (usuarioDAO.findByUsername(username.trim()).isPresent()) {
            throw new SQLException("El username ya existe");
        }

        if (usuarioDAO.findByEmail(email.trim()).isPresent()) {
            throw new SQLException("El email ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username.trim());
        usuario.setPasswordHash(PasswordGenerator.hashPassword(password));
        usuario.setEmail(email.trim());
        usuario.setFechaNacimiento(fechaNacimiento);
        usuario.setPuntos(0);
        usuario.setRol(Rol.USER);

        usuarioDAO.save(usuario);
        return usuario;
    }

    public void sumarVictoria(Usuario usuario) throws SQLException {
        usuarioDAO.addPoint(usuario.getIdUsuario());
        usuario.setPuntos(usuario.getPuntos() + 1);
    }
}