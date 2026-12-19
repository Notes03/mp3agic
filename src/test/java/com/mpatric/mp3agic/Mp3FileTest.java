package com.mpatric.mp3agic;

import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

import static junit.framework.TestCase.assertFalse;
import static org.junit.Assert.*;

public class Mp3FileTest {

  private static final String fs = File.separator;
  private static final String MP3_WITH_NO_TAGS = "src" + fs + "test" + fs + "resources" + fs + "notags.mp3";
  private static final String MP3_WITH_ID3V1_AND_ID3V23_TAGS = "src" + fs + "test" + fs + "resources" + fs + "v1andv23tags.mp3";
  private static final String MP3_WITH_DUMMY_START_AND_END_FRAMES = "src" + fs + "test" + fs + "resources" + fs + "dummyframes.mp3";
  private static final String MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS = "src" + fs + "test" + fs + "resources" + fs + "v1andv23andcustomtags.mp3";
  private static final String MP3_WITH_ID3V23_UNICODE_TAGS = "src" + fs + "test" + fs + "resources" + fs + "v23unicodetags.mp3";
  private static final String NOT_AN_MP3 = "src" + fs + "test" + fs + "resources" + fs + "notanmp3.mp3";
  private static final String MP3_WITH_INCOMPLETE_MPEG_FRAME = "src" + fs + "test" + fs + "resources" + fs + "incompletempegframe.mp3";

  @Test
  public void shouldLoadMp3WithNoTags() throws IOException, UnsupportedTagException, InvalidDataException {
    loadAndCheckTestMp3WithNoTags(MP3_WITH_NO_TAGS, 41);
    loadAndCheckTestMp3WithNoTags(MP3_WITH_NO_TAGS, 256);
    loadAndCheckTestMp3WithNoTags(MP3_WITH_NO_TAGS, 1024);
    loadAndCheckTestMp3WithNoTags(MP3_WITH_NO_TAGS, 5000);
    loadAndCheckTestMp3WithNoTags(new File(MP3_WITH_NO_TAGS), 41);
    loadAndCheckTestMp3WithNoTags(new File(MP3_WITH_NO_TAGS), 256);
    loadAndCheckTestMp3WithNoTags(new File(MP3_WITH_NO_TAGS), 1024);
    loadAndCheckTestMp3WithNoTags(new File(MP3_WITH_NO_TAGS), 5000);
  }

