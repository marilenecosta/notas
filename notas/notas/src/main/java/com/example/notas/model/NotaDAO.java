package com.example.notas.model;

import java.util.ArrayList;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class NotaDAO {

    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;

    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }
   
    public void inserirNota(Nota nota) {
        String sql = "INSERT INTO nota(numero, fornecedor_nome, fornecedor_documento, valor) VALUES (?,?,?,?)";

        Object[] obj = new Object[4];
        obj[0] = nota.getNumero();
        obj[1] = nota.getFornecedorNome();
        obj[2] = nota.getFornecedorDocumento();
        obj[3] = nota.getValor();

        jdbc.update(sql, obj);
    }

    // LISTAR TODAS AS NOTAS
    public ArrayList<Nota> listarNotas() {
        String sql = "SELECT * FROM nota";
        return Nota.converterTodos(jdbc.queryForList(sql));
    }

    // (OPCIONAL) BUSCAR UMA NOTA POR ID
    public Nota mostrarNota(String uuid) {
        String sql = "SELECT * FROM nota WHERE id=?::uuid";
        return Nota.converter(jdbc.queryForMap(sql, uuid));
    }
}