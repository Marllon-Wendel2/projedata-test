package com.example.demo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.classes.Funcionario;

@SpringBootApplication
public class TestPraticoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestPraticoApplication.class, args);

		List<Funcionario> funcionarios = insertFuncionario();

		funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

		funcionarios.forEach(System.out::println);

		funcionarios = inscrement10Percent(funcionarios);

		System.out.println();
		System.err.println("SALARIOS ATUALIZADOS: ");
		System.out.println();

		funcionarios.forEach(System.out::println);

		System.out.println();
		System.err.println("Agrupando por função");
		System.out.println();

		Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
        .collect(Collectors.groupingBy(Funcionario::getFuncao));

		funcionariosPorFuncao.forEach((funcao, lista) -> {
			System.out.println("Função: " + funcao);
			lista.forEach(f -> System.out.println("  " + f));
			System.out.println();
		});

		int[] mesesSelecionados = {10, 12};
		printAniversariantes(funcionarios, mesesSelecionados);
		printFuncionarioMaisVelho(funcionarios);
		printFuncionariosOrdemAlfabetica(funcionarios);
		printTotalSalarios(funcionarios);
		printSalariosMinimos(funcionarios);
	}

	static public List<Funcionario> insertFuncionario() {
		List<Funcionario> funcionarios = new ArrayList<>();

		funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

		return funcionarios;
	}

	static public List<Funcionario> inscrement10Percent(List<Funcionario> funcionarios) {
		for (Funcionario f : funcionarios) {
			BigDecimal aumento = f.getSalario().multiply(new BigDecimal("0.10"));

			f.setSalario(f.getSalario().add(aumento));
		}
		return funcionarios;
	}

	static public void printAniversariantes(List<Funcionario> funcionarios, int[] meses) {
		System.out.println();
		System.err.println("Funcionários que fazem aniversário nos meses selecionados:");
		System.out.println();

		funcionarios.stream()
				.filter(f -> Arrays.stream(meses)
						.anyMatch(m -> m == f.getDataNascimentoDate().getMonthValue()))
				.forEach(f -> System.out.println(f));
	}

	static public void printFuncionarioMaisVelho(List<Funcionario> funcionarios) {
		System.out.println();
		System.err.println("Funcionário com a maior idade:");
		System.out.println();

		funcionarios.stream()
				.min(Comparator.comparing(Funcionario::getDataNascimentoDate))
				.ifPresent(f -> {
					int idade = Period.between(f.getDataNascimentoDate(), LocalDate.now()).getYears();
					System.out.println(f.getNome() + " - Idade: " + idade + " anos");
				});
	}

	static public void printFuncionariosOrdemAlfabetica(List<Funcionario> funcionarios) {
    System.out.println();
    System.err.println("Funcionários em ordem alfabética:");
    System.out.println();

    funcionarios.stream()
            .sorted(Comparator.comparing(Funcionario::getNome))
            .forEach(f -> System.out.println(f));
	}

	static public void printTotalSalarios(List<Funcionario> funcionarios) {
		System.out.println();
		System.err.println("Total dos salários:");
		System.out.println();

		BigDecimal total = funcionarios.stream()
				.map(Funcionario::getSalario)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		NumberFormat moneyFormatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
		System.out.println(moneyFormatter.format(total));
	}

	static public void printSalariosMinimos(List<Funcionario> funcionarios) {
		System.out.println();
		System.err.println("Salários mínimos de cada funcionário:");
		System.out.println();

		BigDecimal salarioMinimo = new BigDecimal("1212.00");
		// NumberFormat moneyFormatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

		for (Funcionario f : funcionarios) {
			BigDecimal quantidade = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
			System.out.println(f.getNome() + " ganha " + quantidade + " salários mínimos");
		}
	}
}
