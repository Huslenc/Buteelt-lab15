package lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    // --- reverse() тестүүд ---

    @Test
    void reverse_emptyString_returnsEmpty() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    void reverse_singleChar_returnsSameChar() {
        assertEquals("a", StringUtils.reverse("a"));
        assertEquals("Z", StringUtils.reverse("Z"));
    }

    @Test
    void reverse_asciiString_returnsReversed() {
        assertEquals("olleh", StringUtils.reverse("hello"));
        assertEquals("12345", StringUtils.reverse("54321"));
    }

    @Test
    void reverse_unicodeString_returnsReversed() {
        // Монгол үсэг
        assertEquals("рэгнэМ", StringUtils.reverse("Мэнгэр"));
        // Emoji (тэмдэгтийн урт нь 2 char unit — StringBuilder зөв боловсруулна)
        assertEquals("BA", StringUtils.reverse("AB"));
    }

    @Test
    void reverse_nullInput_returnsNull() {
        assertNull(StringUtils.reverse(null));
    }

    @Test
    void reverse_palindrome_returnsSame() {
        assertEquals("racecar", StringUtils.reverse("racecar"));
        assertEquals("level", StringUtils.reverse("level"));
    }

    // --- isBlank() тестүүд ---

    @Test
    void isBlank_nullString_returnsTrue() {
        assertTrue(StringUtils.isBlank(null));
    }

    @Test
    void isBlank_emptyString_returnsTrue() {
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
    }

    @Test
    void isBlank_nonEmptyString_returnsFalse() {
        assertFalse(StringUtils.isBlank("hello"));
        assertFalse(StringUtils.isBlank("  hi  "));
    }

    // --- capitalize() тестүүд ---

    @Test
    void capitalize_lowercaseWord_returnsCapitalized() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    void capitalize_emptyString_returnsEmpty() {
        assertEquals("", StringUtils.capitalize(""));
    }

    @Test
    void capitalize_nullInput_returnsNull() {
        assertNull(StringUtils.capitalize(null));
    }
}
