package com.mpatric.mp3agic;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public final class ByteBufferUtils {

  private ByteBufferUtils() {
  }

  public static String extractNullTerminatedString(ByteBuffer bb) {
    int start = bb.position();
    int terminator = start;
    while (terminator < bb.limit() && bb.get(terminator) != 0) {
      terminator++;
    }
    if (terminator == bb.limit()) {
      throw new IllegalArgumentException("Null terminator not found");
    }

    byte[] bytes = new byte[terminator - start];
    bb.get(bytes);
    bb.get();
    return new String(bytes, StandardCharsets.ISO_8859_1);
  }
}
