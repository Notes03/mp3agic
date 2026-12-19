# Change Log
All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](http://keepachangelog.com/).

## [Unreleased]
### Added
- ID3v2 tags expose multiple picture frames with retrieval and removal by picture type.
- Mp3File exposes long-valued MPEG offsets and streams MPEG frame data when saving.

### Changed
- Empty or null ID3v2 text values clear their corresponding frames; setting genre to -1 clears the genre frame.
- Mp3File saves through a temporary file, validates the result, and replaces the destination only after successful validation.
- Custom TXXX fields are matched by exact description when reading, replacing, or clearing.
- ID3Wrapper getGenre() returns v2 tag before v1 tag (instead of v1 tag before v2 tag).
- ID3Wrapper getGenreDescription() returns v2 tag before v1 tag (instead of v1 tag before v2 tag).
- ID3v2CommentFrameData constructor requires description and comment to have the same text encoding.
- BufferTools, ByteBufferUtils, ID3v1Genres, ID3v2TagFactory, and Version have no public constructor.
