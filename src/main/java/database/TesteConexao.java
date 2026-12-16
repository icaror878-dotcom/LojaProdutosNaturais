package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class TesteConexao {

    public static void main(String[] args) {
        Connection con = null;
        try{
            con = Conexao.conectar();
            int qtd = contarProdutos(con);
            JOptionPane.showMessageDialog(null,
                    "Conexão realizada com sucesso!\nBanco: " + con.getCatalog()
                    + "\nProdutos cadastrados: " + qtd,
                    "Teste de conexão", JOptionPane.INFORMATION_MESSAGE);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null,
                    "Falha na comunicação com o banco de dados.\n\n" + Conexao.descreverErro(ex),
                    "Erro de conexão", JOptionPane.ERROR_MESSAGE);
        }finally{
            Conexao.fechar(con);
        }
    }

    private static int contarProdutos(Connection con) throws SQLException {
        try(Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM produtos")){
            rs.next();
            return rs.getInt(1);
        }
    }
}
