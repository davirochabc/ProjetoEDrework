package entities;
import java.util.LinkedList;

public class ClinicaMedica {
    private LinkedList<Medico> catalogo = new LinkedList<>();

    public void addMedico(Medico m) { catalogo.add(m); }


    public Medico buscarCRM(int crm) {
        return catalogo.stream().filter(m -> m.getCrm() == crm).findFirst().orElse(null);
    }

    public void imprimirCatalogo() {
        catalogo.forEach(System.out::println);
    }
}