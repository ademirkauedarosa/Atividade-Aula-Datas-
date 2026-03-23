package auladatas;
import java.time.LocalDate;
import java.time.Period;

public class Principal {

    public static void main(String[] args) {
        calcularIdade(10, 5, 2000);
    }

    public static void calcularIdade(int dia, int mes, int ano) {
        try {
            LocalDate dataNasc = LocalDate.of(ano, mes, dia);
            LocalDate hoje = LocalDate.now();

            Period periodo = Period.between(dataNasc, hoje);

            int anos = periodo.getYears();
            int meses = periodo.getMonths();
            int dias = periodo.getDays();

            System.out.println("Idade atual: " + anos + " anos, " + meses + " meses e " + dias + " dias.");

        } catch (Exception e) {
            System.out.println("Erro: A data informada e invalida.");
        }
    }
}