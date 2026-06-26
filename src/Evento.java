import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe que representa um evento agendado na agenda.
 */
public class Evento {

    private String nome;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;

    // Formato de exibição: dia/mês/ano hora:minuto
    private static final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Construtor: recebe nome do evento, data/hora e o dia da semana
    public Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public String getNome() {
        return nome;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public DiaDaSemana getDiaDaSemana() {
        return diaDaSemana;
    }

    // Imprime os detalhes do evento: nome, data e hora
    public void exibirEvento() {
        System.out.println("Evento: " + nome
                + " | Data e hora: " + dataHora.format(FORMATADOR)
                + " | Dia da semana: " + diaDaSemana);
    }
}
