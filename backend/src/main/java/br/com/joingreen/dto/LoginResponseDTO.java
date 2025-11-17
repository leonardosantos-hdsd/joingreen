package br.com.joingreen.dto;

import br.com.joingreen.entity.Perfil;

public class LoginResponseDTO {

    private String token;
    private Long id;
    private String nomeDeUsuario;
    private Perfil perfil;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, Long id, String nomeDeUsuario, Perfil perfil) {
        this.token = token;
        this.id = id;
        this.nomeDeUsuario = nomeDeUsuario;
        this.perfil = perfil;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeDeUsuario() {
        return nomeDeUsuario;
    }

    public void setNomeDeUsuario(String nomeDeUsuario) {
        this.nomeDeUsuario = nomeDeUsuario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
