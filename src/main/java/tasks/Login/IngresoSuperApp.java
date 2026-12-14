package tasks.Login;

import static interactions.Click.ClickElementByText.clickElementByText;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotPresent;
import static userinterfaces.LoginPage.*;
import static utils.Constants.*;

import interactions.Click.ClickElementByText;
import interactions.Click.ClickTextoQueContengaX;
import interactions.comunes.Atras;
import interactions.validations.ValidarTextoQueContengaX;
import interactions.wait.WaitElement;
import interactions.wait.WaitFor;
import java.util.List;

import interactions.wait.WaitForResponse;
import models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Presence;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.AndroidObject;
import utils.EvidenciaUtils;
import utils.ReparacionApp;
import utils.TestDataProvider;

public class IngresoSuperApp implements Task {

  private final User user = TestDataProvider.getRealUser();
  private static final String paso = "Login exitoso a la Super App";

  @Override
  public <T extends Actor> void performAs(T actor) {

    if (isVisibleFast(actor, LBL_ZONA_INVITADOS_INICIO)) {
      EvidenciaUtils.registrarCaptura("Aparece modal de zona invitados al inicio");
      actor.attemptsTo(
              clickElementByText("Continuar"),
              WaitFor.aTime(6500),
              WaitForResponse.withText("Iniciar sesión")
      );
    }
    // Manejo del popup de sesión abierta en otro dispositivo
    if (isVisibleFast(actor, LBL_SESION_ABIERTA)) {
      actor.attemptsTo(clickElementByText(CONTINUAR), WaitFor.aTime(6000), WaitForResponse.withText("Iniciar sesión"));
    }

    if (isVisible(actor, LBL_TUS_SERVICIOS_FAVORITOS)) {
      String encabezado = LBL_TUS_SERVICIOS_FAVORITOS.resolveFor(actor).getText();

      if (encabezado.contains("Tus servicios favoritos")) {
        // Ya logueado, solo capturas
        EvidenciaUtils.registrarCaptura("Usuario ya tiene sesión iniciada");
        return;
      }
      if (encabezado.contains("Te puede interesar")) {
        // Usuario sin login, se continúa con flujo
        EvidenciaUtils.registrarCaptura("Usuario sin sesión, se inicia login");
      }
    }

    // 2. Elegir la ruta según prioridad
    if (isVisible(actor, LBL_SESION_CERRADA_POR_SEGURIDAD)) {
      EvidenciaUtils.registrarCaptura("Ruta: sesión cerrada por seguridad detectada");
      clickAceptarSesion(actor);
      WaitFor.aTime(15000);
      ValidarTextoQueContengaX.porTiempo(INICIAR_SESION, 120);
      if (!repararSiInicioAtascado(actor)) {
        loginViaIniciar(actor);
      }

    } else if (isVisible(actor, LBL_INICIAR_SESION)) {
      EvidenciaUtils.registrarCaptura("Ruta: botón iniciar sesión visible");
      actor.attemptsTo(Click.on(LBL_INICIAR_SESION));
      if (!repararSiInicioAtascado(actor)) {
        loginViaIniciar(actor);
      }

    } else if (isVisible(actor, LBL_CLARO_EMPRESAS_INICIO)) {
      EvidenciaUtils.registrarCaptura("Ruta: inicia en pantalla Claro Empresas");
      actor.attemptsTo(
              clickElementByText("Iniciar sesión"),
              WaitFor.aTime(3000)
      );
      if (!repararSiInicioAtascado(actor)) {
        loginViaIniciar(actor);
      }

    } else if (isVisible(actor, LBL_NOS_ALEGRA_TENERTE_DE_VUELTA)) {
      EvidenciaUtils.registrarCaptura("Ruta: mensaje de bienvenida detectado");
      loginViaIniciar(actor);

    } else if (isVisible(actor, BTN_OTROS_METODOS_INGRESO) && isValidEmail(user.getEmail())) {
      EvidenciaUtils.registrarCaptura("Ruta: otros métodos + email válido");
      loginConEmail(actor);

    } else if (isVisible(actor, TXT_USERNAME) && isValidCedula(user.getCedula())) {
      EvidenciaUtils.registrarCaptura("Ruta: campo usuario visible + cédula válida");
      loginConCedula(actor);

    } else if (!repararSiInicioAtascado(actor)) {
      EvidenciaUtils.registrarCaptura("Ruta: fallback - login desde cero completo");
      loginDesdeCeroCompleto(actor);
    }


   //CUando inicia sesion ya no esta disponible la opcion de "Mundo Claro"
    // actor.attemptsTo(clickElementByText(MUNDO_CLARO),WaitFor.aTime(5000));
  // 3. Validación final de que el login fue exitoso
    actor.attemptsTo(ValidarTextoQueContengaX.porTiempo(TUS_SERVICIOS_FAVORITOS,4));
    EvidenciaUtils.registrarCaptura(paso);
  }

