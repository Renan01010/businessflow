package br.com.businessflow.identidade.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.ZoneId;
import java.util.UUID;

public class Empresa {
    private UUID id;
    private String razaoSocial;
    private String nomeFantasia;
    private String documento;
    private ZoneId fusoHorario;
    private BigDecimal limiteDesconto;
    private boolean ativa;
    private Instant criadoEm;
    private Instant atualizadoEm;
    private long versao;

    private Empresa(UUID id, String razaoSocial, String documento, String nomeFantasia, ZoneId fusoHorario) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.documento = documento;
        this.nomeFantasia = nomeFantasia;
        this.fusoHorario = fusoHorario;
        this.ativa = true;
        this.versao = 0;
        this.limiteDesconto = BigDecimal.TEN;
        this.criadoEm = Instant.now();
        this.atualizadoEm = Instant.now();
    }

    public Empresa criar(UUID id, String razaoSocial, String documento, String nomeFantasia, ZoneId fusoHorario){

        if(id == null){
            return throw new ValidacaoDominioException("O ID da empresa eh obrigatório...");
        }

        if(razaoSocial.isBlank() || razaoSocial == null){
            return throw new ValidacaoDominioException("A Razao social está em branco.");
        }

        if(razaoSocial.trim().length() < 1){
            return throw new ValidacaoDominioException("Nome da razao social muito curto.");
        }else if(razaoSocial.trim().length() > 150){
            return throw new ValidacaoDominioException("Nome da razao social muito longo.");
        }

        if(nomeFantasia.isBlank()){
            return throw new ValidacaoDominioException("Nome fantasia está em branco.");
        }

        if(nomeFantasia.trim().length() < 1){
            return throw new ValidacaoDominioException("Nome fantasia muito curto.");
        }else if(nomeFantasia.trim().length() > 150){
            return throw new ValidacaoDominioException("Nome fantasia muito longo.");
        }

        if(documento.isBlank() || documento == null){
            return throw new ValidacaoDominioException("Documento está em branco.");
        }

        String documentoNormalizado = documento.trim().replaceAll("//D", "");
        if(documentoNormalizado.length() != 14){
            return throw new ValidacaoDominioException("Quantidade de numeros invalidos.");
        }



    }

    public boolean validarCnpj(String documento){
        if(documento.chars().distinct().count() == 1)[
                throw new ValidacaoDominioException("CNPJ não pode conter todos os numeros iguais.");

    }


}
