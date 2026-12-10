package questao5;

public class Main {
    public static void main(String[] args) {
        MedidorCelsiusIF porObjeto = new AdaptadorFarenheitParaCelsiusObjectAdapter(new MedidorFarenheit());
        MedidorCelsiusIF porClasse = new AdaptadorFarenheitParaCelsiusClassAdapter();
        System.out.printf("Adaptador de objeto: %.2f °C%n", porObjeto.medirTemperatura());
        System.out.printf("Adaptador de classe: %.2f °C%n", porClasse.medirTemperatura());
    }
}
