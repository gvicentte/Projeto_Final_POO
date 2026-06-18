package org.dao;

import org.model.*;
import org.util.ConexaoDB;

import java.sql.*;

public class VendaDAO {

    public void inserir(Venda venda) {

        String sqlVenda = "INSERT INTO venda(total, id_cliente) VALUES(?, ?)";
        String sqlItem = "INSERT INTO item_venda(quantidade, preco_unitario, id_venda, id_produto) VALUES(?,?,?,?)";
        String sqlEstoque = "UPDATE produto SET estoque = estoque - ? WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao()) {

            conn.setAutoCommit(false);

            PreparedStatement stmtVenda = conn.prepareStatement(sqlVenda, Statement.RETURN_GENERATED_KEYS);
            stmtVenda.setDouble(1, venda.getTotal());
            stmtVenda.setInt(2, venda.getCliente().getId());
            stmtVenda.executeUpdate();

            ResultSet rs = stmtVenda.getGeneratedKeys();
            rs.next();
            int idVenda = rs.getInt(1);

            for (ItemVenda item : venda.getItens()) {

                PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                stmtItem.setInt(1, item.getQuantidade());
                stmtItem.setDouble(2, item.getPrecoUnit());
                stmtItem.setInt(3, idVenda);
                stmtItem.setInt(4, item.getProduto().getId());
                stmtItem.executeUpdate();

                PreparedStatement stmtEstoque = conn.prepareStatement(sqlEstoque);
                stmtEstoque.setInt(1, item.getQuantidade());
                stmtEstoque.setInt(2, item.getProduto().getId());
                stmtEstoque.executeUpdate();
            }

            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}