package com.example.notas.model;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotaService {

    @Autowired
    NotaDAO notaDAO;

    // Inserir nota
    public void inserirNota(Nota nota){
        notaDAO.inserirNota(nota);
    }

    // Buscar uma nota por ID (opcional)
    public Nota mostrarNota(String uuid){
        return notaDAO.mostrarNota(uuid);
    }

    // Listar todas as notas
    public ArrayList<Nota> listarNotas(){
        return notaDAO.listarNotas();
    }
}