package com.artifacts.api.caching;

import com.artifacts.api.service.maps.GetAllMaps;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openapitools.client.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CacheMapsTest {
    @Mock
    private GetAllMaps getAllMaps;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private CacheMaps cacheMaps;

    @Test
    void validateMapShema_toHave_mapId() {
        MapSchema mapSchema = new MapSchema();
        mapSchema.setMapId(1);

        assertEquals(1, mapSchema.getMapId());
    }

    @Test
    void validateMapShema_toHave_name() {
        MapSchema mapSchema = new MapSchema();
        mapSchema.setName("test name");

        assertEquals("test name", mapSchema.getName());
    }

    @Test
    void validateMapShema_toHave_skin() {
        MapSchema mapSchema = new MapSchema();
        mapSchema.setSkin("test skin");

        assertEquals("test skin", mapSchema.getSkin());
    }

    @Test
    void validateMapShema_toHave_coordinates() {
        MapSchema mapSchema = new MapSchema();
        mapSchema.setX(0);
        mapSchema.setY(2);

        assertEquals(0, mapSchema.getX());
        assertEquals(2, mapSchema.getY());
    }

    @Test
    void validateMapShema_toHave_layer() {
        MapSchema mapSchema = new MapSchema();
        mapSchema.setLayer(MapLayer.OVERWORLD);

        assertEquals(MapLayer.OVERWORLD, mapSchema.getLayer());
    }

    @Test
    void validateMapShema_toHave_access() {
        MapSchema mapSchema = new MapSchema();
        AccessSchema accessSchema = new AccessSchema();
        mapSchema.setAccess(accessSchema);

        assertEquals(accessSchema, mapSchema.getAccess());
    }

    @Test
    void validateMapShema_toHave_interactions() {
        MapSchema mapSchema = new MapSchema();
        InteractionSchema interactionSchema = new InteractionSchema();
        mapSchema.setInteractions(interactionSchema);

        assertEquals(interactionSchema, mapSchema.getInteractions());
    }

    @Test
    void fetchAllMaps_mustReturnData() throws IOException {
        MapSchema mockMap = new MapSchema();

        StaticDataPageMapSchema mockBody = new StaticDataPageMapSchema();
        mockBody.setData(List.of(mockMap));
        mockBody.setPage(1);
        mockBody.setPages(1);

        ResponseEntity<StaticDataPageMapSchema> mockResponse = new ResponseEntity<>(mockBody, HttpStatus.OK);

        when(getAllMaps.retrieveAllMaps(any(), any(), any(), any(), any(), any(), any(), any())).thenReturn(mockResponse);

        ObjectWriter objectWriter = mock(ObjectWriter.class);
        when(objectMapper.writerWithDefaultPrettyPrinter()).thenReturn(objectWriter);

        List<MapSchema> maps = cacheMaps.fetchAllMaps();
        assertNotNull(maps);
        assertFalse(maps.isEmpty());
    }

    @Test
    void whenFetchAllMapsCalled_saveMapsToCacheFile() throws IOException {
        MapSchema mockMap = new MapSchema();
        mockMap.setName("test map");

        StaticDataPageMapSchema mockBody = new StaticDataPageMapSchema();
        mockBody.setData(List.of(mockMap));
        mockBody.setPage(1);
        mockBody.setPages(1);

        ResponseEntity<StaticDataPageMapSchema> mockResponse = new ResponseEntity<>(mockBody, HttpStatus.OK);

        when(getAllMaps.retrieveAllMaps(any(), any(), any(), any(), any(), any(), any(), any())).thenReturn(mockResponse);

        ObjectWriter objectWriter = mock(ObjectWriter.class);
        when(objectMapper.writerWithDefaultPrettyPrinter()).thenReturn(objectWriter);

        cacheMaps.fetchAllMaps();

        verify(objectMapper).writerWithDefaultPrettyPrinter();
    }
}
