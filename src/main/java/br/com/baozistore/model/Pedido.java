package br.com.baozistore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    @JsonIgnore
    private Cliente cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    @JsonIgnore
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    public Long getId() { return id; }
    public Long getClienteId() { return cliente.getId(); }
    public Long getProdutoId() { return produto.getId(); }
    public Integer getQuantidade() { return quantidade; }

    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public void setProduto(Produto produto) { this.produto = produto; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}
