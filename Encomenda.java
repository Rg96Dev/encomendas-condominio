/**
 * Classe que representa uma Encomenda no sistema do condomínio.
 * Cada encomenda possui um código de rastreio único, dados do destinatário
 * e um status que pode ser PENDENTE ou RETIRADO.
 */
public class Encomenda {

    // Atributos privados (encapsulamento)
    private int codigoRastreio;      // Identificador numérico único da encomenda
    private int numeroApartamento;   // Número do apartamento do morador
    private String bloco;            // Bloco do condomínio (ex: "A", "B", "C")
    private String nomeMorador;      // Nome completo do morador destinatário
    private String descricaoPacote;  // Descrição do pacote (ex: "Caixa Shopee")
    private String status;           // Situação: "PENDENTE" ou "RETIRADO"

    // Construtor: inicializa todos os campos ao criar uma encomenda
    public Encomenda(int codigoRastreio, int numeroApartamento, String bloco,
                     String nomeMorador, String descricaoPacote, String status) {
        this.codigoRastreio = codigoRastreio;
        this.numeroApartamento = numeroApartamento;
        this.bloco = bloco;
        this.nomeMorador = nomeMorador;
        this.descricaoPacote = descricaoPacote;
        this.status = status;
    }

    // ==================== Getters e Setters ====================

    public int getCodigoRastreio() {
        return codigoRastreio;
    }

    public int getNumeroApartamento() {
        return numeroApartamento;
    }

    public String getBloco() {
        return bloco;
    }

    public String getNomeMorador() {
        return nomeMorador;
    }

    public String getDescricaoPacote() {
        return descricaoPacote;
    }

    public String getStatus() {
        return status;
    }

    // Apenas o status pode ser alterado (de PENDENTE para RETIRADO)
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Retorna uma representação formatada da encomenda para exibição no console.
     * Usamos String.format para alinhar as colunas de forma legível.
     */
    @Override
    public String toString() {
        return String.format(
            "| %-8d | Apt %-4d | Bloco %-2s | %-20s | %-22s | %-9s |",
            codigoRastreio, numeroApartamento, bloco,
            nomeMorador, descricaoPacote, status
        );
    }
}
