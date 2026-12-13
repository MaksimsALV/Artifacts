package com.artifacts.game;

import com.artifacts.api.caching.*;
import com.artifacts.api.service.account.GetBankItems;
import com.artifacts.api.service.mycharacters.GetMyCharacters;
import com.artifacts.game.account.ValidateAndCreateCharacters;
import com.artifacts.game.launcher.GameLauncher;
import com.artifacts.game.resources.ValidateResourceStock;
import com.artifacts.game.resources.gathering.GatherMissingResource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SequenceOrchestratorTest {

    @Mock
    private GameLauncher gameLauncher;
    @Mock
    private ValidateAndCreateCharacters validateAndCreateCharacters;
    @Mock
    private GetMyCharacters getMyCharacters;
    @Mock
    private GetBankItems getBankItems;
    @Mock
    private GatherMissingResource gatherMissingResource;
    @Mock
    private ValidateResourceStock validateResourceStock;
    @Mock
    private CacheMaps cacheMaps;
    @Mock
    private CacheResources cacheResources;
    @Mock
    private CacheMonsters cacheMonsters;
    @Mock
    private CacheItems cacheItems;
    @Mock
    private CacheNpcs cacheNpcs;
    @Mock
    private CacheNpcsItems cacheNpcsItems;
    @Mock
    private CacheTasks cacheTasks;
    @Mock
    private CacheMyCharacters cacheMyCharacters;
    @Mock
    private CacheBankItems cacheBankItems;

    @InjectMocks
    private SequenceOrchestrator sequenceOrchestrator;

    @Test
    void executePhase2_callsAllCacheMethods() throws IOException {
        sequenceOrchestrator.executePhase2();

        verify(cacheMaps).fetchAllMaps();
        verify(cacheResources).fetchAllResources();
        verify(cacheMonsters).fetchAllMonsters();
        verify(cacheItems).fetchAllItems();
        verify(cacheNpcs).fetchAllNpcs();
        verify(cacheNpcsItems).fetchAllNpcsItems();
        verify(cacheTasks).fetchAllTasks();
        verify(cacheMyCharacters).fetchAllCharacters();
        verify(cacheBankItems).fetchAllBankItems();
    }
}