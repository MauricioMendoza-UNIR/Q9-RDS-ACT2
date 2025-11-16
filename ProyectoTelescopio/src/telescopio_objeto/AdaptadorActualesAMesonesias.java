package telescopio_objeto;

import telescopio_clase.LocalizadorActual;

public class AdaptadorActualesAMesonesias implements LocalizadorMesonesio {

    private LocalizadorActual locActual;

    public AdaptadorActualesAMesonesias(LocalizadorActual locActual) {
        this.locActual = locActual;
    }

    @Override
    public void ubicarGranulos() {
        System.out.println("Localizador Mesonesio: inicio de ubicación de granulos ==========>");
        locActual.ajustarAlfas();
        System.out.println("Localizador Mesonesio: Ajuste de los parámetros alfas ajustados para completar los gránulos");
        System.out.println("<========== Localizador Mesonesio: fin de ubicación de granulos");
    }

    @Override
    public void ubicarPlanares() {
        System.out.println("Localizador Mesonesio: inicio de ubicación de planares ==========>");
        locActual.ajustarGammas();
        System.out.println("Localizador Mesonesio: Ajuste de los parámetros gammas ajustados para completar las planares con alfas");
        locActual.ajustarAlfas();
        System.out.println("<========== Localizador Mesonesio: fin de ubicación de planares");
    }

    @Override
    public void ubicarSemicuantos() {
        System.out.println("Localizador Mesonesio: inicio de ubicación de semicuantos ==========>");
        locActual.ajustarGammas();
        System.out.println("Localizador Mesonesio: Ajuste de los parámetros gammas ajustados para completar los semicuantos");
        System.out.println("<========== Localizador Mesonesio: Fin de ubicando de semicuantos");
    }
}
