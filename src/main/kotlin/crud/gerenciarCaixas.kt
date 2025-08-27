package org.example.crud

import org.example.enumeradores.Material

fun cadastrarCaixa(){

    println("Escolha o material do qual a caixa é composta:")
    println("1 - Plástico")
    println("2 - PVC")
    println("3 - Metal")
    println("4 - Argamassa")
    val opcao = readln().toInt()
    var material : Material
    when(opcao){
        1->material = Material.FINANCEIRO
        2->material = Material.LOGISTICA
        3->material = Material.ADMINISTRACAO
        4->material = Material.MONTAGEM
        else -> material = Material.FINANCEIRO
    }

    println("Capacidade da Caixa:")
    // val opcao = readln().toInt()
    var capacidade : Double
    when(opcao){
        1->capacidade = 200.0
        2->capacidade = 500.0
        3->capacidade = 1000.0
    }

}

fun editarCaixa(){

}

fun listarCaixas(){

}

fun excluirCaixa(){

}