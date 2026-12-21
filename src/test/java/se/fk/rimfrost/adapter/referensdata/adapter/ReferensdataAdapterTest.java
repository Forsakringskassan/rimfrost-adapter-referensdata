package se.fk.rimfrost.adapter.referensdata.adapter;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.quarkus.test.InjectMock;
import io.quarkus.test.component.QuarkusComponentTest;
import java.util.ArrayList;
import java.util.UUID;
import jakarta.inject.Inject;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se.fk.rimfrost.adapter.referensdata.model.ImmutableReferensdata;
import se.fk.rimfrost.adapter.referensdata.model.Referensdata;
import com.github.tomakehurst.wiremock.client.WireMock;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@QuarkusComponentTest(useSystemConfigSources = true)
public class ReferensdataAdapterTest
{
   private static final UUID TEST_ID = UUID.fromString("ed7a3aba-7ba7-4639-b92f-87a8bb26989b");
   private static final UUID ERROR_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
   private static final UUID UNKNOWN_PROP_ID = UUID.fromString("00000000-0000-0000-0000-000000000005");

   private static WireMockServer server;
   private static Referensdata referensdata;
   private final static ArrayList<Referensdata> referensdataList = new ArrayList<>();

   @Inject
   ReferensdataAdapter referensdataAdapter;

   @InjectMock
   ReferensdataMapper referensdataMapper;

   private se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata createApiReferensData()
   {
      var apiReferensdata = new se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata();
      apiReferensdata.setId(TEST_ID);
      apiReferensdata.setKod("ABC-123");
      apiReferensdata.setNamn("Testdata");

      return apiReferensdata;
   }

   @BeforeAll
   public static void setup()
   {
      server = new WireMockServer(
            options()
                  .dynamicPort()
                  .usingFilesUnderDirectory("src/test/resources"));
      server.start();

      System.setProperty("referensdata.api.base-url", server.baseUrl());

      referensdata = ImmutableReferensdata.builder()
            .id(TEST_ID)
            .kod("ABC-123")
            .namn("Testdata")
            .build();
      referensdataList.add(referensdata);
   }

   @BeforeEach
   void resetStubs()
   {
      server.resetToDefaultMappings();
   }

   @AfterAll
   public static void teardown()
   {
      if (server != null)
      {
         server.stop();
      }
   }

