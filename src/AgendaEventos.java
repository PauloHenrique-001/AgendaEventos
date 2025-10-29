import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AgendaEventos {

    private final Map<LocalDate, Evento> eventosMap;

    public AgendaEventos() {
        this.eventosMap = new HashMap<>();
    }

    public void adicionarEvento(LocalDate data, String nome, String atracao){
        eventosMap.put(data, new Evento(nome, atracao));
    }

    public void exibirAgenda(){
        System.out.println(new TreeMap<>(eventosMap));
    }

    public void obterProximoEvento(){
        LocalDate dataAtual = LocalDate.now();
        TreeMap<LocalDate, Evento> eventos = new TreeMap<>(eventosMap);

        LocalDate proximaData = null;
        Evento proximoEvento = null;
        for (Map.Entry<LocalDate, Evento> entry : eventos.entrySet()){
            if(!entry.getKey().isBefore(dataAtual)){
                proximaData = entry.getKey();
                proximoEvento = entry.getValue();
                System.out.println("O próximo evento: "+proximoEvento+" acontecerá na data: "+proximaData);
                break;
            }
        }

        if(proximoEvento == null){
            System.out.println("Não há próximos eventos marcados");
        }

    }

}
