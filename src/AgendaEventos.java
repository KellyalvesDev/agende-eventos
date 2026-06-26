import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Sistema de Agenda de Eventos Simples.
 *
 * Demonstra o uso de LocalDateTime, plusDays() e conversão entre fusos
 * horários usando ZoneId/ZonedDateTime.
 */
public class AgendaEventos {

    private static final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm (z)");

    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // Cria um evento agendado para a data e hora atuais (momento da execução)
        LocalDateTime dataAtual = LocalDateTime.now();

        Evento evento = new Evento("Reunião de Planejamento", dataAtual, DiaDaSemana.SEXTA);

        System.out.println("===== Evento criado =====");
        evento.exibirEvento();

        // Adiciona 5 dias à data do evento, usando plusDays()
        LocalDateTime novaData = evento.getDataHora().plusDays(5);
        evento.setDataHora(novaData);

        System.out.println("\n===== Após adicionar 5 dias (plusDays) =====");
        evento.exibirEvento();

        // Converte a data/hora do evento (que está no fuso "padrão" da JVM)
        // para o fuso de São Paulo (BRT) e para GMT, usando ZoneId
        ZoneId zonaSaoPaulo = ZoneId.of("America/Sao_Paulo");
        ZoneId zonaGMT = ZoneId.of("GMT");
        ZoneId zonaSistema = ZoneId.systemDefault();

        // Primeiro, associamos a data/hora ao fuso horário atual do sistema,
        // para então converter corretamente para os outros fusos
        ZonedDateTime dataComZonaOrigem = evento.getDataHora().atZone(zonaSistema);

        ZonedDateTime dataSaoPaulo = dataComZonaOrigem.withZoneSameInstant(zonaSaoPaulo);
        ZonedDateTime dataGMT = dataComZonaOrigem.withZoneSameInstant(zonaGMT);

        System.out.println("\n===== Conversão de fuso horário =====");
        System.out.println("Fuso horário do sistema: " + zonaSistema);
        System.out.println("Data/hora original (sistema): " + dataComZonaOrigem.format(FORMATADOR));
        System.out.println("Data/hora em São Paulo (BRT): " + dataSaoPaulo.format(FORMATADOR));
        System.out.println("Data/hora em GMT: " + dataGMT.format(FORMATADOR));
    }
}

