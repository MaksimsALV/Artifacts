package com.artifacts.api.caching;

import com.artifacts.api.service.maps.GetAllMaps;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openapitools.client.model.MapSchema;
import org.openapitools.client.model.StaticDataPageMapSchema;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CacheTest {
    @Mock
    private GetAllMaps getAllMaps;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private CacheMaps cacheMaps;

    @BeforeEach
    void setUp() {
        ObjectWriter objectWriter = mock(ObjectWriter.class);
        when(objectMapper.writerWithDefaultPrettyPrinter()).thenReturn(objectWriter);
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

        List<MapSchema> maps = cacheMaps.fetchAllMaps();
        assertNotNull(maps);
        assertFalse(maps.isEmpty());

        verify(objectMapper).writerWithDefaultPrettyPrinter();
    }
}
