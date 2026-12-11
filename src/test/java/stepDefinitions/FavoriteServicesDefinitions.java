package stepDefinitions;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static utils.Constants.*;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import interactions.Click.ClickTextoQueContengaX;
import interactions.Scroll.Scroll;
import interactions.Scroll.ScrollHastaTexto;
import interactions.Scroll.ScrollHorizontal;
import interactions.Scroll.ScrollHorizontalCoordenadas;
import models.User;
import tasks.EmpresasyNegocios.*;

import tasks.EmpresasyNegocios.SolucionesFibraOptica.*;
import tasks.EmpresasyNegocios.pagosFacturas.*;
import utils.EvidenciaUtils;
import utils.TestDataProvider;

public class FavoriteServicesDefinitions {

  private final User user = TestDataProvider.getRealUser();

  @And("^el usuario hace scroll hasta el menú Empresas y negocios$")
  public void menuEmpresasNegocios() {
    final String paso = "El usuario hace scroll hasta el menú Empresas y negocios";
    theActorInTheSpotlight()
            .attemptsTo(
                    ScrollHorizontalCoordenadas.desde(650,620,70,620),
                    ClickTextoQueContengaX.elTextoContiene(VER_MAS),
                    ScrollHastaTexto.conTexto(EMPRESAS_Y_NEGOCIOS)
                   // Scroll.scrollUnaVista()
                    );

    EvidenciaUtils.registrarCaptura(paso);
  }

  @And("^ingresar a Guia y Novedades$")
  public void ingresarGuiaNovedades() {
    theActorInTheSpotlight().attemptsTo(
            IngresarGuiaNovedades.ingresarGuiaNovedades()
    );
  }
  @And("^ingresa a informacion de tramintes$")
  public void AcederIformacionTramites() {
    theActorInTheSpotlight().attemptsTo(
            AcederIformacionTramites.acederIformacionTramites()
    );
  }
  @And("^validar cession de contrato$")
  public void ValidarCesionDeContrato() {
    theActorInTheSpotlight().attemptsTo(
            ValidarCesionDeContrato.validarCesionDeContrato()
    );

  }
  @And("^validar cambio de plan$")
  public void ValidarCambioDePlan() {
    theActorInTheSpotlight().attemptsTo(
            ValidarCambioDePlan.validarCambioDePlan()
    );
  }
  @And("^validar traslados$")
  public void ValidarTraslados() {
    theActorInTheSpotlight().attemptsTo(
            ValidarTraslados.validarTraslados()
    );

  }
  @And("^validar cambio de SIM card$")
  public void ValidarCambioDeSimCard() {
    theActorInTheSpotlight().attemptsTo(
            ValidarCambioDeSimCard.validarCambioDeSimCard()
    );
  }
  @And("^ingresar a otras fucionalidades$")
  public void IngresarOtrasFucionalidades() {
    theActorInTheSpotlight().attemptsTo(
            IngresarOtrasFucionalidades.ingresarOtrasFucionalidades()
    );
  }
  @Then("^ingresar a Chat Empresarial\n$")
  public void IngresarChatEmpresarial() {
    theActorInTheSpotlight().attemptsTo(
            IngresarChatEmpresarial.ingresarChatEmpresarial()
    );
  }

  @And("^ingresar a soluciones moviles$")
  public void IngresarSolucionesMoviles() {
    theActorInTheSpotlight().attemptsTo(
            IngresarSolucionesMoviles.ingresarSolucionesMoviles()
    );
  }
  @And("^ingresar a gestionar lineas nuevas empresas$")
  public void IngresarGestionarLineasNuevas() {
    theActorInTheSpotlight().attemptsTo(
            IngresarGestionarLineasNuevas.ingresarGestionarLineasNuevas()
    );
  }
  @And("^ingresar a administrar factura$")
  public void IngresaAdministraFacturaSM() {
    theActorInTheSpotlight().attemptsTo(
            IngresaAdministraFacturaSM.ingresaAdministraFacturaSM()
    );
  }

  @And("^ingresar a gestiona tu equipo empresas$")
  public void IngresarGestionaEquipoEmpresas() {
    theActorInTheSpotlight().attemptsTo(
            IngresarGestionaEquipoEmpresas.ingresarGestionaEquipoEmpresas()
    );
  }