  @Test
  public void shouldLoadMp3WithId3Tags() throws IOException, UnsupportedTagException, InvalidDataException {
    loadAndCheckTestMp3WithTags(MP3_WITH_ID3V1_AND_ID3V23_TAGS, 41);
    loadAndCheckTestMp3WithTags(MP3_WITH_ID3V1_AND_ID3V23_TAGS, 256);
    loadAndCheckTestMp3WithTags(MP3_WITH_ID3V1_AND_ID3V23_TAGS, 1024);
    loadAndCheckTestMp3WithTags(MP3_WITH_ID3V1_AND_ID3V23_TAGS, 5000);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_ID3V1_AND_ID3V23_TAGS), 41);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_ID3V1_AND_ID3V23_TAGS), 256);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_ID3V1_AND_ID3V23_TAGS), 1024);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_ID3V1_AND_ID3V23_TAGS), 5000);
  }

  @Test
  public void shouldLoadMp3WithFakeStartAndEndFrames() throws IOException, UnsupportedTagException, InvalidDataException {
    loadAndCheckTestMp3WithTags(MP3_WITH_DUMMY_START_AND_END_FRAMES, 41);
    loadAndCheckTestMp3WithTags(MP3_WITH_DUMMY_START_AND_END_FRAMES, 256);
    loadAndCheckTestMp3WithTags(MP3_WITH_DUMMY_START_AND_END_FRAMES, 1024);
    loadAndCheckTestMp3WithTags(MP3_WITH_DUMMY_START_AND_END_FRAMES, 5000);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_DUMMY_START_AND_END_FRAMES), 41);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_DUMMY_START_AND_END_FRAMES), 256);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_DUMMY_START_AND_END_FRAMES), 1024);
    loadAndCheckTestMp3WithTags(new File(MP3_WITH_DUMMY_START_AND_END_FRAMES), 5000);
  }

  @Test
  public void shouldLoadMp3WithCustomTag() throws IOException, UnsupportedTagException, InvalidDataException {
    loadAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 41);
    loadAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 256);
    loadAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 1024);
    loadAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 5000);
    loadAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 41);
    loadAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 256);
    loadAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 1024);
    loadAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 5000);
  }

  @Test
  public void shouldThrowExceptionForFileThatIsNotAnMp3() throws Exception {
    try {
      new Mp3File(NOT_AN_MP3);
      fail("InvalidDataException expected but not thrown");
    } catch (InvalidDataException e) {
      assertEquals("No mpegs frames found", e.getMessage());
    }
  }

  @Test
  public void shouldThrowExceptionForFileThatIsNotAnMp3ForFileConstructor() throws Exception {
    try {
      new Mp3File(new File(NOT_AN_MP3));
      fail("InvalidDataException expected but not thrown");
    } catch (InvalidDataException e) {
      assertEquals("No mpegs frames found", e.getMessage());
    }
  }

  @Test
  public void shouldFindProbableStartOfMpegFramesWithPrescan() throws IOException {
    Mp3FileForTesting mp3File = new Mp3FileForTesting(MP3_WITH_ID3V1_AND_ID3V23_TAGS);
    testShouldFindProbableStartOfMpegFramesWithPrescan(mp3File);
  }

  @Test
  public void shouldFindProbableStartOfMpegFramesWithPrescanForFileConstructor() throws IOException {
    Mp3FileForTesting mp3File = new Mp3FileForTesting(new File(MP3_WITH_ID3V1_AND_ID3V23_TAGS));
    testShouldFindProbableStartOfMpegFramesWithPrescan(mp3File);
  }

  private void testShouldFindProbableStartOfMpegFramesWithPrescan(Mp3FileForTesting mp3File) {
    assertEquals(0x44B, mp3File.preScanResult);
  }

  //@Test
  //public void shouldThrowExceptionIfSavingMp3WithSameNameAsSourceFile() throws Exception {
  //  Mp3File mp3File = new Mp3File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
  //  testShouldThrowExceptionIfSavingMp3WithSameNameAsSourceFile(mp3File);
  //}

  //@Test
  //public void shouldThrowExceptionIfSavingMp3WithSameNameAsSourceFileForFileConstructor() throws Exception {
  //  Mp3File mp3File = new Mp3File(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS));
  //  testShouldThrowExceptionIfSavingMp3WithSameNameAsSourceFile(mp3File);
  //}

  private void testShouldThrowExceptionIfSavingMp3WithSameNameAsSourceFile(Mp3File mp3File) throws NotSupportedException, IOException {
    System.out.println(mp3File.getFilename());
    System.out.println(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
    try {
      mp3File.save(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
      fail("IllegalArgumentException expected but not thrown");
    } catch (IllegalArgumentException e) {
      assertEquals("Save filename same as source filename", e.getMessage());
    }
  }

  @Test
  public void shouldSaveLoadedMp3WhichIsEquivalentToOriginal() throws Exception {
    copyAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 41);
    copyAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 256);
    copyAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 1024);
    copyAndCheckTestMp3WithCustomTag(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS, 5000);
    copyAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 41);
    copyAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 256);
    copyAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 1024);
    copyAndCheckTestMp3WithCustomTag(new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS), 5000);
  }

  @Test
  public void shouldPreserveExistingDestinationWhenSaveFails() throws Exception {
    byte[] originalDestination = {1, 2, 3, 4};
    java.nio.file.Path directory = Files.createTempDirectory("mp3agic-save-failure");
    java.nio.file.Path destination = directory.resolve("destination.mp3");
    try {
      Files.write(destination, originalDestination);
      Mp3File mp3File = new Mp3File(MP3_WITH_NO_TAGS);
      ID3v2 id3v2Tag = new ID3v24Tag();
      ID3v2FrameSet obsoleteFrameSet = new ID3v2FrameSet("ABC");
      obsoleteFrameSet.addFrame(new ID3v2ObseleteFrame("ABC", new byte[]{1}));
      id3v2Tag.getFrameSets().put("ABC", obsoleteFrameSet);
      mp3File.setId3v2Tag(id3v2Tag);

      try {
        mp3File.save(destination);
        fail("NotSupportedException expected but not thrown");
      } catch (NotSupportedException expected) {
        assertArrayEquals(originalDestination, Files.readAllBytes(destination));
      }
      assertNoTemporaryFiles(directory);
    } finally {
      deleteDirectoryContents(directory);
    }
  }

  @Test
  public void shouldReplaceExistingDestinationWithValidatedMp3() throws Exception {
    byte[] originalDestination = {1, 2, 3, 4};
    java.nio.file.Path directory = Files.createTempDirectory("mp3agic-save-replace");
    java.nio.file.Path destination = directory.resolve("destination.mp3");
    try {
      Files.write(destination, originalDestination);
      Mp3File source = new Mp3File(MP3_WITH_NO_TAGS);
      source.setId3v2Tag(new ID3v24Tag());
      source.getId3v2Tag().setTitle("Replaced title");

      source.save(destination);

      Mp3File saved = new Mp3File(destination);
      assertEquals("Replaced title", saved.getId3v2Tag().getTitle());
      assertEquals(source.getFrameCount(), saved.getFrameCount());
      assertFalse(Arrays.equals(originalDestination, Files.readAllBytes(destination)));
      assertNoTemporaryFiles(directory);
    } finally {
      deleteDirectoryContents(directory);
    }
  }

  @Test
  public void shouldHandleOpenDestinationWhileSaving() throws Exception {
    byte[] originalDestination = {1, 2, 3, 4};
    java.nio.file.Path directory = Files.createTempDirectory("mp3agic-save-open-file");
    java.nio.file.Path destination = directory.resolve("destination.mp3");
    try {
      Files.write(destination, originalDestination);
      Mp3File source = new Mp3File(MP3_WITH_NO_TAGS);
      boolean savedWhileOpen = false;
      try (SeekableByteChannel openDestination = Files.newByteChannel(destination, StandardOpenOption.READ)) {
        assertEquals(0L, openDestination.position());
        try {
          source.save(destination);
          savedWhileOpen = true;
        } catch (IOException expectedOnSomeFileSystems) {
          assertArrayEquals(originalDestination, Files.readAllBytes(destination));
          assertNoTemporaryFiles(directory);
        }
      }

      if (!savedWhileOpen) {
        source.save(destination);
      }
      assertEquals(source.getFrameCount(), new Mp3File(destination).getFrameCount());
      assertNoTemporaryFiles(directory);
    } finally {
      deleteDirectoryContents(directory);
    }
  }

  @Test
  public void shouldSaveTagUpdatesWithoutChangingMpegFrames() throws Exception {
    java.nio.file.Path destination = Files.createTempFile("mp3agic-save-success", ".mp3");
    try {
      Mp3File source = new Mp3File(MP3_WITH_NO_TAGS);
      source.setId3v2Tag(new ID3v24Tag());
      source.getId3v2Tag().setTitle("Saved title");
      source.save(destination);

      Mp3File saved = new Mp3File(destination);
      assertEquals("Saved title", saved.getId3v2Tag().getTitle());
      assertEquals(source.getFrameCount(), saved.getFrameCount());

      byte[] sourceBytes = Files.readAllBytes(Paths.get(MP3_WITH_NO_TAGS));
      byte[] savedBytes = Files.readAllBytes(destination);
      int sourceMpegStart = Math.toIntExact(source.getXingOffsetLong() >= 0
        ? source.getXingOffsetLong()
        : source.getStartOffsetLong());
      int savedMpegStart = Math.toIntExact(saved.getXingOffsetLong() >= 0
        ? saved.getXingOffsetLong()
        : saved.getStartOffsetLong());
      int sourceMpegEnd = Math.toIntExact(source.getEndOffsetLong() + 1);
      int savedMpegEnd = Math.toIntExact(saved.getEndOffsetLong() + 1);
      assertArrayEquals(
        Arrays.copyOfRange(sourceBytes, sourceMpegStart, sourceMpegEnd),
        Arrays.copyOfRange(savedBytes, savedMpegStart, savedMpegEnd));
    } finally {
      Files.deleteIfExists(destination);
    }
  }

  @Test
  public void shouldExposeLongOffsets() throws Exception {
    Mp3File mp3File = new Mp3File(MP3_WITH_NO_TAGS);

    assertEquals((long) mp3File.getStartOffset(), mp3File.getStartOffsetLong());
    assertEquals((long) mp3File.getEndOffset(), mp3File.getEndOffsetLong());
    assertEquals((long) mp3File.getXingOffset(), mp3File.getXingOffsetLong());
  }

  @Test
  public void shouldRejectSavingOverSourceFileWithoutChangingIt() throws Exception {
    Mp3File mp3File = new Mp3File(MP3_WITH_NO_TAGS);
    byte[] originalBytes = Files.readAllBytes(Paths.get(MP3_WITH_NO_TAGS));

    try {
      mp3File.save(Paths.get(MP3_WITH_NO_TAGS));
      fail("IllegalArgumentException expected but not thrown");
    } catch (IllegalArgumentException expected) {
      assertEquals("Save filename same as source filename", expected.getMessage());
    }

    assertArrayEquals(originalBytes, Files.readAllBytes(Paths.get(MP3_WITH_NO_TAGS)));
  }

  @Test
  public void shouldLoadAndCheckMp3ContainingUnicodeFields() throws Exception {
    loadAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 41);
    loadAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 256);
    loadAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 1024);
    loadAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 5000);
    loadAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 41);
    loadAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 256);
    loadAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 1024);
    loadAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 5000);
  }

  @Test
  public void shouldSaveLoadedMp3WithUnicodeFieldsWhichIsEquivalentToOriginal() throws Exception {
    copyAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 41);
    copyAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 256);
    copyAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 1024);
    copyAndCheckTestMp3WithUnicodeFields(MP3_WITH_ID3V23_UNICODE_TAGS, 5000);
    copyAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 41);
    copyAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 256);
    copyAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 1024);
    copyAndCheckTestMp3WithUnicodeFields(new File(MP3_WITH_ID3V23_UNICODE_TAGS), 5000);
  }

  @Test
  public void shouldIgnoreIncompleteMpegFrame() throws Exception {
    Mp3File mp3File = new Mp3File(MP3_WITH_INCOMPLETE_MPEG_FRAME, 256);
    testShouldIgnoreIncompleteMpegFrame(mp3File);
  }

  @Test
  public void shouldIgnoreIncompleteMpegFrameForFileConstructor() throws Exception {
    Mp3File mp3File = new Mp3File(new File(MP3_WITH_INCOMPLETE_MPEG_FRAME), 256);
    testShouldIgnoreIncompleteMpegFrame(mp3File);
  }

  private void testShouldIgnoreIncompleteMpegFrame(Mp3File mp3File) {
    assertEquals(0x44B, mp3File.getXingOffset());
    assertEquals(0x5EC, mp3File.getStartOffset());
    assertEquals(0xF17, mp3File.getEndOffset());
    assertTrue(mp3File.hasId3v1Tag());
    assertTrue(mp3File.hasId3v2Tag());
    assertEquals(5, mp3File.getFrameCount());
  }

  @Test
  public void shouldInitialiseProperlyWhenNotScanningFile() throws Exception {
    Mp3File mp3File = new Mp3File(MP3_WITH_INCOMPLETE_MPEG_FRAME, 256, false);
    testShouldInitialiseProperlyWhenNotScanningFile(mp3File);
  }

  @Test
  public void shouldInitialiseProperlyWhenNotScanningFileForFileConstructor() throws Exception {
    Mp3File mp3File = new Mp3File(new File(MP3_WITH_INCOMPLETE_MPEG_FRAME), 256, false);
    testShouldInitialiseProperlyWhenNotScanningFile(mp3File);
  }

  private void testShouldInitialiseProperlyWhenNotScanningFile(Mp3File mp3File) {
    assertTrue(mp3File.hasId3v1Tag());
    assertTrue(mp3File.hasId3v2Tag());
  }

  @Test
  public void shouldRemoveId3v1Tag() throws Exception {
    testShouldRemoveId3v1Tag(new Mp3File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS));
  }

  @Test
  public void shouldRemoveId3v1TagForFileConstructor() throws Exception {
    File filename = new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
    testShouldRemoveId3v1Tag(new Mp3File(filename));
  }

  private void testShouldRemoveId3v1Tag(Mp3File mp3File) throws Exception {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.removeId3v1Tag();
      mp3File.save(saveFilename);
      Mp3File newMp3File = new Mp3File(saveFilename);
      assertFalse(newMp3File.hasId3v1Tag());
      assertTrue(newMp3File.hasId3v2Tag());
      assertTrue(newMp3File.hasCustomTag());
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  @Test
  public void shouldRemoveId3v2Tag() throws Exception {
    testShouldRemoveId3v2Tag(new Mp3File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS));
  }

  @Test
  public void shouldRemoveId3v2TagForFileConstructor() throws Exception {
    File filename = new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
    testShouldRemoveId3v2Tag(new Mp3File(filename));
  }

  private void testShouldRemoveId3v2Tag(Mp3File mp3File) throws Exception {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.removeId3v2Tag();
      mp3File.save(saveFilename);
      Mp3File newMp3File = new Mp3File(saveFilename);
      assertTrue(newMp3File.hasId3v1Tag());
      assertFalse(newMp3File.hasId3v2Tag());
      assertTrue(newMp3File.hasCustomTag());
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  @Test
  public void shouldRemoveCustomTag() throws Exception {
    testShouldRemoveCustomTag(new Mp3File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS));
  }

  @Test
  public void shouldRemoveCustomTagForFileConstructor() throws Exception {
    File filename = new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
    testShouldRemoveCustomTag(new Mp3File(filename));
  }

  private void testShouldRemoveCustomTag(Mp3File mp3File) throws Exception {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.removeCustomTag();
      mp3File.save(saveFilename);
      Mp3File newMp3File = new Mp3File(saveFilename);
      assertTrue(newMp3File.hasId3v1Tag());
      assertTrue(newMp3File.hasId3v2Tag());
      assertFalse(newMp3File.hasCustomTag());
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  @Test
  public void shouldRemoveId3v1AndId3v2AndCustomTags() throws Exception {
    testShouldRemoveId3v1AndId3v2AndCustomTags(new Mp3File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS));
  }

  @Test
  public void shouldRemoveId3v1AndId3v2AndCustomTagsForFileConstructor() throws Exception {
    File filename = new File(MP3_WITH_ID3V1_AND_ID3V23_AND_CUSTOM_TAGS);
    testShouldRemoveId3v1AndId3v2AndCustomTags(new Mp3File(filename));
  }

  private void testShouldRemoveId3v1AndId3v2AndCustomTags(Mp3File mp3File) throws Exception {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.removeId3v1Tag();
      mp3File.removeId3v2Tag();
      mp3File.removeCustomTag();
      mp3File.save(saveFilename);
      Mp3File newMp3File = new Mp3File(saveFilename);
      assertFalse(newMp3File.hasId3v1Tag());
      assertFalse(newMp3File.hasId3v2Tag());
      assertFalse(newMp3File.hasCustomTag());
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  private Mp3File copyAndCheckTestMp3WithCustomTag(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException, NotSupportedException {
    Mp3File mp3File = loadAndCheckTestMp3WithCustomTag(filename, bufferLength);
    return copyAndCheckTestMp3WithCustomTag(mp3File);
  }

  private Mp3File copyAndCheckTestMp3WithCustomTag(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException, NotSupportedException {
    Mp3File mp3File = loadAndCheckTestMp3WithCustomTag(filename, bufferLength);
    return copyAndCheckTestMp3WithCustomTag(mp3File);
  }

  private Mp3File copyAndCheckTestMp3WithCustomTag(Mp3File mp3File) throws NotSupportedException, IOException, UnsupportedTagException, InvalidDataException {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.save(saveFilename);
      Mp3File copyMp3file = loadAndCheckTestMp3WithCustomTag(saveFilename, 5000);
      assertEquals(mp3File.getId3v1Tag(), copyMp3file.getId3v1Tag());
      assertEquals(mp3File.getId3v2Tag(), copyMp3file.getId3v2Tag());
      assertArrayEquals(mp3File.getCustomTag(), copyMp3file.getCustomTag());
      return copyMp3file;
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  private Mp3File copyAndCheckTestMp3WithUnicodeFields(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException, NotSupportedException {
    Mp3File mp3File = loadAndCheckTestMp3WithUnicodeFields(filename, bufferLength);
    return copyAndCheckTestMp3WithUnicodeFields(mp3File);
  }

  private Mp3File copyAndCheckTestMp3WithUnicodeFields(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException, NotSupportedException {
    Mp3File mp3File = loadAndCheckTestMp3WithUnicodeFields(filename, bufferLength);
    return copyAndCheckTestMp3WithUnicodeFields(mp3File);
  }

  private Mp3File copyAndCheckTestMp3WithUnicodeFields(Mp3File mp3File) throws NotSupportedException, IOException, UnsupportedTagException, InvalidDataException {
    String saveFilename = mp3File.getFilename() + ".copy";
    try {
      mp3File.save(saveFilename);
      Mp3File copyMp3file = loadAndCheckTestMp3WithUnicodeFields(saveFilename, 5000);
      assertEquals(mp3File.getId3v2Tag(), copyMp3file.getId3v2Tag());
      return copyMp3file;
    } finally {
      TestHelper.deleteFile(saveFilename);
    }
  }

  private Mp3File loadAndCheckTestMp3WithNoTags(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithNoTags(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithNoTags(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithNoTags(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithNoTags(Mp3File mp3File) {
    assertEquals(0x000, mp3File.getXingOffset());
    assertEquals(0x1A1, mp3File.getStartOffset());
    assertEquals(0xB34, mp3File.getEndOffset());
    assertFalse(mp3File.hasId3v1Tag());
    assertFalse(mp3File.hasId3v2Tag());
    assertFalse(mp3File.hasCustomTag());
    return mp3File;
  }

  private Mp3File loadAndCheckTestMp3WithTags(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithTags(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithTags(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithTags(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithTags(Mp3File mp3File) {
    assertEquals(0x44B, mp3File.getXingOffset());
    assertEquals(0x5EC, mp3File.getStartOffset());
    assertEquals(0xF7F, mp3File.getEndOffset());
    assertTrue(mp3File.hasId3v1Tag());
    assertTrue(mp3File.hasId3v2Tag());
    assertFalse(mp3File.hasCustomTag());
    return mp3File;
  }

  private Mp3File loadAndCheckTestMp3WithUnicodeFields(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithUnicodeFields(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithUnicodeFields(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithUnicodeFields(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithUnicodeFields(Mp3File mp3File) {
    assertEquals(0x0CA, mp3File.getXingOffset());
    assertEquals(0x26B, mp3File.getStartOffset());
    assertEquals(0xBFE, mp3File.getEndOffset());
    assertFalse(mp3File.hasId3v1Tag());
    assertTrue(mp3File.hasId3v2Tag());
    assertFalse(mp3File.hasCustomTag());
    return mp3File;
  }

  private Mp3File loadAndCheckTestMp3WithCustomTag(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithCustomTag(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithCustomTag(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = loadAndCheckTestMp3(filename, bufferLength);
    return loadAndCheckTestMp3WithCustomTag(mp3File);
  }

  private Mp3File loadAndCheckTestMp3WithCustomTag(Mp3File mp3File) {
    assertEquals(0x44B, mp3File.getXingOffset());
    assertEquals(0x5EC, mp3File.getStartOffset());
    assertEquals(0xF7F, mp3File.getEndOffset());
    assertTrue(mp3File.hasId3v1Tag());
    assertTrue(mp3File.hasId3v2Tag());
    assertTrue(mp3File.hasCustomTag());
    return mp3File;
  }

  private Mp3File loadAndCheckTestMp3(String filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = new Mp3File(filename, bufferLength);
    return loadAndCheckTestMp3(mp3File);
  }

  private Mp3File loadAndCheckTestMp3(File filename, int bufferLength) throws IOException, UnsupportedTagException, InvalidDataException {
    Mp3File mp3File = new Mp3File(filename, bufferLength);
    return loadAndCheckTestMp3(mp3File);
  }

  private Mp3File loadAndCheckTestMp3(Mp3File mp3File) {
    assertTrue(mp3File.hasXingFrame());
    assertEquals(6, mp3File.getFrameCount());
    assertEquals(MpegFrame.MPEG_VERSION_1_0, mp3File.getVersion());
    assertEquals(MpegFrame.MPEG_LAYER_3, mp3File.getLayer());
    assertEquals(44100, mp3File.getSampleRate());
    assertEquals(MpegFrame.CHANNEL_MODE_JOINT_STEREO, mp3File.getChannelMode());
    assertEquals(MpegFrame.EMPHASIS_NONE, mp3File.getEmphasis());
    assertTrue(mp3File.isOriginal());
    assertFalse(mp3File.isCopyright());
    assertEquals(128, mp3File.getXingBitrate());
    assertEquals(125, mp3File.getBitrate());
    assertEquals(1, (mp3File.getBitrates().get(224)).getValue());
    assertEquals(1, (mp3File.getBitrates().get(112)).getValue());
    assertEquals(2, (mp3File.getBitrates().get(96)).getValue());
    assertEquals(1, (mp3File.getBitrates().get(192)).getValue());
    assertEquals(1, (mp3File.getBitrates().get(32)).getValue());
    assertEquals(156, mp3File.getLengthInMilliseconds());
    return mp3File;
  }

  private void assertNoTemporaryFiles(java.nio.file.Path directory) throws IOException {
    try (DirectoryStream<java.nio.file.Path> temporaryFiles = Files.newDirectoryStream(directory, "mp3agic-*.tmp")) {
      assertFalse("Temporary save file should have been removed", temporaryFiles.iterator().hasNext());
    }
  }

  private void deleteDirectoryContents(java.nio.file.Path directory) throws IOException {
    try (DirectoryStream<java.nio.file.Path> files = Files.newDirectoryStream(directory)) {
      for (java.nio.file.Path file : files) {
        Files.deleteIfExists(file);
      }
    }
    Files.deleteIfExists(directory);
  }

  private static class Mp3FileForTesting extends Mp3File {

    int preScanResult;

    public Mp3FileForTesting(String filename) throws IOException {
      SeekableByteChannel file = Files.newByteChannel(Paths.get(filename), StandardOpenOption.READ);
      preScanResult = preScanFile(file);
    }

    public Mp3FileForTesting(File filename) throws IOException {
      SeekableByteChannel file = Files.newByteChannel(filename.toPath(), StandardOpenOption.READ);
      preScanResult = preScanFile(file);
    }
  }
}
