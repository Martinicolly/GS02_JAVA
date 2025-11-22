package br.com.fiap.excecoes;

public class ExcecoesProjeto extends Exception {

    public ExcecoesProjeto() {
        super();
    }

    public ExcecoesProjeto(Exception e) {
        super(e);

        String tipoErro = e.getClass().toString();

        if (tipoErro.equals("class java.lang.ClassNotFoundException")) {
            System.out.println("\n ⚠ ERRO: Driver do banco de dados não encontrado!");
            System.out.println(" → Verifique se a biblioteca JDBC foi adicionada corretamente ao projeto.\n");
            e.printStackTrace();

        } else if (tipoErro.equals("class java.sql.SQLException")) {
            System.out.println("\n ❌ ERRO DE SQL – Falha ao executar operação no banco de dados!");
            System.out.println(" → Possíveis causas:");
            System.out.println("   - Credenciais incorretas");
            System.out.println("   - Banco de dados inacessível");
            System.out.println("   - Falha no comando SQL\n");
            e.printStackTrace();

        } else if (tipoErro.equals("class java.lang.NullPointerException")) {
            System.out.println("\n ❗ ERRO: Tentativa de acessar um objeto nulo!");
            System.out.println(" → Verifique se variáveis, conexões ou objetos foram inicializados.\n");
            e.printStackTrace();

        } else if (tipoErro.equals("class java.lang.NumberFormatException")) {
            System.out.println("\n ⚠ ERRO: Falha ao converter valores numéricos!");
            System.out.println(" → Verifique campos que recebem números, como IDs e valores.\n");
            e.printStackTrace();

        } else {
            System.out.println("\n ⚠ ERRO DESCONHECIDO NO SISTEMA!");
            System.out.println(" → Consulte o stack trace abaixo para detalhes:\n");
            e.printStackTrace();
        }
    }

    public ExcecoesProjeto(String mensagem) {
        super(mensagem);
        System.out.println("\nERRO DE SISTEMA: " + mensagem + "\n");
    }
}

