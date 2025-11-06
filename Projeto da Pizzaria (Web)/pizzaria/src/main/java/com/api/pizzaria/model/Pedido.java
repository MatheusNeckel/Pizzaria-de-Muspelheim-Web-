package com.api.pizzaria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.sql.Date;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Pedidos")
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "Clientes_id")
    private Cliente cliente;
    @ManyToOne
    @JoinColumn(name = "Usuarios_id")
    private Usuario usuario;
    @ManyToMany
    @JoinTable(name = "pedidos_pizzas", joinColumns = @JoinColumn(name = "Pedidos_id"), inverseJoinColumns = @JoinColumn(name = "Pizzas_id"))
    private List<Pizza> pizza;
    @ManyToMany
    @JoinTable(name = "pedidos_bebidas", joinColumns = @JoinColumn(name = "Pedidos_id"), inverseJoinColumns = @JoinColumn(name = "Bebidas_id"))
    private List<Bebida> bebida;
    private String caminhoImagem;
    private String descricao;
    private String valorTotal;
    private String tipoDePagamento, status;
    private Date data;
}
