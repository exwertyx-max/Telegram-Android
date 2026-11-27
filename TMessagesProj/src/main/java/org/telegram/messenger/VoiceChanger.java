package org.telegram.messenger;

import java.nio.ByteBuffer;

public class VoiceChanger {

    public static boolean enabled = true;
    public static float helium = 1.5f;

    public static void process(ByteBuffer buffer, int len) {
        if (!enabled || buffer == null || len < 4) {
            return;
        }
        try {
            int count = len / 2;
            int outCount = (int) (count / helium);
            for (int i = 0; i < outCount; i++) {
                float pos = i * helium;
                int a = (int) pos;
                float frac = pos - a;
                int b = Math.min(a + 1, count - 1);
                short s1 = buffer.getShort(a * 2);
                short s2 = buffer.getShort(b * 2);
                buffer.putShort(i * 2, (short) (s1 + (s2 - s1) * frac));
            }
            buffer.limit(outCount * 2);
        } catch (Throwable e) {
            FileLog.e(e);
        }
    }
}