   @Test
   @DisplayName("Get list of idtyper returns mapped result")
   void testGetIdtyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getIdtyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/idtyp")));
   }

   @Test
   @DisplayName("Get idtyp by ID throws NOT_FOUND when service returns 404")
   void testGetIdtypThrowsNotFound()
   {
      server.stubFor(WireMock.get(WireMock.urlPathEqualTo("/idtyp/" + ERROR_ID))
            .willReturn(WireMock.aResponse().withStatus(404)));

      var exception = assertThrows(ReferensdataException.class, () -> referensdataAdapter.getIdtyp(ERROR_ID));
      assertEquals(ReferensdataErrorCode.NOT_FOUND, exception.getErrorCode());
   }

   @Test
   @DisplayName("Get idtyper throws BAD_REQUEST when service returns 400")
   void testGetIdtyperThrowsBadRequest()
   {
      server.stubFor(WireMock.get(WireMock.urlPathEqualTo("/idtyp"))
            .willReturn(WireMock.aResponse().withStatus(400)));

      var exception = assertThrows(ReferensdataException.class, () -> referensdataAdapter.getIdtyper());
      assertEquals(ReferensdataErrorCode.BAD_REQUEST, exception.getErrorCode());
   }

   @Test
   @DisplayName("Get idtyper throws SERVICE_UNAVAILABLE when service returns 503")
   void testGetIdtyperThrowsServiceUnavailable()
   {
      server.stubFor(WireMock.get(WireMock.urlPathEqualTo("/idtyp"))
            .willReturn(WireMock.aResponse().withStatus(503)));

      var exception = assertThrows(ReferensdataException.class, () -> referensdataAdapter.getIdtyper());
      assertEquals(ReferensdataErrorCode.SERVICE_UNAVAILABLE, exception.getErrorCode());
   }

   @Test
   @DisplayName("Get idtyper throws UNEXPECTED_ERROR when service returns 500")
   void testGetIdtyperThrowsUnexpectedError()
   {
      server.stubFor(WireMock.get(WireMock.urlPathEqualTo("/idtyp"))
            .willReturn(WireMock.aResponse().withStatus(500)));

      var exception = assertThrows(ReferensdataException.class, () -> referensdataAdapter.getIdtyper());
      assertEquals(ReferensdataErrorCode.UNEXPECTED_ERROR, exception.getErrorCode());
   }

   @Test
   @DisplayName("Get idtyp by ID returns mapped result")
   void testGetIdtyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getIdtyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/idtyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of yrkandestatusar returns mapped result")
   void testGetYrkandestatusar() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getYrkandestatusar());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/yrkandestatus")));
   }

   @Test
   @DisplayName("Get yrkandestatus by ID returns mapped result")
   void testGetYrkandestatus() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getYrkandestatus(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/yrkandestatus/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of avsiktstyper returns mapped result")
   void testGetAvsiktstyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getAvsiktstyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/avsiktstyp")));
   }

   @Test
   @DisplayName("Get avsiktstyp by ID returns mapped result")
   void testGetAvsiktstyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getAvsiktstyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/avsiktstyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of avslutstyper returns mapped result")
   void testGetAvslutstyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getAvslutstyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/avslutstyp")));
   }

   @Test
   @DisplayName("Get avslutstyp by ID returns mapped result")
   void testGetAvslutstyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getAvslutstyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/avslutstyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of beslutstyper returns mapped result")
   void testGetBeslutstyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getBeslutstyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/beslutstyp")));
   }

   @Test
   @DisplayName("Get beslutstyp by ID returns mapped result")
   void testGetBeslutstyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getBeslutstyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/beslutstyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of beslutsutfallstyper returns mapped result")
   void testGetBeslutsutfallstyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getBeslutsutfallstyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/beslutsutfallstyp")));
   }

   @Test
   @DisplayName("Get beslutsutfallstyp by ID returns mapped result")
   void testGetBeslutsutfallstyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getBeslutsutfallstyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/beslutsutfallstyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of uppgiftstatustyper returns mapped result")
   void testGetUppgiftstatustyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getUppgiftstatustyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/uppgiftstatustyp")));
   }

   @Test
   @DisplayName("Get uppgiftstatustyp by ID returns mapped result")
   void testGetUppgiftstatustyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getUppgiftstatustyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/uppgiftstatustyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of fssainformationstyper returns mapped result")
   void testGetFSSAinformationstyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getFSSAinformationstyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/fssainformationstyp")));
   }

   @Test
   @DisplayName("Get fssainformationstyp by ID returns mapped result")
   void testGetFSSAinformationstyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getFSSAinformationstyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/fssainformationstyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of yrkanderoller returns mapped result")
   void testGetYrkanderoller() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getYrkanderoller());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/yrkanderoll")));
   }

   @Test
   @DisplayName("Get yrkanderoll by ID returns mapped result")
   void testGetYrkanderoll() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getYrkanderoll(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/yrkanderoll/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of erbjudanden returns mapped result")
   void testGetErbjudanden() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getErbjudanden());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/erbjudande")));
   }

   @Test
   @DisplayName("Get erbjudande by ID returns mapped result")
   void testGetErbjudande() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getErbjudande(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/erbjudande/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of handelsestatustyper returns mapped result")
   void testGetHandelsestatustyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getHandelsestatustyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/handelsestatustyp")));
   }

   @Test
   @DisplayName("Get handelsestatustyp by ID returns mapped result")
   void testGetHandelsestatustyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getHandelsestatustyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/handelsestatustyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of kanaltyper returns mapped result")
   void testGetKanaltyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getKanaltyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/kanaltyp")));
   }

   @Test
   @DisplayName("Get kanaltyp by ID returns mapped result")
   void testGetKanaltyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getKanaltyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/kanaltyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get list of uppgiftlamnandetyper returns mapped result")
   void testGetUppgiftlamnandetyper() throws ReferensdataException
   {
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();
      apiReferensdataList.add(createApiReferensData());

      Mockito.when(referensdataMapper.toReferensdataList(apiReferensdataList)).thenReturn(referensdataList);
      assertEquals(referensdataList, referensdataAdapter.getUppgiftlamnandetyper());
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/uppgiftlamnandetyp")));
   }

   @Test
   @DisplayName("Get uppgiftlamnandetyp by ID returns mapped result")
   void testGetUppgiftlamnandetyp() throws ReferensdataException
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertEquals(referensdata, referensdataAdapter.getUppgiftlamnandetyp(TEST_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/uppgiftlamnandetyp/" + TEST_ID)));
   }

   @Test
   @DisplayName("Get idtyp does not throw when response contains unknown JSON property")
   void testGetIdtypWithUnknownProperty()
   {
      var apiReferensdata = createApiReferensData();
      Mockito.when(referensdataMapper.toReferensdata(apiReferensdata)).thenReturn(referensdata);
      assertDoesNotThrow(() -> referensdataAdapter.getIdtyp(UNKNOWN_PROP_ID));
      server.verify(WireMock.getRequestedFor(WireMock.urlPathEqualTo("/idtyp/" + UNKNOWN_PROP_ID)));
   }
}
