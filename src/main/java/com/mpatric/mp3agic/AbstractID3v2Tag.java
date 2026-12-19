package com.mpatric.mp3agic;

import java.io.UnsupportedEncodingException;
import java.util.*;

public abstract class AbstractID3v2Tag implements ID3v2 {

  public static final String ID_IMAGE = "APIC";
  public static final String ID_ENCODER = "TENC";
  public static final String ID_URL = "WXXX";
  public static final String ID_ARTIST_URL = "WOAR";
  public static final String ID_COMMERCIAL_URL = "WCOM";
  public static final String ID_COPYRIGHT_URL = "WCOP";
  public static final String ID_AUDIOFILE_URL = "WOAF";
  public static final String ID_AUDIOSOURCE_URL = "WOAS";
  public static final String ID_RADIOSTATION_URL = "WORS";
  public static final String ID_PAYMENT_URL = "WPAY";
  public static final String ID_PUBLISHER_URL = "WPUB";
  public static final String ID_COPYRIGHT = "TCOP";
  public static final String ID_ORIGINAL_ARTIST = "TOPE";
  public static final String ID_BPM = "TBPM";
  public static final String ID_COMPOSER = "TCOM";
  public static final String ID_PUBLISHER = "TPUB";
  public static final String ID_COMMENT = "COMM";
  public static final String ID_TEXT_LYRICS = "USLT";
  public static final String ID_GENRE = "TCON";
  public static final String ID_YEAR = "TYER";
  public static final String ID_DATE = "TDAT";
  public static final String ID_ALBUM = "TALB";
  public static final String ID_TITLE = "TIT2";
  public static final String ID_KEY = "TKEY";
  public static final String ID_ARTIST = "TPE1";
  public static final String ID_ALBUM_ARTIST = "TPE2";
  public static final String ID_TRACK = "TRCK";
  public static final String ID_PART_OF_SET = "TPOS";
  public static final String ID_COMPILATION = "TCMP";
  public static final String ID_CHAPTER_TOC = "CTOC";
  public static final String ID_CHAPTER = "CHAP";
  public static final String ID_GROUPING = "TIT1";
  public static final String ID_RATING = "POPM";
  public static final String ID_IMAGE_OBSELETE = "PIC";
  public static final String ID_ENCODER_OBSELETE = "TEN";
  public static final String ID_URL_OBSELETE = "WXX";
  public static final String ID_COPYRIGHT_OBSELETE = "TCR";
  public static final String ID_ORIGINAL_ARTIST_OBSELETE = "TOA";
  public static final String ID_BPM_OBSELETE = "TBP";
  public static final String ID_COMPOSER_OBSELETE = "TCM";
  public static final String ID_PUBLISHER_OBSELETE = "TBP";
  public static final String ID_COMMENT_OBSELETE = "COM";
  public static final String ID_GENRE_OBSELETE = "TCO";
  public static final String ID_YEAR_OBSELETE = "TYE";
  public static final String ID_DATE_OBSELETE = "TDA";
  public static final String ID_ALBUM_OBSELETE = "TAL";
  public static final String ID_TITLE_OBSELETE = "TT2";
  public static final String ID_KEY_OBSELETE = "TKE";
  public static final String ID_ARTIST_OBSELETE = "TP1";
  public static final String ID_ALBUM_ARTIST_OBSELETE = "TP2";
  public static final String ID_TRACK_OBSELETE = "TRK";
  public static final String ID_PART_OF_SET_OBSELETE = "TPA";
  public static final String ID_COMPILATION_OBSELETE = "TCP";
  public static final String ID_GROUPING_OBSELETE = "TT1";

  // New Frame ID definitions
  public static final String ID_CONDUCTOR_REFINEMENT = "TPE3";
  public static final String ID_SUBTITLE_DESCRIPTION_REFINEMENT = "TIT3";
  public static final String ID_LENGTH = "TLEN";
  public static final String ID_MIX_ARTIST = "TPE4";
  public static final String ID_MIX_ARTIST_OBSELETE = "TP4";
  public static final String ID_LYRICIST = "TEXT";
  public static final String ID_LYRICIST_OBSELETE = "TXT";
  public static final String ID_ENGINEER_DESCRIPTION = "Engineer";

  public static final byte PICTURETYPE_OTHER = 0x0;
  public static final byte PICTURETYPE_32PXICON = 0x1;
  public static final byte PICTURETYPE_OTHERICON = 0x2;
  public static final byte PICTURETYPE_FRONTCOVER = 0x3;
  public static final byte PICTURETYPE_BACKCOVER = 0x4;
  public static final byte PICTURETYPE_LEAFLET = 0x5;
  public static final byte PICTURETYPE_MEDIA = 0x6;
  public static final byte PICTURETYPE_LEADARTIST = 0x7;
  public static final byte PICTURETYPE_ARTIST = 0x8;
  public static final byte PICTURETYPE_CONDUCTOR = 0x9;
  public static final byte PICTURETYPE_BAND = 0xA;
  public static final byte PICTURETYPE_COMPOSER = 0xB;
  public static final byte PICTURETYPE_LYRICIST = 0xC;
  public static final byte PICTURETYPE_RECORDINGLOCATION = 0xD;
  public static final byte PICTURETYPE_DURING_RECORDING = 0xE;
  public static final byte PICTURETYPE_DURING_PERFORMANCE = 0xF;
  public static final byte PICTURETYPE_SCREEN_CAPTURE = 0x10;
  public static final byte PICTURETYPE_ILLUSTRATION = 0x12;
  public static final byte PICTURETYPE_BAND_LOGOTYPE = 0x13;
  public static final byte PICTURETYPE_PUBLISHER_LOGOTYPE = 0x14;