  @And("^ingresar a soluciones fijas$")
  public void IngresarSolucionesFijas() {
    theActorInTheSpotlight().attemptsTo(
            IngresarSolucionesFijas.ingresarSolucionesFijas()
    );
  }
  @And("^ingresar a administrar factura HFC$")
  public void IngresarAdministrarFacturaHFC() {
    theActorInTheSpotlight().attemptsTo(
            IngresarAdministrarFacturaHFC.ingresarAdministrarFacturaHFC()
    );
  }
  @And("^ingresar a consulta servicios fijos$")
  public void IngresarConsultaServiciosfijos() {
    theActorInTheSpotlight().attemptsTo(
            IngresarConsultaServiciosfijos.ingresarConsultaServiciosfijos()
    );
  }
  @And("^ingresar a personaliza Red WiFi HFC$")
  public void IngresarPersonalizaWifiHFC() {
    theActorInTheSpotlight().attemptsTo(
            IngresarPersonalizaWifiHFC.ingresarPersonalizaWifiHFC()
    );
  }
  @And("^ingresar a Visitas y traslados$")
  public void IngresarVisitasyTraslados() {
    theActorInTheSpotlight().attemptsTo(
            IngresarVisitasyTraslados.ingresarVisitasyTraslados()
    );
  }
  @And("^ingresar a mis beneficios HFC$")
  public void IngresarMisbeneficiosHFC() {
    theActorInTheSpotlight().attemptsTo(
            IngresarBeneficiosHFC.ingresarBeneficiosHFC()
    );
  }
  @And("^ingresar a regresa tus equipo$")
  public void IngresarRegresaTusEquipos() {
    theActorInTheSpotlight().attemptsTo(
            IngresarRegresaTusEquipos.ingresarRegresaTusEquipos()
    );
  }
  @And("^ingresar a certificado IPs$")
  public void IngresarCertificadoIPs() {
    theActorInTheSpotlight().attemptsTo(
            IngresarCertificadoIPs.ingresarCertificadoIPs()
    );
  }
//////////////////////////////////////////
  @And("^ingresar a pagos y facturas$")
  public void IngresarPagosFacuras() {
    theActorInTheSpotlight().attemptsTo(
            IngresarPagosFacuras.ingresarPagosFacuras()
    );
  }
  @And("^ingresar a pagos automaticos Soluciones moviles$")
  public void IngresaPagosAutomaticos() {
    theActorInTheSpotlight().attemptsTo(
            IngresaPagosAutomaticos.ingresaPagosAutomaticos()
    );
  }
  @And("^ingresar a consulta tu factura$")
  public void ConsultaTuFactura() {
    theActorInTheSpotlight().attemptsTo(
            ConsultaTuFactura.consultaTuFactura()
    );
  }

  @And("^ingresar a pagos a otras cuentas$")
  public void PagosOtrasCuentas() {
    theActorInTheSpotlight().attemptsTo(
            PagosOtrasCuentas.pagosOtrasCuentas()
    );
  }
  @And("^ingresar a tarjetas registradas$")
  public void TarjetasRegistradas() {
    theActorInTheSpotlight().attemptsTo(
            TarjetasRegistradas.tarjetasRegistradas()
    );
  }


  @And("^validar ingreso a Administar perfiles Empresas$")
  public void ValidarAdministrarPerfilEmpreas() {
    theActorInTheSpotlight().attemptsTo(
            ValidarAdministrarPerfilEmpreas.validarAdministrarPerfilEmpreas()
    );
  }

  @And("^ingresa a Roaming internacional$")
  public void IngresaRoaminginternacional() {
    theActorInTheSpotlight().attemptsTo(
            IngresaRoaminginternacional.ingresaRoaminginternacional()
    );
  }

