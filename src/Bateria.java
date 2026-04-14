public class Bateria {
    private Integer porcentagematual;
    private Integer capacidademAh;

    public Bateria() {
        this.porcentagematual = 60;
    }

    public Bateria(Integer porcentagematual, Integer capacidademAh) {
        this.porcentagematual = porcentagematual;
        this.capacidademAh = capacidademAh;
    }

    public Integer getCapacidademAh() {
        return capacidademAh;
    }

    public void setCapacidademAh(Integer capacidademAh) {
        this.capacidademAh = capacidademAh;
    }

    public Integer getPorcentagematual() {
        return porcentagematual;
    }

    public void setPorcentagematual(Integer porcentagematual) {
        this.porcentagematual = porcentagematual;
    }

    @Override
    public String toString() {
        return "Bateria{" +
                "porcentagematual=" + porcentagematual +
                ", capacidademAh=" + capacidademAh +
                '}';
    }

    public void carregarBateria() {
        this.porcentagematual = 100;
    }

    public void gastarBateria(int consumo){
        if (consumo >= this.porcentagematual) {
            this.porcentagematual = 0;
            System.out.println("A bateria está descarregada");
        } else if (consumo < 0){
            System.out.println("Não é permitido consumo negativo");
        } else{
            this.porcentagematual -= consumo;
        }

    }





}
