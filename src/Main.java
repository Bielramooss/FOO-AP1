
void main() {
    Bateria bateria = new Bateria(60, 4000);
    Celular celular = new Celular("Iphone", "14", bateria);

    celular.carregarCelular();
    celular.usarCelular(100);

    celular.carregarCelular();
    celular.usarCelular(20);

    celular.usarCelular(-10);

    celular.usarCelular(90);

    System.out.println(celular);

}