  @Then("^ingresa a Consulta tu plan EYP$")
  public void IngresaDetalleTuPlanEYP() {
    theActorInTheSpotlight().attemptsTo(
            IngresaDetalleTuPlanEYP.ingresaDetalleTuPlanEYP()
    );
  }
  @And("^ingresa a detalle de tu plan$")
  public void IngresaDetalleTuPlan() {
    theActorInTheSpotlight().attemptsTo(
            IngresaDetalleTuPlan.ingresaDetalleTuPlan()
    );
  }
  @And("^ingresa a administra tu factura$")
  public void IngresadministraTuFactura() {
    theActorInTheSpotlight().attemptsTo(
            IngresadministraTuFactura.ingresadministraTuFactura()
    );
  }
  @And("^ingresa a Pagos en linea Soluciones moviles")
  public void IngresarPagosLineaSolucionesMovlies() {
    theActorInTheSpotlight().attemptsTo(
            IngresarPagosLineaSolucionesMovlies.ingresarPagosLineaSolucionesMovlies()
    );
  }
  @And("^ingresa a Pagos en linea Soluciones Fijas HFC")
  public void IngresarPagosLineaSolucionesFiHFC() {
    theActorInTheSpotlight().attemptsTo(
            IngresarPagosLineaSolucionesFiHFC.ingresarPagosLineaSolucionesFiHFC()
    );
  }
  @And("^ingresa a Pagos en linea Soluciones Fijas FO")
  public void IngresarPagosLineaSolucionesFO() {
    theActorInTheSpotlight().attemptsTo(
            IngresarPagosLineaSolucionesFO.ingresarPagosLineaSolucionesFO()
    );
  }
  @And("^Validar medio de pago PSE$")
  public void ValidarMedioDePagoPSE() {
    theActorInTheSpotlight().attemptsTo(
            ValidarMedioDePagoPSE.validarMedioDePagoPSE()
    );
  }

  @And("^Validar medio de pago Tarjeta de Crédito - Débito$")
  public void ValidarMedioDePagoTarjetaCreditoDebito() {
    theActorInTheSpotlight().attemptsTo(
            ValidarMedioDePagoTarjetaCreditoDebito.validarMedioDePagoTarjetaCreditoDebito()
    );
  }

  @And("^Validar medio de pago Bancolombia$")
  public void ValidarMedioDePagoBancolombia() {
    theActorInTheSpotlight().attemptsTo(
            ValidarMedioDePagoBancolombia.validarMedioDePagoBancolombia()
    );
  }
  @And("^ingresa a Consultar tus consumos$")
  public void IngresaConsultarConsumos() {
    theActorInTheSpotlight().attemptsTo(
            IngresaConsultarConsumos.ingresaConsultarConsumos()
    );
  }
  @And("^ingresa a Cambio de SIM Card$")
  public void IngresaCambioSIMcard() {
    theActorInTheSpotlight().attemptsTo(
            IngresaCambioSIMcard.ingresaCambioSIMcard()
    );
  }@And("^ingresa a Activa eSIM Empresas$")
  public void IngresaActivareSIMempresas() {
    theActorInTheSpotlight().attemptsTo(
            IngresaActivareSIMempresas.ingresaActivareSIMempresas()
    );
  }
  ///////////////Soluciones fibra optica /////////////////
  @And("^ingresa a soluciones fibra optica$")
  public void IngresaSolucionesFibraOptica() {
    theActorInTheSpotlight().attemptsTo(
            IngresaSolucionesFibraOptica.ingresaSolucionesFibraOptica()
    );
  }
  @And("^ingresa a mis productos fibra optica$")
  public void IngresaMisProductosFO() {
    theActorInTheSpotlight().attemptsTo(
            IngresaMisProductosFO.ingresaMisProductosFO()
    );
  }
  @And("^ingresa a administrar factura FO$")
  public void IngresaAdministrarFacturaFO() {
    theActorInTheSpotlight().attemptsTo(
            IngresaAdministrarFacturaFO.ingresaAdministrarFacturaFO()
    );
  }
  @And("^ingresa a personaliza red wifi FO$")
  public void IngresaPersonalizaWifiFO() {
    theActorInTheSpotlight().attemptsTo(
            IngresaPersonalizaWifiFO.ingresaPersonalizaWifiFO()
    );
  }
  @And("^ingresa a mis beneficios FO$")
  public void IngresaMisBeneficiosFO() {
    theActorInTheSpotlight().attemptsTo(
            IngresaMisBeneficiosFO.ingresaMisBeneficiosFO()
    );
  }
}