  /** Segundos que se le dan al Inicio para cargar antes de darlo por atascado. */
  private static final int SEGUNDOS_ESPERA_INICIO = 45;

  /**
   * Si el Inicio se quedó cargando sin fin (pasa en el OPPO A80 5G)
   * borra los datos de la app y hace el ingreso desde cero. Devuelve true si tuvo que repararla.
   */
  private <T extends Actor> boolean repararSiInicioAtascado(T actor) {
    if (!ReparacionApp.inicioAtascado(SEGUNDOS_ESPERA_INICIO)) {
      return false;
    }
    EvidenciaUtils.registrarCaptura(
        "Inicio atascado cargando: se borran los datos de la app y se ingresa desde cero");
    ReparacionApp.borrarDatosYRelanzar();
    ReparacionApp.atenderPantallasIniciales(90);
    EvidenciaUtils.registrarCaptura("App con datos borrados: el Inicio volvió a cargar");
    // Con los datos borrados la app ya no recuerda al usuario: Iniciar sesión → deslizar a
    // Empresas → correo y contraseña (loginConEmail). loginDesdeCero va por "Otros métodos de
    // ingreso", que en la versión 18.8.1 abre la hoja PIN / Correo electrónico.
    if (isVisibleFast(actor, LBL_INICIAR_SESION)) {
      actor.attemptsTo(Click.on(LBL_INICIAR_SESION), WaitFor.aTime(5000));
    }
    loginConEmail(actor);
    return true;
  }

  /** Ruta común para iniciar sesión + validar login. */
  private <T extends Actor> void loginViaIniciar(T actor) {
    iniciarSesion(actor);
    validarLogin(actor);
  }

  private boolean isValidEmail(String email) {
    return email != null && !email.trim().isEmpty();
  }

  private boolean isValidCedula(String cedula) {
    return cedula != null && !cedula.trim().isEmpty();
  }

  private <T extends Actor> void loginConEmail(T actor) {
    actor.attemptsTo(
        Click.on(INGRESAR_EMPREZA),
        clickElementByText(CORREO_ELECTRONICO),
        WaitElement.isEnable(TXT_USERNAME),
        Enter.theValue(user.getEmail()).into(TXT_USERNAME),
        clickElementByText(CONTINUAR),
        Enter.theValue(user.getPassword()).into(TXT_PASSWORD),
        clickElementByText(CONTINUAR),
        WaitUntil.the(LOADING_ESPERA_UN_MOMENTO, isNotPresent()).forNoMoreThan(150).seconds());
    validarLogin(actor);
  }

  private <T extends Actor> void loginConCedula(T actor) {
    actor.attemptsTo(
        Enter.theValue(user.getCedula()).into(TXT_USERNAME),
        clickElementByText(CONTINUAR),
        Enter.theValue(user.getPassword()).into(TXT_PASSWORD),
        clickElementByText(CONTINUAR),
        WaitUntil.the(LOADING_ESPERA_UN_MOMENTO, isNotPresent()).forNoMoreThan(150).seconds());
    validarLogin(actor);
  }

  private <T extends Actor> void loginDesdeCeroCompleto(T actor) {
    aceptarPermisosIniciales(actor);
    loginDesdeCero(actor);
    validarLogin(actor);
  }

  private <T extends Actor> void SesiónCerradaPorSeguridad(T actor) {
    actor.attemptsTo(

           // Click.on(INGRESAR_EMPREZA),
        clickElementByText(CONTINUAR),
        Enter.theValue(user.getPassword()).into(TXT_PASSWORD),
        clickElementByText(CONTINUAR),
        WaitUntil.the(LOADING_ESPERA_UN_MOMENTO, isNotPresent()).forNoMoreThan(150).seconds());
  }

