package com.mpatric.mp3agic;

import org.junit.Test;

import java.nio.ByteBuffer;

import static org.junit.Assert.assertEquals;

public class ByteBufferUtilsTest {

  @Test
  public void shouldAdvanceByBytesAndDecodeUsingIso88591() {
    ByteBuffer buffer = ByteBuffer.wrap(new byte[]{'x', (byte) 0xE9, 0, 'y'});
    buffer.position(1);

    assertEquals("é", ByteBufferUtils.extractNullTerminatedString(buffer));
    assertEquals(3, buffer.position());
  }
}