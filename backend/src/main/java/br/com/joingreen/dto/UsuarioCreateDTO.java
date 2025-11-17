package br.com.joingreen.dto;

import br.com.joingreen.entity.Perfil;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UsuarioCreateDTO {

    @NotBlank
    private String nomeDeUsuario;

    @NotBlank
    @Size(min = 10) // regra do roteiro: senha com mínimo de 10 caracteres
    private String senha;

    @NotNull
    private Perfil perfil;

    @NotNull
    private EnderecoDTO endereco;

    public UsuarioCreateDTO() {
    }

    public String getNomeDeUsuario() {
        return nomeDeUsuario;
    }

    public void setNomeDeUsuario(String nomeDeUsuario) {
        this.nomeDeUsuario = nomeDeUsuario;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public EnderecoDTO getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoDTO endereco) {
        this.endereco = endereco;
    }
}
