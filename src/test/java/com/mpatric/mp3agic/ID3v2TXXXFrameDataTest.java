package com.mpatric.mp3agic;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

public class ID3v2TXXXFrameDataTest {

	@Test
	public void shouldCompareDescriptionAndValue() {
		ID3v2TXXXFrameData first = new ID3v2TXXXFrameData(false, new EncodedText("artist"), new EncodedText("Example"));
		ID3v2TXXXFrameData equivalent = new ID3v2TXXXFrameData(false, new EncodedText("artist"), new EncodedText("Example"));
		ID3v2TXXXFrameData differentDescription = new ID3v2TXXXFrameData(false, new EncodedText("album"), new EncodedText("Example"));
		ID3v2TXXXFrameData differentValue = new ID3v2TXXXFrameData(false, new EncodedText("artist"), new EncodedText("Other"));

		assertEquals(first, equivalent);
		assertNotEquals(first, differentDescription);
		assertNotEquals(first, differentValue);
	}

	@Test
	public void shouldCompareNullDescriptionAndValue() {
		ID3v2TXXXFrameData first = new ID3v2TXXXFrameData(false, null, null);
		ID3v2TXXXFrameData equivalent = new ID3v2TXXXFrameData(false, null, null);
		ID3v2TXXXFrameData withValue = new ID3v2TXXXFrameData(false, null, new EncodedText("Example"));

		assertEquals(first, equivalent);
		assertNotEquals(first, withValue);
	}

	@Test
	public void shouldSkipMalformedFramesDuringExtraction() {
		Map<String, ID3v2FrameSet> frameSets = new HashMap<>();
		ID3v2FrameSet frameSet = new ID3v2FrameSet(ID3v2TXXXFrameData.ID_FIELD);
		frameSet.addFrame(new ID3v2Frame(ID3v2TXXXFrameData.ID_FIELD, new byte[]{0, 'x'}));
		frameSets.put(ID3v2TXXXFrameData.ID_FIELD, frameSet);

		assertTrue(ID3v2TXXXFrameData.extractAll(frameSets, false).isEmpty());
	}

	@Test
	public void test() throws Exception {
		Map<String, ID3v2FrameSet> frameSets = new HashMap<>();

		// for input of new field
		ID3v2TXXXFrameData.createOrAddField(
				frameSets,
				true,
				"my_custom_text",
				"value",
				true);
		assertEquals(1, frameSets.size());

		// for extraction
		ID3v2TXXXFrameData frameData = ID3v2TXXXFrameData.extract(
				frameSets,
				true,
				"my_custom_text");
		assertEquals("my_custom_text", frameData.getDescription().toString());
		assertEquals("value", frameData.getValue().toString());

		// for input with replacement
		ID3v2TXXXFrameData.createOrAddField(
				frameSets,
				true,
				"my_custom_text",
				"value changed",
				true);
		frameData = ID3v2TXXXFrameData.extract(
				frameSets,
				true,
				"my_custom_text");
		assertEquals("my_custom_text", frameData.getDescription().toString());
		assertEquals("value changed", frameData.getValue().toString());

		// for input with-out replacement
		ID3v2TXXXFrameData.createOrAddField(
				frameSets,
				true,
				"my_custom_text",
				"value 2",
				false);
		ArrayList<ID3v2TXXXFrameData> frameDatas = ID3v2TXXXFrameData.extractAll(
				frameSets,
				true,
				"my_custom_text");
		assertEquals(2, frameDatas.size());
	}

}
