package org.example;

import org.junit.jupiter.api.Test;

import java.util.UUID;

public class UUIDTest {
    @Test
    public void test(){

        UUID uuid = UUID.randomUUID();
        System.out.println(uuid);
    }
}