  private <T extends Actor> void iniciarSesion(T actor) {
    actor.attemptsTo(ValidarTextoQueContengaX.porTiempo("Te damos la bienvenida a Mi Claro",120));
    if (isVisible(actor, LBL_INICIAR_SESION)) {
      actor.attemptsTo(ClickTextoQueContengaX.elTextoContiene(INICIAR_SESION),
              WaitFor.aTime(15000));
    }

    if (isVisible(actor, BTN_CONTINUAR)) {
      actor.attemptsTo(
           //   Click.on(INGRESAR_EMPREZA),
          ClickTextoQueContengaX.elTextoContiene(CONTINUAR),
          Enter.theValue(user.getPassword()).into(TXT_PASSWORD),
          clickElementByText(CONTINUAR),
          WaitUntil.the(LOADING_ESPERA_UN_MOMENTO, isNotPresent()).forNoMoreThan(150).seconds(),
              WaitForResponse.withText(TUS_SERVICIOS_FAVORITOS)
      );

    } else {
      loginConEmail(actor);
    }
  }

  private <T extends Actor> void clickAceptarSesion(T actor) {
    if (isVisible(actor, BTN_ACEPTAR)) {
      actor.attemptsTo(clickElementByText(ACEPTAR));
    } else {
      actor.attemptsTo(clickElementByText(ACEPTAR_2));
    }
  }

  private <T extends Actor> void aceptarPermisosIniciales(T actor) {
    clickSiExiste(actor, BTN_PERMISO_UBICACION, MIENTRAS_APP_ESTA_EN_USO);
    clickSiExiste(actor, BTN_ACEPTAR_PERMISO, ACEPTAR_2);
    clickSiExiste(actor, SMS_PERMISO_LLAMADAS, NO_PERMITIR);
    clickSiExiste(actor, SMS_PERMISO_NOTIFICACIONES, NO_PERMITIR);
    clickSiExiste(actor, BTN_OMITIR, OMITIR);
    clickSiExisteCheckboxYContinuar(actor, LBL_BIENVENIDA, CHECK_TC, CONTINUAR);
    clickSiExiste(actor, TXT_AUTORIZACION_VELOCIDAD, ACEPTAR_2);
  }

  private <T extends Actor> void loginDesdeCero(T actor) {
    actor.attemptsTo(clickElementByText(INICIAR_SESION));

    ValidarTextoQueContengaX.elTextoContiene(VERSION);
    if (isValidEmail(user.getEmail())) {
      actor.attemptsTo(
          clickElementByText(OTROS_METODOS_DE_INGRESO),
          clickElementByText(CORREO_ELECTRONICO),
          WaitElement.isEnable(TXT_USERNAME),
          Enter.theValue(user.getEmail()).into(TXT_USERNAME));
    } else {
      actor.attemptsTo(
          WaitElement.isEnable(TXT_USERNAME), Enter.theValue(user.getCedula()).into(TXT_USERNAME));
    }

    try {
      actor.attemptsTo(clickElementByText(CONTINUAR));
    } catch (Exception e) {
      // No existe CONTINUAR → continúa el flujo normal
    }
    actor.attemptsTo(
            Enter.theValue(user.getPassword()).into(TXT_PASSWORD),
            clickElementByText(CONTINUAR),
            WaitUntil.the(LOADING_ESPERA_UN_MOMENTO, isNotPresent()).forNoMoreThan(150).seconds(),
            WaitForResponse.withText(TUS_SERVICIOS_FAVORITOS)
    );
  }

  private <T extends Actor> void validarLogin(T actor) {
    // Primer ingreso tras borrar los datos: carrusel de bienvenida con "Omitir".
    ReparacionApp.omitirBienvenidaTrasIngreso(60);

    // Si ya está logueado, no continuar
    if (isUserAlreadyLoggedIn(actor)) {
      return;
    }

    maybeAceptarTerminos(actor);
    maybeManejarSesionAbierta(actor);
    maybeManejarBiometrico(actor);
    maybePermisoNotificaciones(actor);
    maybeAutorizarVelocidad(actor);

    maybeManejarZonaInvitados(actor);
    //Ya no ingresa por MUNDO CLARO
    // actor.attemptsTo(clickElementByText(MUNDO_CLARO),WaitFor.aTime(2000));

    // Validación final del login exitoso
    actor.attemptsTo(ValidarTextoQueContengaX.porTiempo(TUS_SERVICIOS_FAVORITOS,3),
            WaitForResponse.withText(TUS_SERVICIOS_FAVORITOS));
  }

