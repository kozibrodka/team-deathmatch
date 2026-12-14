package net.kozibrodka.deathmatch.utils;

public interface ServPlayerAccessor {

    void resetTeam();

    void setRespawnCooldown(int seconds);

    int getRespawnCooldown();
}
