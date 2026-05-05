package com.meupet.data.model;

public interface Autenticavel {
    void login(String email, String senha) throws AutenticacaoException;
}