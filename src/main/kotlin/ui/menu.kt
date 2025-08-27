package org.example.ui

fun menu(){
    do {
        println("1 - cadastrar caixa Dagua")
        println("2 - editar caixa dagua")
        println("3 - listar caixas dagua")
        println("4 - exculir caixas dagua")
        println("0 - Sair")

        val opcao = readln().toInt()

        when (opcao){
            0 -> println("adeus amigo")
            1 -> println("1 - cadastrar caixa Dagua")
            2 -> println("2 - editar caixa dagua")
            3 -> println("3 - listar caixas dagua")
            4 ->  println("4 - exculir caixas dagua")
            else -> println("opção invalida")
        }
    }while (opcao != 0)

}