  private <T extends Actor> void maybeAceptarTerminos(T actor) {
    if (isVisibleFast(actor, LBL_TERMINOS_Y_CONDICIONES)) {
      actor.attemptsTo(
          Click.on(CHECK_TERMINOS_Y_CONDICIONES), clickElementByText(CONTINUAR));
    }
  }

  private <T extends Actor> void maybeManejarSesionAbierta(T actor) {
    if (isVisibleFast(actor, LBL_SESION_ABIERTA)) {
      actor.attemptsTo(clickElementByText(CONTINUAR), WaitFor.aTime(6000));
    }
  }

  private <T extends Actor> void maybeManejarBiometrico(T actor) {
    if (isVisibleFast(actor, LBL_INGRESO_BIOMETRICO)) {
      actor.attemptsTo(clickElementByText("En otro momento"));
    }
  }

  private <T extends Actor> void maybePermisoNotificaciones(T actor) {
    clickSiExisteFast(actor, SMS_PERMISO_NOTIFICACIONES, NO_PERMITIR);
  }

  private <T extends Actor> void maybeAutorizarVelocidad(T actor) {
    if (isVisibleFast(actor, TXT_AUTORIZACION_VELOCIDAD)) {
      actor.attemptsTo(WaitFor.aTime(1000), clickElementByText(ACEPTAR));
      // Al aceptarla, la app pide la ubicación con el diálogo del sistema encima del Inicio.
      ReparacionApp.responderPermisosDelSistema(8);
    }
    if (isVisibleFast(actor, TXT_AUTORIZACION_VELOCIDAD_2)) {
      actor.attemptsTo(
          WaitFor.aTime(1000), clickElementByText(ACEPTAR), Atras.irAtras());
    }
  }

  private <T extends Actor> boolean isUserAlreadyLoggedIn(T actor) {
    try {
      List<WebElement> userElements =
          AndroidObject.androidDriver(actor)
              .findElements(
                  By.xpath(
                      "//android.widget.TextView[contains(@text, '"
                          + user.getNombreUsuario()
                          + "')]"));
      return !userElements.isEmpty() && userElements.get(0).isDisplayed();
    } catch (Exception e) {
      return false;
    }
  }

  private <T extends Actor> boolean isVisibleFast(T actor, Target element) {
    try {
      return !Presence.of(element).viewedBy(actor).resolveAll().isEmpty();
    } catch (Exception e) {
      return false;
    }
  }

  private <T extends Actor> boolean isVisible(T actor, Target element) {
    try {
      return !Presence.of(element).viewedBy(actor).resolveAll().isEmpty();
    } catch (Exception e) {
      return false;
    }
  }

  private <T extends Actor> void clickSiExisteFast(T actor, Target elemento, String texto) {
    if (isVisibleFast(actor, elemento)) {
      actor.attemptsTo(clickElementByText(texto));
    }
  }

  private <T extends Actor> void clickSiExiste(T actor, Target elemento, String texto) {
    if (isVisible(actor, elemento)) {
      actor.attemptsTo(clickElementByText(texto));
    } else {
      actor.attemptsTo(WaitFor.aTime(1000));
    }
  }

  private <T extends Actor> void clickSiExisteCheckboxYContinuar(
      T actor, Target condicion, Target checkbox, String botonTexto) {
    if (isVisible(actor, condicion)) {
      actor.attemptsTo(Click.on(checkbox), clickElementByText(botonTexto));
    }
  }
  private <T extends Actor> void maybeManejarZonaInvitados(T actor) {
    if (isVisibleFast(actor, LBL_ZONA_INVITADOS)) {
      actor.attemptsTo(
              clickElementByText("Volver"),
              WaitFor.aTime(2000) // Breve espera para que la app cierre el modal y retome el flujo
      );
    }
  }

  public static Performable ingresoSuperApp() {
    return instrumented(IngresoSuperApp.class);
  }
}
