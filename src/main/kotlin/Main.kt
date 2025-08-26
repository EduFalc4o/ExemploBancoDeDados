package org.example

import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet

fun main() {
    val url ="jdbc:postgresql://localhost:5432/aula";
    val user ="postgres";
    val senha ="postgres";

    try {
        val conexao: Connection = DriverManager.getConnection(url, user, senha)
        println("Deu Certo")

        val salvar = "INSERT INTO pessoa (id, cpf, nome)" +
        "VALUES	(2,'000.000.000-00', 'teste da silva')"

        val atualizar =  "UPDATE pessoa SET cpf 000.000.000-10 WHERE id = 2"
        val excluir =

        val salvarBanco = conexao.createStatement().execute(salvar)

        val query : ResultSet = conexao.createStatement().executeQuery("" +
        "SELECT * FROM pessoa")

        while (query.next()){
            val informacao = query.getString("nome")
        println(informacao)}

        query.close()
        conexao.close()

    }catch (e: Exception){
        e.printStackTrace()

    }



}

