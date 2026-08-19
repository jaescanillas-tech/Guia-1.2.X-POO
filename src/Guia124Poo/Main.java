import Guia124Poo.Auto;
import Guia124Poo.Conductor;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and Welcome!");

        Auto auto = new Auto("Celerio", "Suzuki", "Black", 2014, 12.5, "Car");

        List<String> Licencias = new ArrayList<>();
        Licencias.add("i");

        Conductor conductor = new Conductor("Juan Perez", "12.123.123.1", , auto);
    }
}