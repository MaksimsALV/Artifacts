package com.artifacts.game.launcher;

import com.artifacts.api.service.GetServerStatus;
import com.artifacts.api.service.account.GenerateToken;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GameLauncherTest {
    @Mock
    private GetServerStatus getServerStatus;

    @Mock
    private GenerateToken generateToken;

    @InjectMocks
    private GameLauncher gameLauncher;

    @Test
    void whenServerIsUp_generateToken() {
        when(getServerStatus.serverIsUp()).thenReturn(true);

        gameLauncher.gameStart();

        verify(generateToken).generateToken();
    }
}
