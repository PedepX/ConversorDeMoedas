package ConversorDeMoedas

fun converter(valorEmReais: Double, cotacao: Double): Double {
    return valorEmReais / cotacao
}

fun main() {
    println("Digite o valor em reais:")
    val valor = readln().replace(",", ".").toDoubleOrNull()

    if (valor == null || valor <= 0) {
        println("Erro: digite um valor válido, maior que zero!")
        return
    }

    println("Escolha a moeda de destino (dolar, euro ou libra):")
    val moeda = readln().trim().lowercase()

    val cotacao = when (moeda) {
        "dolar", "dólar" -> 5.00
        "euro" -> 5.50
        "libra" -> 6.50
        else -> {
            println("Erro: moeda inválida!")
            return
        }
    }

    val simbolo = when (moeda) {
        "dolar", "dólar" -> "US$"
        "euro" -> "€"
        else -> "£"
    }

    val convertido = converter(valor, cotacao)

    val valorFormatado = "%.2f".format(valor).replace(".", ",")
    val convertidoFormatado = "%.2f".format(convertido).replace(".", ",")

    println("R$ $valorFormatado equivalem a $simbolo $convertidoFormatado")

    if (convertido > 1000) {
        println("Atenção: esta operação exige documentação adicional")
    }
}