  protected static final String TAG = "ID3";
  protected static final String FOOTER_TAG = "3DI";
  protected static final int HEADER_LENGTH = 10;
  protected static final int FOOTER_LENGTH = 10;
  protected static final int MAJOR_VERSION_OFFSET = 3;
  protected static final int MINOR_VERSION_OFFSET = 4;
  protected static final int FLAGS_OFFSET = 5;
  protected static final int DATA_LENGTH_OFFSET = 6;
  protected static final int FOOTER_BIT = 4;
  protected static final int EXPERIMENTAL_BIT = 5;
  protected static final int EXTENDED_HEADER_BIT = 6;
  protected static final int COMPRESSION_BIT = 6;
  protected static final int UNSYNCHRONISATION_BIT = 7;
  protected static final int PADDING_LENGTH = 256;
  private static final String ITUNES_COMMENT_DESCRIPTION = "iTunNORM";
  private final Map<String, ID3v2FrameSet> frameSets;
  protected boolean unsynchronisation = false;
  protected boolean extendedHeader = false;
  protected boolean experimental = false;
  protected boolean footer = false;
  protected boolean compression = false;
  protected boolean padding = false;
  protected String version = null;
  private int dataLength = 0;
  private int extendedHeaderLength;
  private byte[] extendedHeaderData;
  private boolean obseleteFormat = false;

  public AbstractID3v2Tag() {
    frameSets = new TreeMap<>();
  }

  public AbstractID3v2Tag(byte[] bytes) throws NoSuchTagException, UnsupportedTagException, InvalidDataException {
    this(bytes, false);
  }

  public AbstractID3v2Tag(byte[] bytes, boolean obseleteFormat) throws NoSuchTagException, UnsupportedTagException, InvalidDataException {
    frameSets = new TreeMap<>();
    this.obseleteFormat = obseleteFormat;
    unpackTag(bytes);
  }

  @Override
  public byte[] toBytes() throws NotSupportedException {
    byte[] bytes = new byte[getLength()];
    packTag(bytes);
    return bytes;
  }

  public void packTag(byte[] bytes) throws NotSupportedException {
    int offset = packHeader(bytes, 0);
    if (extendedHeader) {
      offset = packExtendedHeader(bytes, offset);
    }
    offset = packFrames(bytes, offset);
    if (footer) {
      offset = packFooter(bytes, dataLength);
    }
  }

  public int packFrames(byte[] bytes, int offset) throws NotSupportedException {
    int newOffset = packSpecifiedFrames(bytes, offset, null, "APIC");
    newOffset = packSpecifiedFrames(bytes, newOffset, "APIC", null);
    return newOffset;
  }

  @Override
  public String getVersion() {
    return version;
  }

  @Override
  public int getDataLength() {
    if (dataLength == 0) {
      dataLength = calculateDataLength();
    }
    return dataLength;
  }

  @Override
  public int getLength() {
    return getDataLength() + HEADER_LENGTH;
  }

  @Override
  public Map<String, ID3v2FrameSet> getFrameSets() {
    return frameSets;
  }

  @Override
  public boolean getPadding() {
    return padding;
  }

  @Override
  public void setPadding(boolean padding) {
    if (this.padding != padding) {
      invalidateDataLength();
      this.padding = padding;
    }
  }

  @Override
  public boolean hasFooter() {
    return footer;
  }

  @Override
  public void setFooter(boolean footer) {
    if (this.footer != footer) {
      invalidateDataLength();
      this.footer = footer;
    }
  }

  @Override
  public boolean hasUnsynchronisation() {
    return unsynchronisation;
  }

  @Override
  public void setUnsynchronisation(boolean unsynchronisation) {
    if (this.unsynchronisation != unsynchronisation) {
      invalidateDataLength();
      this.unsynchronisation = unsynchronisation;
    }
  }

  @Override
  public boolean getObseleteFormat() {
    return obseleteFormat;
  }

  @Override
  public String getConductorRefinement() {
    ID3v2TextFrameData frameData = extractTextFrameData(ID_CONDUCTOR_REFINEMENT);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setConductorRefinement(String conductor) {
    clearFrameIfEmpty(ID_CONDUCTOR_REFINEMENT, conductor);
    if (conductor != null && !conductor.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(conductor));
      addFrame(createFrame(ID_CONDUCTOR_REFINEMENT, frameData.toBytes()), true);
    }
  }

  @Override
  public String getSubtitleRefinement() {
    ID3v2TextFrameData frameData = extractTextFrameData(ID_SUBTITLE_DESCRIPTION_REFINEMENT);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setSubtitleRefinement(String subtitle) {
    clearFrameIfEmpty(ID_SUBTITLE_DESCRIPTION_REFINEMENT, subtitle);
    if (subtitle != null && !subtitle.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(subtitle));
      addFrame(createFrame(ID_SUBTITLE_DESCRIPTION_REFINEMENT, frameData.toBytes()), true);
    }
  }

  @Override
  public String getEncLength() {
    ID3v2TextFrameData frameData = extractTextFrameData(ID_LENGTH);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setEncLength(String length) {
    clearFrameIfEmpty(ID_LENGTH, length);
    if (length != null && !length.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(length));
      addFrame(createFrame(ID_LENGTH, frameData.toBytes()), true);
    }
  }

