package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/loja_naturais"
            + "?sslMode=DISABLED&allowPublicKeyRetrieval=true&serverTimezone=UTC"
            + "&useUnicode=true&characterEncoding=UTF-8&connectTimeout=5000";
    private static final String USU = "root";
    private static final String SEN = "";

    private Conexao() {
    }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USU, SEN);
    }

    public static void fechar(Connection con) {
        if(con != null){
            try{
                con.close();
            }catch(SQLException ex){
                System.err.println("Erro ao fechar a conexão: " + ex.getMessage());
            }
        }
    }

    public static String descreverErro(SQLException ex) {
        int cod = ex.getErrorCode();
        String est = ex.getSQLState() == null ? "" : ex.getSQLState();
        if(cod == 1045){
            return "Usuário ou senha do MySQL incorretos.\nConfira as constantes USU e SEN na classe Conexao.";
        }
        if(cod == 1049){
            return "O banco de dados 'loja_naturais' não existe.\nExecute o script loja_naturais.sql no MySQL.";
        }
        if(cod == 1146){
            return "A tabela 'produtos' não existe.\nExecute o script loja_naturais.sql no MySQL.";
        }
        if(est.startsWith("08")){
            return "Não foi possível se comunicar com o MySQL.\nVerifique se o servidor está em execução na porta 3306\ne se o Maven baixou a dependência mysql-connector-j (Clean and Build).";
        }
        return ex.getMessage();
    }
}
