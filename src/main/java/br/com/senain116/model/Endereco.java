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
        StringBuilder sb = new StringBuilder();
        sb.append("CEP.........: ").append(ouTraco(cep)).append('\n');
        sb.append("Logradouro..: ").append(ouTraco(logradouro)).append('\n');
        sb.append("Complemento.: ").append(ouTraco(complemento)).append('\n');
        sb.append("Unidade.....: ").append(ouTraco(unidade)).append('\n');
        sb.append("Bairro......: ").append(ouTraco(bairro)).append('\n');
        sb.append("Cidade......: ").append(ouTraco(localidade)).append('\n');
        sb.append("Estado......: ").append(ouTraco(estado)).append(" (").append(ouTraco(uf)).append(")\n");
        sb.append("Regiao......: ").append(ouTraco(regiao)).append('\n');
        sb.append("DDD.........: ").append(ouTraco(dd)).append('\n');
        sb.append("IBGE........: ").append(ouTraco(ibge));
        return sb.toString();
    }

    private static String ouTraco(String valor) {
        return (valor == null || valor.isBlank()) ? "-" : valor;
    }
}
