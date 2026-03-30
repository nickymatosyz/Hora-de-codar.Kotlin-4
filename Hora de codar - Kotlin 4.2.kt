//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
//Crie uma array de planetas que inclua "Terra", "Marte", "Plutão", "Vênus", "Júpiter",
// "Saturno"  e, em seguida, peça ao usuário para digitar o nome de um planeta.
//Verifique se o planeta que o usuário informou está na array e informe ao usuário.


    var lista = arrayListOf<String>("Terra", "Marte", "Plutão", "Vênus", "Júpiter", "Saturno")

    println("Digite o nome de um planeta: ")
    var planetas = readln()

    if (planetas in lista)
    {print("Este planeta está dentro da lista")}

    else {print("Este planeta não está dentro da lista: ")}
}