package Guia124Poo;

public class Auto {
    private String model;
    private String marca;
    private String color;
    private int year;
    private double km;
    private String tipo;

    public Auto(String model, String marca, String color, int year, double km, String tipo) {
        this.model = model;
        this.marca = marca;
        this.color = color;
        this.year = year;
        this.km = km;
        this.tipo = tipo;
    }

    public String getModel() {
        if (model.toLowerCase(Locate.ROOT).equals("suzuki")) {
            this.model = "Suzuki";
        } else if (model.toLowerCase(Locate.ROOT).equals("mazda")) {
            this.model = "Mazda";
        } else if (model.toLowerCase(Locate.ROOT).equals("tesla")) {
            this.model = "Tesla";
        }
        return "";
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void avanzar(double distancia) {
        if(distancia > this.km && distancia < 0.0) {
        this.km = this.km + distancia;
        System.out.println("Avanzando: " + distancia +" km. Km totales: "+ this.km);
        }
    }
    public void retroceder(double distancia) {
        if(distancia < this.km && distancia > 0.0) {
            this.km = this.km - distancia;
            System.out.println("Retrocediendo: " + distancia + " km. Km totales: " + this.km);
        }
    }
}
