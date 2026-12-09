package io.github.dmlcksghd.iot.platform;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class CiFailureCheckTests {

    @Test
    void alwaysFails() {
        fail("필수 검사가 머지를 막는지 보려고 일부러 실패시킨다");
    }

}
