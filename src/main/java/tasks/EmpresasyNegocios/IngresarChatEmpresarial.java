package tasks.EmpresasyNegocios;

import interactions.Scroll.Scroll;
import interactions.Scroll.ScrollHorizontalCoordenadas;
import interactions.wait.WaitFor;
import models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import utils.EvidenciaUtils;
import utils.TestDataProvider;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static userinterfaces.EmpresasNegociosPage.VER_MAS_OFCN;

public class IngresarChatEmpresarial implements Task {
    private final User user = TestDataProvider.getRealUser();
    private static final String paso1 = "Ingresar a otras fucionales";
    private static final String paso2 = "Validar opciones otras fucionales";


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),
                Scroll.scrollUnaVista(),

                ScrollHorizontalCoordenadas.desde(533, 770,300,770)
        );
        EvidenciaUtils.registrarCaptura(paso1);

        actor.attemptsTo(
                Click.on(VER_MAS_OFCN),
                WaitFor.aTime(3000)
        );
        EvidenciaUtils.registrarCaptura(paso2);
    }
    public static Performable ingresarChatEmpresarial() {
        return instrumented(IngresarChatEmpresarial.class);
    }


}
