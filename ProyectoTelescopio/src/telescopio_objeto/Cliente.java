package telescopio_objeto;

import telescopio_clase.LocalizadorActual;

public class Cliente {

    public static void main(String[] args) {
        LocalizadorActual localizadorAntiguo = new LocalizadorActual();
        LocalizadorMesonesio locM = new AdaptadorActualesAMesonesias(localizadorAntiguo);

        locM.ubicarGranulos();
        locM.ubicarPlanares();
        locM.ubicarSemicuantos();
    }
}
