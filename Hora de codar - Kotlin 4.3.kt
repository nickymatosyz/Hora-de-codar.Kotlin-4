//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

//Crie uma array de frutas, exiba-a ao usuário e, em seguida, peça ao usuário para digitar
// o nome de uma das frutas.
//Caso a fruta esteja no array, remova-a e exiba a mensagem "Fruta foi retirada da lista".
//Peça novamente para o usuário digitar o nome de uma fruta para ser removida.
// /Sempre que o usuário procurar por uma fruta que não está no array exiba a mensagem
// "Fruta indisponível no nosso mercado".
//Quando o array não possuir mais itens dentro de si, escreva "Lista de compras finalizada".

    var lista = mutableListOf<String>("maça", "ameixa", "morango", "pitaya", "uva verde")


    while (lista.isNotEmpty()) {
        println("Essas são as frutas do nosso mercado: ")
        for (fruta in lista)
        { println(fruta)}

        println("Escolha uma das frutas do nosso mercado: ")
         var frutas = readln()

        if (frutas in lista)
        {lista.remove(frutas)
        println("Compra feita com sucesso!")}

        else {println("Fruta indisponível em nosso mercado.")}
    }
    print("Lista de compra finalizada!")

}