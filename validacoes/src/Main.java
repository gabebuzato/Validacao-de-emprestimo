void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Digite o seu nome: ");
    String nome = input.nextLine();
    System.out.println("Digite a sua idade: ");
    int idade = input.nextInt();
    System.out.println("Digite a sua renda total mensal: ");
    double renda = input.nextDouble();
    System.out.println("Digite o valor do empréstimo a ser solicitado: ");
    double valorSolicitado = input.nextDouble();
    System.out.println("Digite o seu tempo de emprego (em meses): ");
    double tempoEmprego = input.nextDouble();
    input.nextLine();
    System.out.println(" Possui alguma restrição em seu nome? (sim/não) ");
    String restricao = input.nextLine();

    if (nome.isBlank()){
        System.out.println("nome vazio");
    } else if (idade <= 0) {
        System.out.println("Dado inválido");
    }
    else if (idade < 18) {
        System.out.println("cliente menor de idade");
    }  else if (renda <= 0) {
        System.out.println("renda negativa ou igual a zero");
    } else if (valorSolicitado <= 0) {
        System.out.println("valor solicitado negativo ou igual a zero");
    } else if (valorSolicitado > renda * 12) {
        System.out.println("valor solicitado acima do permitido");
    } else if ( tempoEmprego < 0) {
        System.out.println("Dado inválido");
    } else if (tempoEmprego < 6) {
        System.out.println("tempo de emprego insuficiente");
    }  else if (restricao.equalsIgnoreCase("sim")) {
        System.out.println("Empréstimo não aprovado por restrição no nome do cliente");
    } else if (!restricao.equalsIgnoreCase("não")) {
        System.out.println("Dado inválido, responda sim ou não");
    } else{
        System.out.println("Empréstimo aprovado com sucesso!");
    }


}
