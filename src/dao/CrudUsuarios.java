package dao;

import modelo.Usuario;

public interface CrudUsuarios {
    // El método clave para validar las credenciales en el Login
    public Usuario login(String username, String password);
}