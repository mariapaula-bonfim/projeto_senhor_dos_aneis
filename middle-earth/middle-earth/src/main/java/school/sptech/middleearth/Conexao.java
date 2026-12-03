package school.sptech.middleearth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Responsável por abrir conexões com o MySQL.
 *
 * Ajuste URL, USUARIO e SENHA abaixo conforme o seu MySQL.
 * Opcionalmente, é possível usar as variáveis de ambiente
 * DB_URL, DB_USUARIO e DB_SENHA (assim a senha não fica no código).
 */
public class Conexao {

    private static final String URL = lerConfiguracao("DB_URL",
            "jdbc:mysql://localhost:3306/middle_earth?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8");
    private static final String USUARIO = lerConfiguracao("DB_USUARIO", "root");
    private static final String SENHA = lerConfiguracao("DB_SENHA", "Kiarabonfim2107!");

    private Conexao() {
        // classe utilitária: não deve ser instanciada
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    private static String lerConfiguracao(String variavel, String valorPadrao) {
        String valor = System.getenv(variavel);
        return (valor == null || valor.isBlank()) ? valorPadrao : valor;
    }
}
