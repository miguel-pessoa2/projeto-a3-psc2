package org.example.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public Connection createConnection(){

        //alterar para a sua URL do mysql, se necessário
        String URL = "jdbc:mysql://localhost:3306/projetoa3";
        //alterar para o seu usuário no mysql
        String USER = "root";
        //alterar para a sua senha
        String PASSWORD = "274277mm";

        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch(SQLException exc){
            System.out.println("Erro ao criar conexão: " + exc.getMessage());
            return null;
        }
    }
}
