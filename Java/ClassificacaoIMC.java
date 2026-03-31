public class ClassificacaoIMC {

    // Professor, criei esse método para validar o nome do usuário.
    // Ele percorre cada caractere do nome e verifica se é letra ou espaço.
    // Caso o nome esteja vazio ou contenha números/símbolos, retorna false.
    static boolean nomeValido(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < nome.length(); i++) {
            char c = nome.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    // A altura já chega corrigida do main, então não preciso trato aqui
    static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    static String classificarMasculino(double imc) {
        String classificacao;
        if (imc >= 40) {
            classificacao = "Obesidade Mórbida";
        } else if (imc >= 30) {
            classificacao = "Obesidade Moderada";
        } else if (imc >= 25) {
            classificacao = "Obesidade Leve";
        } else if (imc >= 20) {
            classificacao = "Normal";
        } else {
            classificacao = "Abaixo do Normal";
        }
        return classificacao;
    }

    static String classificarFeminino(double imc) {
        String classificacao;
        if (imc >= 39) {
            classificacao = "Obesidade Mórbida";
        } else if (imc >= 29) {
            classificacao = "Obesidade Moderada";
        } else if (imc >= 24) {
            classificacao = "Obesidade Leve";
        } else if (imc >= 19) {
            classificacao = "Normal";
        } else {
            classificacao = "Abaixo do Normal";
        }
        return classificacao;
    }

    public static void main(String[] args) {

        // Usei um loop do-while para ficar pedindo o nome até o usuário digitar
        // um valor válido. Assim o programa não avança com um nome inválido como "4".
        String nome;
        do {
            nome = IO.readln("Informe seu nome: ");
            if (!nomeValido(nome)) {
                IO.println("Nome inválido! Digite apenas letras.");
            }
        } while (!nomeValido(nome));

        char genero = IO.readln("Informe seu gênero (M: masculino, F: feminino, N: prefiro não informar): ").charAt(0);

        double altura = Double.parseDouble(IO.readln("Informe sua altura (em metros): "));
        double peso = Double.parseDouble(IO.readln("Informe seu peso (em kg): "));

        //Aqui fiz uma validação, pois se o user esquecer o .
        if (altura > 3) {
            altura = altura / 100;
        }
        
        double imc = calcularIMC(peso, altura);

        String classificacao;
        String generoDescricao;

        switch (genero) {
            case 'M':
            case 'm':
                generoDescricao = "Masculino";
                classificacao = classificarMasculino(imc);
                break;
            case 'F':
            case 'f':
                generoDescricao = "Feminino";
                classificacao = classificarFeminino(imc);
                break;
            case 'N':
            case 'n':
                generoDescricao = "Não informado";
                classificacao = classificarFeminino(imc);
                break;
            default:
                
                generoDescricao = "Não reconhecido";
                classificacao = classificarFeminino(imc);
                break;
        }

        IO.println("Resultado: ");
        IO.println("Nome          : " + nome);
        IO.println("Gênero        : " + generoDescricao);
        IO.println("Altura        : " + String.format("%.2f", altura) + " m");
        IO.println("Peso          : " + String.format("%.2f", peso) + " kg");
        IO.println("IMC           : " + String.format("%.2f", imc));
        IO.println("Classificação : " + classificacao);
    }
}