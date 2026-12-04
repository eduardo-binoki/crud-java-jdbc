package org.cadastro;

public class Usuario {

private int id;
private String email;
private String senha;


public Usuario(int id, String email, String senha){

    this.id = id;
    this.email = email;
    this.senha = senha;

}
public Usuario(){

}

public int getId() {
    return id;
}

public String getEmail() {
    return email;
}

public String getSenha() {
    return senha;
}

public void setId(int id) {
    this.id =id;
}

public void setEmail(String email) {
    this.email = email;
}

public void setSenha(String senha) {
    this.senha = senha;
}

}