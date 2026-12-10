package questao5;

public class AdaptadorFarenheitParaCelsiusObjectAdapter implements MedidorCelsiusIF {
    private final MedidorFarenheit medidor;
    public AdaptadorFarenheitParaCelsiusObjectAdapter(MedidorFarenheit medidor) {
        this.medidor = medidor;
    }
    @Override public double medirTemperatura() {
        return (medidor.getTemperaturaFarenheit() - 32) / 1.8;
    }
}
