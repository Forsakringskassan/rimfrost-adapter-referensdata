package se.fk.rimfrost.adapter.referensdata.adapter;

import io.quarkus.test.component.QuarkusComponentTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.fk.rimfrost.adapter.referensdata.model.ImmutableReferensdata;
import se.fk.rimfrost.adapter.referensdata.model.Referensdata;

import java.util.ArrayList;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@QuarkusComponentTest
public class ReferensdataMapperTest
{
   private static final UUID TEST_ID = UUID.fromString("ed7a3aba-7ba7-4639-b92f-87a8bb26989b");

   @Inject
   ReferensdataMapper referensdataMapper;

   @Test
   @DisplayName("Maps a list of API Referensdata to domain model list")
   void testToReferensdataList()
   {
      var referensdataList = new ArrayList<Referensdata>();
      var apiReferensdataList = new ArrayList<se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata>();

      var referensdata = ImmutableReferensdata.builder()
            .id(TEST_ID)
            .kod("ABC-123")
            .namn("Testdata")
            .build();
      referensdataList.add(referensdata);

      var apiReferensdata = new se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata();
      apiReferensdata.setId(TEST_ID);
      apiReferensdata.setKod("ABC-123");
      apiReferensdata.setNamn("Testdata");
      apiReferensdataList.add(apiReferensdata);

      assertEquals(referensdataList, referensdataMapper.toReferensdataList(apiReferensdataList));
   }

   @Test
   @DisplayName("Maps a single API Referensdata to domain model")
   void testToReferensdata()
   {
      var referensdata = ImmutableReferensdata.builder()
            .id(TEST_ID)
            .kod("ABC-123")
            .namn("Testdata")
            .build();

      var apiReferensdata = new se.fk.rimfrost.jaxrsspec.controllers.generatedsource.model.Referensdata();
      apiReferensdata.setId(TEST_ID);
      apiReferensdata.setKod("ABC-123");
      apiReferensdata.setNamn("Testdata");

      assertEquals(referensdata, referensdataMapper.toReferensdata(apiReferensdata));
   }
}
