package Guia124Poo;
import java.util.List;

public class Conductor {
    private String name;
    private String run;
    private List<String> licencia;
    private Auto auto;

    public Conductor(String name, String run, List<String> licencia, Auto auto) {
        this.name = name;
        this.run = run;
        this.licencia = licencia;
        this.auto = auto;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) {
        this.run = run;
    }

    public List<String> getLicencia() {
        return licencia;
    }

    public void setLicencia(List<String> licencia) {
        this.licencia = licencia;
    }

    public Auto getAuto() {
        return auto;
    }

    public void setAuto(Auto auto) {
        this.auto = auto;
    }

    public void agregarLicencia(String licencia){
        this.licencia.add(licencia);
    }
    public void eliminarLicencia(String licencia){
        this.licencia.remove(licencia);
    }
    public void agregarAuto(Auto auto){
        this.auto = auto;
    }
}
