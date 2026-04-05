package com.example.notas.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Nota {

    private String id;
    private String numero;
    private String fornecedorNome;
    private String fornecedorDocumento;
    private Double valor;

    // construtor vazio (obrigatório pro formulário)
    public Nota() {
    }

    // getters
    public String getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public String getFornecedorNome() {
        return fornecedorNome;
    }

    public String getFornecedorDocumento() {
        return fornecedorDocumento;
    }

    public Double getValor() {
        return valor;
    }

    // setters
    public void setId(String id) {
        this.id = id;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setFornecedorNome(String fornecedorNome) {
        this.fornecedorNome = fornecedorNome;
    }

    public void setFornecedorDocumento(String fornecedorDocumento) {
        this.fornecedorDocumento = fornecedorDocumento;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public static Nota converter(Map<String, Object> registro) {

        String numero = (String) registro.get("numero");
        String fornecedorNome = (String) registro.get("fornecedor_nome");
        String fornecedorDocumento = (String) registro.get("fornecedor_documento");
        Double valor = ((Number) registro.get("valor")).doubleValue();
        UUID id = (UUID) registro.get("id");

        Nota nota = new Nota();
        nota.setId(id.toString());
        nota.setNumero(numero);
        nota.setFornecedorNome(fornecedorNome);
        nota.setFornecedorDocumento(fornecedorDocumento);
        nota.setValor(valor);

        return nota;
    }

    public static ArrayList<Nota> converterTodos(List<Map<String, Object>> registros) {

        ArrayList<Nota> lista = new ArrayList<>();

        for (Map<String, Object> registro : registros) {
            lista.add(converter(registro));
        }

        return lista;
    }
}