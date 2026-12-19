package com.mpatric.mp3agic;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public record ID3Wrapper(ID3v1 id3v1Tag, ID3v2 id3v2Tag) {

  public String getTrack() {
    if (id3v2Tag != null && id3v2Tag.getTrack() != null && !id3v2Tag.getTrack().isEmpty()) {
      return id3v2Tag.getTrack();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getTrack();
    } else {
      return null;
    }
  }

  public void setTrack(String track) {
    if (id3v2Tag != null) {
      id3v2Tag.setTrack(track);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setTrack(track);
    }
  }

  public String getArtist() {
    if (id3v2Tag != null && id3v2Tag.getArtist() != null && !id3v2Tag.getArtist().isEmpty()) {
      return id3v2Tag.getArtist();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getArtist();
    } else {
      return null;
    }
  }

  public void setArtist(String artist) {
    if (id3v2Tag != null) {
      id3v2Tag.setArtist(artist);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setArtist(artist);
    }
  }

  public List<String> getArtistList() {
    if (id3v2Tag != null && id3v2Tag.getArtistList() != null && !id3v2Tag.getArtistList().isEmpty()) {
      return id3v2Tag.getArtistList();
    } else if (id3v1Tag != null) {
      return Collections.singletonList(id3v1Tag.getArtist());
    } else {
      return null;
    }
  }

  public String getTitle() {
    if (id3v2Tag != null && id3v2Tag.getTitle() != null && !id3v2Tag.getTitle().isEmpty()) {
      return id3v2Tag.getTitle();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getTitle();
    } else {
      return null;
    }
  }

  public void setTitle(String title) {
    if (id3v2Tag != null) {
      id3v2Tag.setTitle(title);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setTitle(title);
    }
  }

  public String getAlbum() {
    if (id3v2Tag != null && id3v2Tag.getAlbum() != null && !id3v2Tag.getAlbum().isEmpty()) {
      return id3v2Tag.getAlbum();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getAlbum();
    } else {
      return null;
    }
  }

  public void setAlbum(String album) {
    if (id3v2Tag != null) {
      id3v2Tag.setAlbum(album);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setAlbum(album);
    }
  }

  public String getYear() {
    if (id3v2Tag != null && id3v2Tag.getYear() != null && !id3v2Tag.getYear().isEmpty()) {
      return id3v2Tag.getYear();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getYear();
    } else {
      return null;
    }
  }

  public void setYear(String year) {
    if (id3v2Tag != null) {
      id3v2Tag.setYear(year);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setYear(year);
    }
  }

  public int getGenre() {
    if (id3v2Tag != null && id3v2Tag.getGenre() != -1) {
      return id3v2Tag.getGenre();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getGenre();
    } else {
      return -1;
    }
  }

  public void setGenre(int genre) {
    if (id3v2Tag != null) {
      id3v2Tag.setGenre(genre);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setGenre(genre);
    }
  }

  public String getGenreDescription() {
    if (id3v2Tag != null) {
      return id3v2Tag.getGenreDescription();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getGenreDescription();
    } else {
      return null;
    }
  }

  public void setGenreDescription(String text) {
    if (id3v2Tag != null) {
      id3v2Tag.setGenreDescription(text);
    }
  }

  public String getComment() {
    if (id3v2Tag != null && id3v2Tag.getComment() != null && !id3v2Tag.getComment().isEmpty()) {
      return id3v2Tag.getComment();
    } else if (id3v1Tag != null) {
      return id3v1Tag.getComment();
    } else {
      return null;
    }
  }

  public void setComment(String comment) {
    if (id3v2Tag != null) {
      id3v2Tag.setComment(comment);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setComment(comment);
    }
  }

  public String getComposer() {
    if (id3v2Tag != null) {
      return id3v2Tag.getComposer();
    } else {
      return null;
    }
  }

  public void setComposer(String composer) {
    if (id3v2Tag != null) {
      id3v2Tag.setComposer(composer);
    }
  }

  public String getOriginalArtist() {
    if (id3v2Tag != null) {
      return id3v2Tag.getOriginalArtist();
    } else {
      return null;
    }
  }

  public void setOriginalArtist(String originalArtist) {
    if (id3v2Tag != null) {
      id3v2Tag.setOriginalArtist(originalArtist);
    }
  }

  public String getAlbumArtist() {
    if (id3v2Tag != null) {
      return id3v2Tag.getAlbumArtist();
    } else {
      return null;
    }
  }

  public void setAlbumArtist(String albumArtist) {
    if (id3v2Tag != null) {
      id3v2Tag.setAlbumArtist(albumArtist);
    }
  }

  public String getCopyright() {
    if (id3v2Tag != null) {
      return id3v2Tag.getCopyright();
    } else {
      return null;
    }
  }

  public void setCopyright(String copyright) {
    if (id3v2Tag != null) {
      id3v2Tag.setCopyright(copyright);
    }
  }

  public String getUrl() {
    if (id3v2Tag != null) {
      return id3v2Tag.getUrl();
    } else {
      return null;
    }
  }

  public void setUrl(String url) {
    if (id3v2Tag != null) {
      id3v2Tag.setUrl(url);
    }
  }

  public String getEncoder() {
    if (id3v2Tag != null) {
      return id3v2Tag.getEncoder();
    } else {
      return null;
    }
  }

  public void setEncoder(String encoder) {
    if (id3v2Tag != null) {
      id3v2Tag.setEncoder(encoder);
    }
  }

  public String getMixArtist() {
    return id3v2Tag != null ? id3v2Tag.getMixArtist() : null;
  }

  public void setMixArtist(String mixArtist) {
    if (id3v2Tag != null) {
      id3v2Tag.setMixArtist(mixArtist);
    }
  }

  public String getLyricist() {
    return id3v2Tag != null ? id3v2Tag.getLyricist() : null;
  }

  public void setLyricist(String lyricist) {
    if (id3v2Tag != null) {
      id3v2Tag.setLyricist(lyricist);
    }
  }

  public String getEngineer() {
    return id3v2Tag != null ? id3v2Tag.getEngineer() : null;
  }

  public void setEngineer(String engineer) {
    if (id3v2Tag != null) {
      id3v2Tag.setEngineer(engineer);
    }
  }

  public byte[] getAlbumImage() {
    if (id3v2Tag != null) {
      return id3v2Tag.getAlbumImage();
    } else {
      return null;
    }
  }

  public void setAlbumImage(byte[] albumImage, String mimeType) {
    if (id3v2Tag != null) {
      id3v2Tag.setAlbumImage(albumImage, mimeType);
    }
  }

  public void clearAlbumImage() {
    if (id3v2Tag != null) {
      id3v2Tag.clearAlbumImage();
    }
  }

  public String getAlbumImageMimeType() {
    if (id3v2Tag != null) {
      return id3v2Tag.getAlbumImageMimeType();
    } else {
      return null;
    }
  }

  public List<ID3v2PictureFrameData> getImages() {
    return id3v2Tag != null ? id3v2Tag.getImages() : Collections.emptyList();
  }

  public void addImage(byte[] image, String mimeType, byte imageType, String imageDescription) {
    if (id3v2Tag != null) {
      id3v2Tag.addImage(image, mimeType, imageType, imageDescription);
    }
  }

  public void removeImage(byte imageType) {
    if (id3v2Tag != null) {
      id3v2Tag.removeImage(imageType);
    }
  }

  public void replaceImage(byte[] image, String mimeType, byte imageType, String imageDescription) {
    if (id3v2Tag != null) {
      id3v2Tag.replaceImage(image, mimeType, imageType, imageDescription);
    }
  }

  public void clearLyrics() {
    if (id3v2Tag != null) {
      id3v2Tag.setLyrics(null);
    }
  }

  public String getLyrics() {
    if (id3v2Tag != null) {
      return id3v2Tag.getLyrics();
    } else {
      return null;
    }
  }

  public void setLyrics(String lyrics) {
    if (id3v2Tag != null) {
      id3v2Tag.setLyrics(lyrics);
    }
  }

  public void clearComment() {
    if (id3v2Tag != null) {
      id3v2Tag.clearFrameSet(id3v2Tag.getObseleteFormat()
        ? AbstractID3v2Tag.ID_COMMENT_OBSELETE
        : AbstractID3v2Tag.ID_COMMENT);
    }
    if (id3v1Tag != null) {
      id3v1Tag.setComment(null);
    }
  }

  public void clearCopyright() {
    if (id3v2Tag != null) {
      id3v2Tag.clearFrameSet(id3v2Tag.getObseleteFormat()
        ? AbstractID3v2Tag.ID_COPYRIGHT_OBSELETE
        : AbstractID3v2Tag.ID_COPYRIGHT);
    }
  }

  public void clearEncoder() {
    if (id3v2Tag != null) {
      id3v2Tag.clearFrameSet(id3v2Tag.getObseleteFormat()
        ? AbstractID3v2Tag.ID_ENCODER_OBSELETE
        : AbstractID3v2Tag.ID_ENCODER);
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    ID3Wrapper that = (ID3Wrapper) o;

    if (!Objects.equals(id3v1Tag, that.id3v1Tag)) return false;
    return Objects.equals(id3v2Tag, that.id3v2Tag);
  }

}
