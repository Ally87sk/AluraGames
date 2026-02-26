package org.example

import com.google.gson.Gson
import org.example.modelo.InfoJogo
import org.example.modelo.Jogo
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers
import java.util.Scanner

fun main() {
    val leitura = Scanner(System.`in`)
    println("Digite o código do jogo para buscar:")
    val busca = leitura.nextLine()

    val endereco = "https://www.cheapshark.com/api/1.0/games?id=$busca"
    val client: HttpClient = HttpClient.newHttpClient()
    val request = HttpRequest.newBuilder().uri(URI.create(endereco)).build()

    val resultado = runCatching {
        val response = client.send(request, BodyHandlers.ofString())
        val json = response.body()

        val gson = Gson()
        val meuInfoJogo = gson.fromJson(json, InfoJogo::class.java)

        Jogo(
            meuInfoJogo.info.title,
            meuInfoJogo.info.thumb
        )
    }

    resultado.onSuccess { meuJogo ->
        println("Deseja inserir descrição personalizada? S/N")
        val opcao = leitura.nextLine()
        if (opcao.equals("s", true)) {
            println("Insira a descrição personalizada para o jogo:")
            var descricaoPersonalizada= leitura.nextLine()
            meuJogo?.descricao = descricaoPersonalizada
        } else {
            meuJogo?.descricao = meuJogo?.titulo
        }

        println(meuJogo)
    }

    resultado.onFailure {
        println("Jogo inexistente. Tente outro ID.")
    }

    resultado.onSuccess {
        println("busca realizada com sucesso!")
    }
}