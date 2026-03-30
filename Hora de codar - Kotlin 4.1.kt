//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

//Crie um programa onde o usuário possa cadastrar estudantes sem limites, e, em seguida,
// Se o usuário digitar "PARE" o programa deve exibir a quantidade de estudantes cadastrados
// e a lista com cada um deles.

    var nome = String()
    var lista = mutableListOf<String>()

    while (true)
    {println("Digite o nome de um novo estudante, ou escreva 'pare' para finalizar.")
    nome = readln().lowercase()

    if(nome == "pare")
    {break}

        lista.add(nome)
    }

    println("A quantidade de estudantes cadastrados são: ${lista.size}")
    println("Os estudantes cadastrados são:")

    for (nome in lista)
    {println(nome)}
}