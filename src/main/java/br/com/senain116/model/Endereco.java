package br.com.senain116.model;

public class Endereco {
    private String cep;
    private String logradouro;
    private String numero;
    private String complemento;
    private String unidade;
    private String bairro;
    private String localidade;
    private String uf;
    private String estado;
    private String regiao;
    private String ibge;
    private String gia;
    private String dd;
    private String siafi;

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public String getUnidade() {
        return unidade;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getUf() {
        return uf;
    }

    public String getEstado() {
        return estado;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getIbge() {
        return ibge;
    }

    public String getGia() {
        return gia;
    }

    public String getDd() {
        return dd;
    }

    public String getSiafi() {
        return siafi;
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "\ncep='" + cep + '\'' +
                "\n, logradouro ='" + logradouro + '\'' +
                "\n, numero ='" + numero + '\'' +
                "\n, complemento ='" + complemento + '\'' +
                "\n, unidade ='" + unidade + '\'' +
                "\n, bairro ='" + bairro + '\'' +
                "\n, localidade ='" + localidade + '\'' +
                "\n, uf ='" + uf + '\'' +
                "\n, estado ='" + estado + '\'' +
                "\n, regiao ='" + regiao + '\'' +
                "\n }";
    }
}