  @Override
  public String getMixArtist() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_MIX_ARTIST_OBSELETE : ID_MIX_ARTIST);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setMixArtist(String mixArtist) {
    clearFrameIfEmpty(obseleteFormat ? ID_MIX_ARTIST_OBSELETE : ID_MIX_ARTIST, mixArtist);
    if (mixArtist != null && !mixArtist.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(mixArtist));
      addFrame(createFrame(obseleteFormat ? ID_MIX_ARTIST_OBSELETE : ID_MIX_ARTIST, frameData.toBytes()), true);
    }
  }

  @Override
  public String getLyricist() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_LYRICIST_OBSELETE : ID_LYRICIST);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setLyricist(String lyricist) {
    clearFrameIfEmpty(obseleteFormat ? ID_LYRICIST_OBSELETE : ID_LYRICIST, lyricist);
    if (lyricist != null && !lyricist.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(lyricist));
      addFrame(createFrame(obseleteFormat ? ID_LYRICIST_OBSELETE : ID_LYRICIST, frameData.toBytes()), true);
    }
  }

  @Override
  public String getEngineer() {
    return getCustomText(ID_ENGINEER_DESCRIPTION);
  }

  @Override
  public void setEngineer(String engineer) {
    if (engineer == null || engineer.isEmpty()) clearCustomText(ID_ENGINEER_DESCRIPTION);
    if (engineer != null && !engineer.isEmpty()) {
      invalidateDataLength();
      setCustomText(ID_ENGINEER_DESCRIPTION, engineer);
    }
  }

  @Override
  public String getTrack() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_TRACK_OBSELETE : ID_TRACK);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setTrack(String track) {
    clearFrameIfEmpty(obseleteFormat ? ID_TRACK_OBSELETE : ID_TRACK, track);
    if (track != null && !track.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(track));
      addFrame(createFrame(ID_TRACK, frameData.toBytes()), true);
    }
  }

  @Override
  public String getPartOfSet() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_PART_OF_SET_OBSELETE : ID_PART_OF_SET);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setPartOfSet(String partOfSet) {
    clearFrameIfEmpty(obseleteFormat ? ID_PART_OF_SET_OBSELETE : ID_PART_OF_SET, partOfSet);
    if (partOfSet != null && !partOfSet.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(partOfSet));
      addFrame(createFrame(ID_PART_OF_SET, frameData.toBytes()), true);
    }
  }

  @Override
  public boolean isCompilation() {
    // unofficial frame used by iTunes
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_COMPILATION_OBSELETE : ID_COMPILATION);
    if (frameData != null && frameData.getText() != null) return "1".equals(frameData.getText().toString());
    return false;
  }

  @Override
  public void setCompilation(boolean compilation) {
    invalidateDataLength();
    ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(compilation ? "1" : "0"));
    addFrame(createFrame(ID_COMPILATION, frameData.toBytes()), true);
  }

  @Override
  public String getGrouping() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_GROUPING_OBSELETE : ID_GROUPING);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setGrouping(String grouping) {
    clearFrameIfEmpty(obseleteFormat ? ID_GROUPING_OBSELETE : ID_GROUPING, grouping);
    if (grouping != null && !grouping.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(grouping));
      addFrame(createFrame(ID_GROUPING, frameData.toBytes()), true);
    }
  }

  @Override
  public String getArtist() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ARTIST_OBSELETE : ID_ARTIST);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setArtist(String artist) {
    clearFrameIfEmpty(obseleteFormat ? ID_ARTIST_OBSELETE : ID_ARTIST, artist);
    if (artist != null && !artist.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(artist));
      addFrame(createFrame(ID_ARTIST, frameData.toBytes()), true);
    }
  }

  @Override
  public List<String> getArtistList() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ARTIST_OBSELETE : ID_ARTIST);
    if (frameData != null && frameData.getText() != null) {
      return Arrays.asList(frameData.getText().toStringList());
    }
    return null;
  }

  @Override
  public String getAlbumArtist() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ALBUM_ARTIST_OBSELETE : ID_ALBUM_ARTIST);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setAlbumArtist(String albumArtist) {
    clearFrameIfEmpty(obseleteFormat ? ID_ALBUM_ARTIST_OBSELETE : ID_ALBUM_ARTIST, albumArtist);
    if (albumArtist != null && !albumArtist.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(albumArtist));
      addFrame(createFrame(ID_ALBUM_ARTIST, frameData.toBytes()), true);
    }
  }

  @Override
  public String getTitle() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_TITLE_OBSELETE : ID_TITLE);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setTitle(String title) {
    clearFrameIfEmpty(obseleteFormat ? ID_TITLE_OBSELETE : ID_TITLE, title);
    if (title != null && !title.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(title));
      addFrame(createFrame(ID_TITLE, frameData.toBytes()), true);
    }
  }

  @Override
  public String getAlbum() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ALBUM_OBSELETE : ID_ALBUM);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setAlbum(String album) {
    clearFrameIfEmpty(obseleteFormat ? ID_ALBUM_OBSELETE : ID_ALBUM, album);
    if (album != null && !album.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(album));
      addFrame(createFrame(ID_ALBUM, frameData.toBytes()), true);
    }
  }

  @Override
  public String getYear() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_YEAR_OBSELETE : ID_YEAR);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setYear(String year) {
    clearFrameIfEmpty(obseleteFormat ? ID_YEAR_OBSELETE : ID_YEAR, year);
    if (year != null && !year.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(year));
      addFrame(createFrame(ID_YEAR, frameData.toBytes()), true);
    }
  }

  @Override
  public String getDate() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_DATE_OBSELETE : ID_DATE);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setDate(String date) {
    clearFrameIfEmpty(obseleteFormat ? ID_DATE_OBSELETE : ID_DATE, date);
    if (date != null && !date.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(date));
      addFrame(createFrame(ID_DATE, frameData.toBytes()), true);
    }
  }

  @Override
  public int getGenre() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_GENRE_OBSELETE : ID_GENRE);
    if (frameData == null || frameData.getText() == null) {
      return -1;
    }
    return getGenre(frameData.getText().toString());
  }

  @Override
  public void setGenre(int genre) {
    if (genre >= 0) {
      invalidateDataLength();
      String genreDescription = genre < ID3v1Genres.GENRES.length ? ID3v1Genres.GENRES[genre] : "";
      String combinedGenre = "(" + (genre) + ")" + genreDescription;
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(combinedGenre));
      addFrame(createFrame(ID_GENRE, frameData.toBytes()), true);
    } else {
      clearFrameSet(obseleteFormat ? ID_GENRE_OBSELETE : ID_GENRE);
    }
  }

  @Override
  public int getBPM() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_BPM_OBSELETE : ID_BPM);
    if (frameData == null || frameData.getText() == null) {
      return -1;
    }
    String bpmStr = frameData.getText().toString();
    try {
      return Integer.parseInt(bpmStr);
    } catch (NumberFormatException e) {
      // try float as some utilities add BPM like 67.8, or 67,8
      return (int) Float.parseFloat(bpmStr.trim().replaceAll(",", "."));
    }
  }

  @Override
  public void setBPM(int bpm) {
    if (bpm >= 0) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(Integer.toString(bpm)));
      addFrame(createFrame(ID_BPM, frameData.toBytes()), true);
    } else {
      clearFrameSet(obseleteFormat ? ID_BPM_OBSELETE : ID_BPM);
    }
  }

  @Override
  public String getKey() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_KEY_OBSELETE : ID_KEY);
    if (frameData == null || frameData.getText() == null) {
      return null;
    }
    return frameData.getText().toString();
  }

  @Override
  public void setKey(String key) {
    clearFrameIfEmpty(obseleteFormat ? ID_KEY_OBSELETE : ID_KEY, key);
    if (key != null && !key.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(key));
      addFrame(createFrame(ID_KEY, frameData.toBytes()), true);
    }
  }

  @Override
  public String getGenreDescription() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_GENRE_OBSELETE : ID_GENRE);
    if (frameData == null || frameData.getText() == null) {
      return null;
    }
    String text = frameData.getText().toString();
    if (text != null) {
      int genreNum = getGenre(text);
      if (genreNum >= 0 && genreNum < ID3v1Genres.GENRES.length) {
        return ID3v1Genres.GENRES[genreNum];
      } else {
        String description = extractGenreDescription(text);
        if (description != null && !description.isEmpty()) {
          return description;
        }
      }
    }
    return null;
  }

  @Override
  public void setGenreDescription(String text) throws IllegalArgumentException {
    if (text == null || text.isEmpty()) {
      clearFrameSet(obseleteFormat ? ID_GENRE_OBSELETE : ID_GENRE);
      return;
    }
    int genreNum = ID3v1Genres.matchGenreDescription(text);
    if (genreNum < 0) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(text));
      addFrame(createFrame(ID_GENRE, frameData.toBytes()), true);
    } else {
      setGenre(genreNum);
    }
  }

  @Override
  public String getComment() {
    ID3v2CommentFrameData frameData = extractCommentFrameData(obseleteFormat ? ID_COMMENT_OBSELETE : ID_COMMENT, false);
    if (frameData != null && frameData.getComment() != null) return frameData.getComment().toString();
    return null;
  }

  @Override
  public void setComment(String comment) {
    if (comment == null || comment.isEmpty()) clearComment(false);
    if (comment != null && !comment.isEmpty()) {
      invalidateDataLength();
      ID3v2CommentFrameData frameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), "eng", null, new EncodedText(comment));
      addFrame(createFrame(ID_COMMENT, frameData.toBytes()), true);
    }
  }

  @Override
  public String getItunesComment() {
    ID3v2CommentFrameData frameData = extractCommentFrameData(obseleteFormat ? ID_COMMENT_OBSELETE : ID_COMMENT, true);
    if (frameData != null && frameData.getComment() != null) return frameData.getComment().toString();
    return null;
  }

  @Override
  public void setItunesComment(String itunesComment) {
    if (itunesComment == null || itunesComment.isEmpty()) clearComment(true);
    if (itunesComment != null && !itunesComment.isEmpty()) {
      invalidateDataLength();
      ID3v2CommentFrameData frameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), "eng", new EncodedText(ITUNES_COMMENT_DESCRIPTION), new EncodedText(itunesComment));
      addFrame(createFrame(ID_COMMENT, frameData.toBytes()), true);
    }
  }

  @Override
  public String getLyrics() {
    ID3v2CommentFrameData frameData;
    if (obseleteFormat)
      return null;
    else
      frameData = extractLyricsFrameData(ID_TEXT_LYRICS);

    if (frameData != null)
      return frameData.getComment().toString();

    return null;
  }

  @Override
  public void setLyrics(String lyrics) {
    clearFrameIfEmpty(ID_TEXT_LYRICS, lyrics);
    if (lyrics != null && !lyrics.isEmpty()) {
      invalidateDataLength();
      ID3v2CommentFrameData frameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), "xxx", null, new EncodedText(lyrics));
      addFrame(createFrame(ID_TEXT_LYRICS, frameData.toBytes()), true);
    }
  }

  @Override
  public String getComposer() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_COMPOSER_OBSELETE : ID_COMPOSER);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setComposer(String composer) {
    clearFrameIfEmpty(obseleteFormat ? ID_COMPOSER_OBSELETE : ID_COMPOSER, composer);
    if (composer != null && !composer.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(composer));
      addFrame(createFrame(ID_COMPOSER, frameData.toBytes()), true);
    }
  }

  @Override
  public String getPublisher() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_PUBLISHER_OBSELETE : ID_PUBLISHER);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setPublisher(String publisher) {
    clearFrameIfEmpty(obseleteFormat ? ID_PUBLISHER_OBSELETE : ID_PUBLISHER, publisher);
    if (publisher != null && !publisher.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(publisher));
      addFrame(createFrame(ID_PUBLISHER, frameData.toBytes()), true);
    }
  }

  @Override
  public String getOriginalArtist() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ORIGINAL_ARTIST_OBSELETE : ID_ORIGINAL_ARTIST);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setOriginalArtist(String originalArtist) {
    clearFrameIfEmpty(obseleteFormat ? ID_ORIGINAL_ARTIST_OBSELETE : ID_ORIGINAL_ARTIST, originalArtist);
    if (originalArtist != null && !originalArtist.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(originalArtist));
      addFrame(createFrame(ID_ORIGINAL_ARTIST, frameData.toBytes()), true);
    }
  }

  @Override
  public String getCopyright() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_COPYRIGHT_OBSELETE : ID_COPYRIGHT);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setCopyright(String copyright) {
    clearFrameIfEmpty(obseleteFormat ? ID_COPYRIGHT_OBSELETE : ID_COPYRIGHT, copyright);
    if (copyright != null && !copyright.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(copyright));
      addFrame(createFrame(ID_COPYRIGHT, frameData.toBytes()), true);
    }
  }

  @Override
  public String getArtistUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_ARTIST_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setArtistUrl(String url) {
    clearFrameIfEmpty(ID_ARTIST_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_ARTIST_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getCommercialUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_COMMERCIAL_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setCommercialUrl(String url) {
    clearFrameIfEmpty(ID_COMMERCIAL_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_COMMERCIAL_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getCopyrightUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_COPYRIGHT_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setCopyrightUrl(String url) {
    clearFrameIfEmpty(ID_COPYRIGHT_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_COPYRIGHT_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getCustomText(String description) {
    ID3v2TXXXFrameData frameData = ID3v2TXXXFrameData.extract(
      frameSets,
      unsynchronisation,
      description);

    if (frameData != null) {
      return frameData.getValue().toString();
    }

    return null;
  }

  @Override
  public void setCustomText(String description, String value) {
    if (value == null || value.isEmpty()) {
      clearCustomText(description);
      return;
    }
    invalidateDataLength();
    ID3v2TXXXFrameData.createOrAddField(
      frameSets,
      unsynchronisation,
      description,
      value,
      true);
  }

  @Override
  public String getAudiofileUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_AUDIOFILE_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setAudiofileUrl(String url) {
    clearFrameIfEmpty(ID_AUDIOFILE_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_AUDIOFILE_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getAudioSourceUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_AUDIOSOURCE_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setAudioSourceUrl(String url) {
    clearFrameIfEmpty(ID_AUDIOSOURCE_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_AUDIOSOURCE_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getRadiostationUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_RADIOSTATION_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setRadiostationUrl(String url) {
    clearFrameIfEmpty(ID_RADIOSTATION_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_RADIOSTATION_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getPaymentUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_PAYMENT_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setPaymentUrl(String url) {
    clearFrameIfEmpty(ID_PAYMENT_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_PAYMENT_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getPublisherUrl() {
    ID3v2WWWFrameData frameData = extractWWWFrameData(ID_PUBLISHER_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setPublisherUrl(String url) {
    clearFrameIfEmpty(ID_PUBLISHER_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2WWWFrameData frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), url);
      addFrame(createFrame(ID_PUBLISHER_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public String getUrl() {
    ID3v2UrlFrameData frameData = extractUrlFrameData(obseleteFormat ? ID_URL_OBSELETE : ID_URL);
    if (frameData != null) return frameData.getUrl();
    return null;
  }

  @Override
  public void setUrl(String url) {
    clearFrameIfEmpty(obseleteFormat ? ID_URL_OBSELETE : ID_URL, url);
    if (url != null && !url.isEmpty()) {
      invalidateDataLength();
      ID3v2UrlFrameData frameData = new ID3v2UrlFrameData(useFrameUnsynchronisation(), null, url);
      addFrame(createFrame(ID_URL, frameData.toBytes()), true);
    }
  }

  @Override
  public ArrayList<ID3v2ChapterFrameData> getChapters() {
    if (obseleteFormat) {
      return null;
    }

    return extractChapterFrameData(ID_CHAPTER);
  }

  @Override
  public void setChapters(ArrayList<ID3v2ChapterFrameData> chapters) {
    clearFrameSet(ID_CHAPTER);
    if (chapters != null && !chapters.isEmpty()) {
      invalidateDataLength();
      for (ID3v2ChapterFrameData chapter : chapters) {
        addFrame(createFrame(ID_CHAPTER, chapter.toBytes()), false);
      }
    }
  }

  @Override
  public ArrayList<ID3v2ChapterTOCFrameData> getChapterTOC() {
    if (obseleteFormat) {
      return null;
    }

    return extractChapterTOCFrameData(ID_CHAPTER_TOC);
  }

  @Override
  public void setChapterTOC(ArrayList<ID3v2ChapterTOCFrameData> toc) {
    clearFrameSet(ID_CHAPTER_TOC);
    if (toc != null && !toc.isEmpty()) {
      invalidateDataLength();
      for (ID3v2ChapterTOCFrameData ct : toc) {
        addFrame(createFrame(ID_CHAPTER_TOC, ct.toBytes()), false);
      }
    }
  }

  @Override
  public String getEncoder() {
    ID3v2TextFrameData frameData = extractTextFrameData(obseleteFormat ? ID_ENCODER_OBSELETE : ID_ENCODER);
    if (frameData != null && frameData.getText() != null) return frameData.getText().toString();
    return null;
  }

  @Override
  public void setEncoder(String encoder) {
    clearFrameIfEmpty(obseleteFormat ? ID_ENCODER_OBSELETE : ID_ENCODER, encoder);
    if (encoder != null && !encoder.isEmpty()) {
      invalidateDataLength();
      ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(encoder));
      addFrame(createFrame(ID_ENCODER, frameData.toBytes()), true);
    }
  }

  @Override
  public byte[] getAlbumImage() {
    ID3v2PictureFrameData frameData = createPictureFrameData(obseleteFormat ? ID_IMAGE_OBSELETE : ID_IMAGE);
    if (frameData != null) return frameData.getImageData();
    return null;
  }

  @Override
  public void setAlbumImage(byte[] albumImage, String mimeType) {
    setAlbumImage(albumImage, mimeType, (byte) 0, null);
  }

  @Override
  public void setAlbumImage(byte[] albumImage, String mimeType, byte imageType, String imageDescription) {
    if (albumImage == null || albumImage.length == 0) {
      removeImage(imageType);
      return;
    }
    if (albumImage != null && albumImage.length > 0 && mimeType != null && !mimeType.isEmpty()) {
      removeImage(imageType);
      invalidateDataLength();
      ID3v2PictureFrameData frameData = new ID3v2PictureFrameData(
        useFrameUnsynchronisation(), mimeType, imageType,
        null == imageDescription ? null : new EncodedText(imageDescription),
        albumImage);
      addFrame(createFrame(ID_IMAGE, frameData.toBytes()), false);
    }
  }

  @Override
  public void addImage(byte[] image, String mimeType, byte imageType, String imageDescription) {
    if (image != null && image.length > 0 && mimeType != null && !mimeType.isEmpty()) {
      invalidateDataLength();
      ID3v2PictureFrameData frameData = new ID3v2PictureFrameData(
        useFrameUnsynchronisation(), mimeType, imageType,
        null == imageDescription ? null : new EncodedText(imageDescription),
        image);
      addFrame(createFrame(ID_IMAGE, frameData.toBytes()), false);
    }
  }

  @Override
  public void clearAlbumImage() {
    clearFrameSet(obseleteFormat ? ID_IMAGE_OBSELETE : ID_IMAGE);
  }

  @Override
  public List<ID3v2PictureFrameData> getImages() {
    String imageFrameId = obseleteFormat ? ID_IMAGE_OBSELETE : ID_IMAGE;
    ID3v2FrameSet frameSet = frameSets.get(imageFrameId);
    if (frameSet == null) return Collections.emptyList();

    List<ID3v2PictureFrameData> images = new ArrayList<>();
    for (ID3v2Frame frame : frameSet.getFrames()) {
      try {
        ID3v2PictureFrameData imageData = obseleteFormat
          ? new ID3v2ObseletePictureFrameData(useFrameUnsynchronisation(), frame.getData())
          : new ID3v2PictureFrameData(useFrameUnsynchronisation(), frame.getData());
        images.add(imageData);
      } catch (InvalidDataException e) {
        // Ignore invalid image frames while preserving them in the tag.
      }
    }
    return Collections.unmodifiableList(images);
  }

  @Override
  public void removeImage(byte imageType) {
    String imageFrameId = obseleteFormat ? ID_IMAGE_OBSELETE : ID_IMAGE;
    ID3v2FrameSet frameSet = frameSets.get(imageFrameId);
    if (frameSet == null) return;

    boolean removed = frameSet.getFrames().removeIf(frame -> isImageType(frame, imageType));
    if (removed) {
      invalidateDataLength();
      if (frameSet.getFrames().isEmpty()) frameSets.remove(imageFrameId);
    }
  }

  private boolean isImageType(ID3v2Frame frame, byte imageType) {
    try {
      ID3v2PictureFrameData imageData = obseleteFormat
        ? new ID3v2ObseletePictureFrameData(useFrameUnsynchronisation(), frame.getData())
        : new ID3v2PictureFrameData(useFrameUnsynchronisation(), frame.getData());
      return imageData.getPictureType() == imageType;
    } catch (InvalidDataException e) {
      return false;
    }
  }

  @Override
  public String getAlbumImageMimeType() {
    ID3v2PictureFrameData frameData = createPictureFrameData(obseleteFormat ? ID_IMAGE_OBSELETE : ID_IMAGE);
    if (frameData != null && frameData.getMimeType() != null) return frameData.getMimeType();
    return null;
  }

  @Override
  public void clearFrameSet(String id) {
    if (frameSets.remove(id) != null) {
      invalidateDataLength();
    }
  }

  private void clearFrameIfEmpty(String id, String value) {
    if (value == null || value.isEmpty()) clearFrameSet(id);
  }

  private void clearCustomText(String description) {
    if (description == null) return;
    ID3v2FrameSet frameSet = frameSets.get(ID3v2TXXXFrameData.ID_FIELD);
    if (frameSet == null) return;

    boolean removed = frameSet.getFrames().removeIf(frame -> {
      try {
        ID3v2TXXXFrameData textFrameData = new ID3v2TXXXFrameData(useFrameUnsynchronisation(), frame.getData());
        return description.equals(textFrameData.getDescription().toString());
      } catch (InvalidDataException e) {
        return false;
      }
    });
    if (removed) {
      invalidateDataLength();
      if (frameSet.getFrames().isEmpty()) frameSets.remove(ID3v2TXXXFrameData.ID_FIELD);
    }
  }

  private void clearComment(boolean itunes) {
    String commentFrameId = obseleteFormat ? ID_COMMENT_OBSELETE : ID_COMMENT;
    ID3v2FrameSet frameSet = frameSets.get(commentFrameId);
    if (frameSet == null) return;
    if (!itunes) {
      clearFrameSet(commentFrameId);
      return;
    }

    boolean removed = frameSet.getFrames().removeIf(frame -> {
      try {
        ID3v2CommentFrameData commentFrameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), frame.getData());
        return commentFrameData.getDescription() != null
          && ITUNES_COMMENT_DESCRIPTION.equals(commentFrameData.getDescription().toString());
      } catch (InvalidDataException e) {
        return false;
      }
    });
    if (removed) {
      invalidateDataLength();
      if (frameSet.getFrames().isEmpty()) frameSets.remove(commentFrameId);
    }
  }

  @Override
  public int getWmpRating() {
    final ID3v2PopmFrameData frameData = extractPopmFrameData(ID_RATING);
    if (frameData != null && frameData.getAddress() != null) {
      return frameData.getRating();
    }
    return -1;
  }

  @Override
  public void setWmpRating(final int rating) {
    if (rating >= 0 && rating < 6) {
      invalidateDataLength();
      final ID3v2PopmFrameData frameData = new ID3v2PopmFrameData(useFrameUnsynchronisation(), rating);
      final byte[] bytes = frameData.toBytes();
      addFrame(createFrame(ID_RATING, bytes), true);
    }
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof AbstractID3v2Tag other)) return false;
    if (super.equals(obj)) return true;
    if (unsynchronisation != other.unsynchronisation) return false;
    if (extendedHeader != other.extendedHeader) return false;
    if (experimental != other.experimental) return false;
    if (footer != other.footer) return false;
    if (compression != other.compression) return false;
    if (dataLength != other.dataLength) return false;
    if (extendedHeaderLength != other.extendedHeaderLength) return false;
    if (version == null) {
      if (other.version != null) return false;
    } else if (other.version == null) return false;
    else if (!version.equals(other.version)) return false;
    if (frameSets == null) {
      return other.frameSets == null;
    } else if (other.frameSets == null) return false;
    else return frameSets.equals(other.frameSets);
  }

  protected abstract void unpackFlags(byte[] bytes);

  protected int unpackFrames(byte[] bytes, int offset, int framesLength) {
    int currentOffset = offset;
    while (currentOffset <= framesLength) {
      ID3v2Frame frame;
      try {
        frame = createFrame(bytes, currentOffset);
        addFrame(frame, false);
        currentOffset += frame.getLength();
      } catch (InvalidDataException e) {
        break;
      }
    }
    return currentOffset;
  }

  protected void addFrame(ID3v2Frame frame, boolean replace) {
    ID3v2FrameSet frameSet = frameSets.get(frame.getId());
    if (frameSet == null) {
      frameSet = new ID3v2FrameSet(frame.getId());
      frameSet.addFrame(frame);
      frameSets.put(frame.getId(), frameSet);
    } else if (replace) {
      frameSet.clear();
      frameSet.addFrame(frame);
    } else {
      frameSet.addFrame(frame);
    }
  }

  protected ID3v2Frame createFrame(byte[] bytes, int currentOffset) throws InvalidDataException {
    if (obseleteFormat) return new ID3v2ObseleteFrame(bytes, currentOffset);
    return new ID3v2Frame(bytes, currentOffset);
  }

  protected ID3v2Frame createFrame(String id, byte[] data) {
    if (obseleteFormat) return new ID3v2ObseleteFrame(id, data);
    else return new ID3v2Frame(id, data);
  }

  protected abstract void packFlags(byte[] bytes, int i);

  protected boolean useFrameUnsynchronisation() {
    return false;
  }

  protected void invalidateDataLength() {
    dataLength = 0;
  }

  protected int extractGenreNumber(String genreValue) throws NumberFormatException {
    String value = genreValue.trim();
    if (!value.isEmpty()) {
      if (value.charAt(0) == '(') {
        int pos = value.indexOf(')');
        if (pos > 0) {
          return Integer.parseInt(value.substring(1, pos));
        }
      }
    }
    return Integer.parseInt(value);
  }

  protected String extractGenreDescription(String genreValue) throws NumberFormatException {
    String value = genreValue.trim();
    if (!value.isEmpty()) {
      if (value.charAt(0) == '(') {
        int pos = value.indexOf(')');
        if (pos > 0) {
          return value.substring(pos + 1);
        }
      }
      return value;
    }
    return null;
  }

  protected ID3v2CommentFrameData extractLyricsFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      for (ID3v2Frame frame : frameSet.getFrames()) {
        ID3v2CommentFrameData frameData;
        try {
          frameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), frame.getData());
          return frameData;
        } catch (InvalidDataException e) {
          // Do nothing
        }
      }
    }
    return null;
  }

  protected ID3v2TextFrameData extractTextFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ID3v2Frame frame = frameSet.getFrames().get(0);
      ID3v2TextFrameData frameData;
      try {
        frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), frame.getData());
        return frameData;
      } catch (InvalidDataException e) {
        // do nothing
      }
    }
    return null;
  }

  private void unpackTag(byte[] bytes) throws NoSuchTagException, UnsupportedTagException, InvalidDataException {
    ID3v2TagFactory.sanityCheckTag(bytes);
    int offset = unpackHeader(bytes);
    try {
      if (extendedHeader) {
        offset = unpackExtendedHeader(bytes, offset);
      }
      int framesLength = dataLength;
      if (footer) framesLength -= 10;
      offset = unpackFrames(bytes, offset, framesLength);
      if (footer) {
        offset = unpackFooter(bytes, dataLength);
      }
    } catch (ArrayIndexOutOfBoundsException e) {
      throw new InvalidDataException("Premature end of tag", e);
    }
  }

  private int unpackHeader(byte[] bytes) throws UnsupportedTagException, InvalidDataException {
    int majorVersion = bytes[MAJOR_VERSION_OFFSET];
    int minorVersion = bytes[MINOR_VERSION_OFFSET];
    version = majorVersion + "." + minorVersion;
    if (majorVersion != 2 && majorVersion != 3 && majorVersion != 4) {
      throw new UnsupportedTagException("Unsupported version " + version);
    }
    unpackFlags(bytes);
    if ((bytes[FLAGS_OFFSET] & 0x0F) != 0) throw new UnsupportedTagException("Unrecognised bits in header");
    dataLength = BufferTools.unpackSynchsafeInteger(bytes[DATA_LENGTH_OFFSET], bytes[DATA_LENGTH_OFFSET + 1], bytes[DATA_LENGTH_OFFSET + 2], bytes[DATA_LENGTH_OFFSET + 3]);
    if (dataLength < 1) throw new InvalidDataException("Zero size tag");
    return HEADER_LENGTH;
  }

  private int unpackExtendedHeader(byte[] bytes, int offset) {
    extendedHeaderLength = BufferTools.unpackSynchsafeInteger(bytes[offset], bytes[offset + 1], bytes[offset + 2], bytes[offset + 3]) + 4;
    extendedHeaderData = BufferTools.copyBuffer(bytes, offset + 4, extendedHeaderLength);
    return extendedHeaderLength;
  }

  private int unpackFooter(byte[] bytes, int offset) throws InvalidDataException {
    if (!FOOTER_TAG.equals(BufferTools.byteBufferToStringIgnoringEncodingIssues(bytes, offset, FOOTER_TAG.length()))) {
      throw new InvalidDataException("Invalid footer");
    }
    return FOOTER_LENGTH;
  }

  private int packHeader(byte[] bytes, int offset) {
    try {
      BufferTools.stringIntoByteBuffer(TAG, 0, TAG.length(), bytes, offset);
    } catch (UnsupportedEncodingException e) {
    }
    return splitVersion(bytes, offset, HEADER_LENGTH);
  }

  private int packExtendedHeader(byte[] bytes, int offset) {
    BufferTools.packSynchsafeInteger(extendedHeaderLength, bytes, offset);
    BufferTools.copyIntoByteBuffer(extendedHeaderData, 0, extendedHeaderData.length, bytes, offset + 4);
    return offset + 4 + extendedHeaderData.length;
  }

  private int packSpecifiedFrames(byte[] bytes, int offset, String onlyId, String notId) throws NotSupportedException {
    for (ID3v2FrameSet frameSet : frameSets.values()) {
      if ((onlyId == null || onlyId.equals(frameSet.getId())) && (notId == null || !notId.equals(frameSet.getId()))) {
        for (ID3v2Frame frame : frameSet.getFrames()) {
          if (frame.getDataLength() > 0) {
            byte[] frameData = frame.toBytes();
            BufferTools.copyIntoByteBuffer(frameData, 0, frameData.length, bytes, offset);
            offset += frameData.length;
          }
        }
      }
    }
    return offset;
  }

  private int packFooter(byte[] bytes, int offset) {
    try {
      BufferTools.stringIntoByteBuffer(FOOTER_TAG, 0, FOOTER_TAG.length(), bytes, offset);
    } catch (UnsupportedEncodingException e) {
    }
    return splitVersion(bytes, offset, FOOTER_LENGTH);
  }

  private int splitVersion(byte[] bytes, int offset, int footerLength) {
    String[] s = version.split("\\.");
    if (s.length > 0) {
      byte majorVersion = Byte.parseByte(s[0]);
      bytes[offset + MAJOR_VERSION_OFFSET] = majorVersion;
    }
    if (s.length > 1) {
      byte minorVersion = Byte.parseByte(s[1]);
      bytes[offset + MINOR_VERSION_OFFSET] = minorVersion;
    }
    packFlags(bytes, offset);
    BufferTools.packSynchsafeInteger(getDataLength(), bytes, offset + DATA_LENGTH_OFFSET);
    return offset + footerLength;
  }

  private int calculateDataLength() {
    int length = 0;
    if (extendedHeader) length += extendedHeaderLength;
    if (footer) length += FOOTER_LENGTH;
    else if (padding) length += PADDING_LENGTH;
    for (ID3v2FrameSet frameSet : frameSets.values()) {
      for (ID3v2Frame frame : frameSet.getFrames()) {
        length += frame.getLength();
      }
    }
    return length;
  }

  private int getGenre(String text) {
    if (text != null && !text.isEmpty()) {
      try {
        return extractGenreNumber(text);
      } catch (NumberFormatException e) { // match genre description
        String description = extractGenreDescription(text);
        return ID3v1Genres.matchGenreDescription(description);
      }
    }
    return -1;
  }

  @Override
  public String getUserDefined(String id) {
    ID3v2TextFrameData textFrameData = extractTextFrameData(id);
    if (textFrameData != null) {
      return textFrameData.getText().toString();
    } else {
      return null;
    }
  }

  @Override
  public void setUserDefined(String id, String value) {
    if (id == null) return;
    if (value == null || value.isEmpty()) {
      clearFrameSet(id);
      return;
    }
    invalidateDataLength();
    ID3v2TextFrameData frameData = new ID3v2TextFrameData(useFrameUnsynchronisation(), new EncodedText(value));
    addFrame(createFrame(id, frameData.toBytes()), true);
  }


  private ArrayList<ID3v2ChapterFrameData> extractChapterFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ArrayList<ID3v2ChapterFrameData> chapterData = new ArrayList<>();
      List<ID3v2Frame> frames = frameSet.getFrames();
      for (ID3v2Frame frame : frames) {
        ID3v2ChapterFrameData frameData;
        try {
          frameData = new ID3v2ChapterFrameData(useFrameUnsynchronisation(),
            frame.getData());
          chapterData.add(frameData);
        } catch (InvalidDataException e) {
          // do nothing
        }
      }
      return chapterData;
    }
    return null;
  }

  private ArrayList<ID3v2ChapterTOCFrameData> extractChapterTOCFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ArrayList<ID3v2ChapterTOCFrameData> chapterData = new ArrayList<>();
      List<ID3v2Frame> frames = frameSet.getFrames();
      for (ID3v2Frame frame : frames) {
        ID3v2ChapterTOCFrameData frameData;
        try {
          frameData = new ID3v2ChapterTOCFrameData(useFrameUnsynchronisation(),
            frame.getData());
          chapterData.add(frameData);
        } catch (InvalidDataException e) {
          // do nothing
        }
      }
      return chapterData;
    }
    return null;
  }

  private ID3v2WWWFrameData extractWWWFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ID3v2Frame frame = frameSet.getFrames().get(0);
      ID3v2WWWFrameData frameData;
      try {
        frameData = new ID3v2WWWFrameData(useFrameUnsynchronisation(), frame.getData());
        return frameData;
      } catch (InvalidDataException e) {
        // do nothing
      }
    }
    return null;
  }

  private ID3v2UrlFrameData extractUrlFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ID3v2Frame frame = frameSet.getFrames().get(0);
      ID3v2UrlFrameData frameData;
      try {
        frameData = new ID3v2UrlFrameData(useFrameUnsynchronisation(), frame.getData());
        return frameData;
      } catch (InvalidDataException e) {
        // do nothing
      }
    }
    return null;
  }

  private ID3v2CommentFrameData extractCommentFrameData(String id, boolean itunes) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      for (ID3v2Frame frame : frameSet.getFrames()) {
        ID3v2CommentFrameData frameData;
        try {
          frameData = new ID3v2CommentFrameData(useFrameUnsynchronisation(), frame.getData());
          if (itunes && ITUNES_COMMENT_DESCRIPTION.equals(frameData.getDescription().toString())) {
            return frameData;
          } else if (!itunes) {
            return frameData;
          }
        } catch (InvalidDataException e) {
          // Do nothing
        }
      }
    }
    return null;
  }

  private ID3v2PictureFrameData createPictureFrameData(String id) {
    ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      ID3v2Frame frame = frameSet.getFrames().get(0);
      ID3v2PictureFrameData frameData;
      try {
        if (obseleteFormat)
          frameData = new ID3v2ObseletePictureFrameData(useFrameUnsynchronisation(), frame.getData());
        else frameData = new ID3v2PictureFrameData(useFrameUnsynchronisation(), frame.getData());
        return frameData;
      } catch (InvalidDataException e) {
        // do nothing
      }
    }
    return null;
  }

  private ID3v2PopmFrameData extractPopmFrameData(final String id) {
    final ID3v2FrameSet frameSet = frameSets.get(id);
    if (frameSet != null) {
      final ID3v2Frame frame = frameSet.getFrames().get(0);
      ID3v2PopmFrameData frameData;
      try {
        frameData = new ID3v2PopmFrameData(useFrameUnsynchronisation(), frame.getData());
        return frameData;
      } catch (final InvalidDataException e) {
        // do nothing
      }
    }
    return null;
  }
}
