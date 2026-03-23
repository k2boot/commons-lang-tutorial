package com.k2boot.commons.lang3;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringUtilsTest {

  /**
   * 使用省略号（...）对字符串进行缩写。
   * 如果字符串长度超过 maxWidth，则截断并添加省略号。
   * 例如：将 "Now is the time for all good men" 缩写为 "Now is the time for..."
   */
  @Test
  void testAbbreviate() {
    // 测试字符串长度超过 maxWidth 的情况 (maxWidth 包括省略号长度 (3)
    assertEquals("Now is the time f...", StringUtils.abbreviate("Now is the time for all good men", 20));

    // 测试字符串长度未超过 maxWidth 的情况
    assertEquals("Hello", StringUtils.abbreviate("Hello", 10));

    // 测试 null 输入
    assertNull(StringUtils.abbreviate(null, 5));

    // 测试空字符串
    assertEquals("", StringUtils.abbreviate("", 5));
  }

  /**
   * 使用省略号（...）对字符串进行缩写，允许指定偏移量。
   * 偏移量指定了从哪里开始缩写，以尽量保持文本末尾内容可见。
   */
  @Test
  void testAbbreviateWithOffset() {
    // 当偏移量使得缩写在中间发生
    assertEquals("... time for all ...", StringUtils.abbreviate("Now is the time for all good men", 10, 20));
    assertEquals("Now i...", StringUtils.abbreviate("Now is the time for all good men", 0, 8));

    // 测试不需要缩写
    assertEquals("Hello", StringUtils.abbreviate("Hello", 0, 10));

    // 测试 null 输入
    assertNull(StringUtils.abbreviate(null, 0, 5));
  }

  /**
   * 使用自定义标记对字符串进行缩写。
   * 如果字符串长度超过 maxWidth，则截断并添加自定义标记。
   */
  @Test
  void testAbbreviateEithMarker() {
    // "[...]" 占5个字符，所以剩余15个内容字符。"Now is the " 占11个字符，加上标记后变成16个。
    assertEquals("Now is the [...]", StringUtils.abbreviate("Now is the time for all good men", "[...]", 16));

    // 不需要缩写
    assertEquals("Hello", StringUtils.abbreviate("Hello", "[...]", 10));

    // 测试 null 输入
    assertNull(StringUtils.abbreviate(null, "[...]", 5));
  }

  /**
   * 使用自定义标记和偏移量对字符串进行缩写。
   */
  @Test
  void testAbbreviate_full() {
    assertEquals("Now is the time for all g[...]", StringUtils.abbreviate("Now is the time for all good men", "[...]", 5, 30));
    assertNull(StringUtils.abbreviate(null, "[...]", 0, 5));
  }

  /**
   * 在字符串中间进行缩写，保留开头和结尾，用指定字符串替换中间部分。
   * 常用于缩短长字符串如文件路径、URL。
   */
  @Test
  void testAbbreviateMiddle() {
    assertEquals("ab...z", StringUtils.abbreviateMiddle("abcdefghijklmnopxyz", "...", 6));
    assertEquals("abcdefghijklmnopxyz", StringUtils.abbreviateMiddle("abcdefghijklmnopxyz", "...", 100));
    assertNull(StringUtils.abbreviateMiddle(null, "...", 10));
  }

  /**
   * 如果字符串没有以指定后缀结尾，则添加该后缀。
   * 支持同时添加多个后缀，只要缺少任何一个后缀就会添加。
   */
  @Test
  @Deprecated
  void testAppendIfMissing() {
    // 缺少后缀，需要添加
    assertEquals("filename.txt", StringUtils.appendIfMissing("filename", ".txt", ".md"));

    // 已有后缀，不需要添加
    assertEquals("filename.txt", StringUtils.appendIfMissing("filename.txt", ".txt"));

    // 测试 null
    assertNull(StringUtils.appendIfMissing(null, ".txt"));
    assertEquals("filename", StringUtils.appendIfMissing("filename", null));
  }

  /**
   * 如果字符串没有以指定后缀结尾，则添加该后缀（忽略大小写）。
   */
  @Test
  @Deprecated
  void testAppendIfMissingIgnoreCase() {
    // 后缀存在但大小写不同，不需要添加
    assertEquals("filename.TXT", StringUtils.appendIfMissingIgnoreCase("filename.TXT", ".txt"));

    // 缺少后缀，需要添加，使用给定的后缀原样添加
    assertEquals("filename.TXT", StringUtils.appendIfMissingIgnoreCase("filename", ".TXT"));

    assertNull(StringUtils.appendIfMissingIgnoreCase(null, ".txt"));
  }

  /**
   * 从字符串末尾移除一个换行符（如果存在）。
   * 换行符定义为 \n、\r 或 \r\n。
   */
  @Test
  void testChomp() {
    // 测试移除 \n
    assertEquals("Hello World", StringUtils.chomp("Hello World\n"));

    // 测试移除 \r
    assertEquals("Hello World", StringUtils.chomp("Hello World\r"));

    // 测试移除 \r\n
    assertEquals("Hello World", StringUtils.chomp("Hello World\r\n"));

    // 测试没有换行符的字符串
    assertEquals("Hello World", StringUtils.chomp("Hello World"));

    // 测试 null 输入
    assertNull(StringUtils.chomp(null));
  }

  /**
   * 从字符串末尾移除指定分隔符（如果存在）。
   */
  @Test
  @Deprecated
  void testChomp_withSeparator() {
    // 测试移除指定分隔符
    assertEquals("Hello World", StringUtils.chomp("Hello World---", "---"));

    // 末尾没有指定分隔符
    assertEquals("Hello World", StringUtils.chomp("Hello World", "---"));

    // 测试 null
    assertNull(StringUtils.chomp(null, "---"));
  }

  /**
   * 将字符串居中，扩展到指定宽度，使用空格填充。
   */
  @Test
  void testCenter() {
    // 居中扩展
    assertEquals(" Hello ", StringUtils.center("Hello", 7));
    assertEquals("  Hello  ", StringUtils.center("Hello", 9));

    // 原长度已经大于等于目标宽度，返回原字符串
    assertEquals("Hello", StringUtils.center("Hello", 3));

    assertNull(StringUtils.center(null, 10));
  }

  /**
   * 将字符串居中，扩展到指定宽度，使用指定字符填充。
   */
  @Test
  void testCenter_withPadChar() {
    assertEquals("*Hello**", StringUtils.center("Hello", 8, '*'));
    assertEquals("-Hello-", StringUtils.center("Hello", 7, '-'));
  }

  /**
   * 将字符串居中，扩展到指定宽度，使用指定字符串填充。
   */
  @Test
  void testCenter_withPadString() {
    // 需要额外5个字符：左边2个，右边3个 => ab + Hello + aba = abHelloaba
    assertEquals("abHelloaba", StringUtils.center("Hello", 10, "ab"));
  }

  /**
   * 移除字符串的最后一个字符。
   * 如果字符串以 \r\n 结尾，则同时移除这两个字符。
   */
  @Test
  void testChop() {
    // 测试普通字符串
    assertEquals("Hello Worl", StringUtils.chop("Hello World"));

    // 测试以 \r\n 结尾的字符串
    assertEquals("Hello World", StringUtils.chop("Hello World\r\n"));

    // 测试单个字符
    assertEquals("", StringUtils.chop("a"));

    // 测试空字符串
    assertEquals("", StringUtils.chop(""));

    // 测试 null 输入
    assertNull(StringUtils.chop(null));
  }

  /**
   * 将字符串的首字母转换为大写（标题大小写）。
   * 其他字符保持不变。
   */
  @Test
  void testCapitalize() {
    // 测试首字母小写
    assertEquals("Hello world", StringUtils.capitalize("hello world"));

    // 测试首字母已大写
    assertEquals("Hello world", StringUtils.capitalize("Hello world"));

    // 测试空字符串
    assertEquals("", StringUtils.capitalize(""));

    // 测试 null 输入
    assertNull(StringUtils.capitalize(null));
  }

  /**
   * 检查字符串是否为空（null 或长度为 0）。
   * 返回 true 表示字符串为空。
   */
  @Test
  void testIsEmpty() {
    // 测试 null
    assertTrue(StringUtils.isEmpty(null));

    // 测试空字符串
    assertTrue(StringUtils.isEmpty(""));

    // 测试空白字符串（不是空）
    assertFalse(StringUtils.isEmpty("   "));

    // 测试非空字符串
    assertFalse(StringUtils.isEmpty("Hello"));

  }

  /**
   * 检查字符串是否为空白（null、空字符串或仅包含空白字符）。
   * 返回 true 表示字符串为空白。
   */
  @Test
  void testIsBlank() {
    // 测试 null
    assertTrue(StringUtils.isBlank(null));

    // 测试空字符串
    assertTrue(StringUtils.isBlank(""));

    // 测试仅包含空白字符
    assertTrue(StringUtils.isBlank("   "));
    assertTrue(StringUtils.isBlank("\t\n"));

    // 测试非空白字符串
    assertFalse(StringUtils.isBlank("Hello"));
    assertFalse(StringUtils.isBlank(" Hello "));
  }

  /**
   * 移除字符串两端的空白字符。
   * 如果字符串为 null，则返回 null。
   */
  @Test
  void testTrim() {
    // 测试两端有空格
    assertEquals("Hello World", StringUtils.trim("  Hello World  "));

    // 测试一端有空格
    assertEquals("Hello", StringUtils.trim("Hello "));
    assertEquals("Hello", StringUtils.trim(" Hello"));

    // 测试没有空格
    assertEquals("Hello", StringUtils.trim("Hello"));

    // 测试 null 输入
    assertNull(StringUtils.trim(null));

    // 测试空字符串
    assertEquals("", StringUtils.trim(""));
  }

  /**
   * 将字符串转换为大写。
   * 如果字符串为 null，则返回 null。
   */
  @Test
  void testToUpperCase() {
    // 测试小写转大写
    assertEquals("HELLO WORLD", StringUtils.upperCase("hello world"));

    // 测试已是大写
    assertEquals("HELLO WORLD", StringUtils.upperCase("HELLO WORLD"));

    // 测试混合大小写
    assertEquals("HELLO WORLD", StringUtils.upperCase("Hello World"));

    // 测试 null 输入
    assertNull(StringUtils.upperCase(null));

    // 测试空字符串
    assertEquals("", StringUtils.upperCase(""));
  }

  /**
   * 将字符串转换为小写。
   * 如果字符串为 null，则返回 null。
   */
  @Test
  void testToLowerCase() {
    // 测试大写转小写
    assertEquals("hello world", StringUtils.lowerCase("HELLO WORLD"));

    // 测试已是小写
    assertEquals("hello world", StringUtils.lowerCase("hello world"));

    // 测试混合大小写
    assertEquals("hello world", StringUtils.lowerCase("Hello World"));

    // 测试 null 输入
    assertNull(StringUtils.lowerCase(null));

    // 测试空字符串
    assertEquals("", StringUtils.lowerCase(""));
  }

  /**
   * 统计字符在字符串中出现的次数。
   */
  @Test
  void testCountMatches_char() {
    // 测试正常情况
    assertEquals(3, StringUtils.countMatches("abcabcabc", 'a'));
    assertEquals(3, StringUtils.countMatches("hello world", 'l'));

    // 测试字符不存在
    assertEquals(0, StringUtils.countMatches("hello", 'x'));

    // 测试 null 或空字符串
    assertEquals(0, StringUtils.countMatches(null, 'a'));
    assertEquals(0, StringUtils.countMatches("", 'a'));
  }

  /**
   * 统计子字符串在字符串中出现的次数（仅计算非重叠匹配）。
   */
  @Test
  void testCountMatches_string() {
    // 测试正常情况
    assertEquals(3, StringUtils.countMatches("abcabcabc", "abc"));
    assertEquals(3, StringUtils.countMatches("hello hello hello", "hello"));

    // 测试子字符串不存在
    assertEquals(0, StringUtils.countMatches("hello", "x"));

    // 测试 null 或空字符串
    assertEquals(0, StringUtils.countMatches(null, "a"));
    assertEquals(0, StringUtils.countMatches("", "a"));
  }

  /**
   * 检查字符串是否包含指定的子字符串（区分大小写）。
   */
  @Test
  @Deprecated
  void testContains() {
    // 测试包含
    assertTrue(StringUtils.contains("Hello World", "World"));
    assertTrue(StringUtils.contains("Hello World", "Hello"));

    // 测试不包含
    assertFalse(StringUtils.contains("Hello World", "world"));

    // 测试 null
    assertFalse(StringUtils.contains(null, "a"));
    assertFalse(StringUtils.contains("hello", null));
  }

  /**
   * 检查字符串是否包含指定的子字符串（忽略大小写）。
   */
  @Test
  @Deprecated
  void testContainsIgnoreCase() {
    // 测试包含（忽略大小写）
    assertTrue(StringUtils.containsIgnoreCase("Hello World", "world"));
    assertTrue(StringUtils.containsIgnoreCase("Hello World", "WORLD"));
    assertTrue(StringUtils.containsIgnoreCase("Hello World", "hello"));

    // 测试不包含
    assertFalse(StringUtils.containsIgnoreCase("Hello World", "foo"));

    // 测试 null
    assertFalse(StringUtils.containsIgnoreCase(null, "a"));
    assertFalse(StringUtils.containsIgnoreCase("hello", null));
  }

  /**
   * 比较两个字符串，返回它们不同的部分。
   * 返回第二个字符串从第一个不同字符开始的部分。
   */
  @Test
  void testDifference() {
    // 测试有不同部分
    assertEquals("earth", StringUtils.difference("Hello world", "Hello earth"));

    // 测试完全相同
    assertEquals("", StringUtils.difference("Hello", "Hello"));

    // 测试完全不同
    assertEquals("abc", StringUtils.difference("", "abc"));
    assertEquals("abc", StringUtils.difference("xyz", "abc"));

    // 测试 null
    assertEquals("abc", StringUtils.difference(null, "abc"));
    assertEquals("abc", StringUtils.difference("abc", null));
  }

  /**
   * 如果字符串为 null，则返回空字符串。
   */
  @Test
  void testDefaultString() {
    // 测试 null
    assertEquals("", StringUtils.defaultString(null));

    // 测试非 null
    assertEquals("Hello", StringUtils.defaultString("Hello"));

    // 测试空字符串
    assertEquals("", StringUtils.defaultString(""));
  }

  /**
   * 如果字符串为空白（null、空或仅空白字符），则返回默认字符串。
   */
  @Test
  void testDefaultIfBlank() {
    // 测试 null
    assertEquals("default", StringUtils.defaultIfBlank(null, "default"));

    // 测试空字符串
    assertEquals("default", StringUtils.defaultIfBlank("", "default"));

    // 测试空白字符串
    assertEquals("default", StringUtils.defaultIfBlank("   ", "default"));

    // 测试非空白字符串
    assertEquals("Hello", StringUtils.defaultIfBlank("Hello", "default"));
  }

  /**
   * 如果字符串为空（null 或空），则返回默认字符串。
   */
  @Test
  void testDefaultIfEmpty() {
    // 测试 null
    assertEquals("default", StringUtils.defaultIfEmpty(null, "default"));

    // 测试空字符串
    assertEquals("default", StringUtils.defaultIfEmpty("", "default"));

    // 测试空白字符串（不是空）
    assertEquals("   ", StringUtils.defaultIfEmpty("   ", "default"));

    // 测试非空字符串
    assertEquals("Hello", StringUtils.defaultIfEmpty("Hello", "default"));
  }

  /**
   * 从字符串中删除所有空白字符。
   */
  @Test
  void testDeleteWhitespace() {
    // 测试删除空格
    assertEquals("HelloWorld", StringUtils.deleteWhitespace("Hello World"));

    // 测试删除多种空白
    assertEquals("HelloWorld", StringUtils.deleteWhitespace("Hello\tWorld\n"));
    assertEquals("HelloWorld", StringUtils.deleteWhitespace("Hello  \t  World"));

    // 测试没有空白
    assertEquals("HelloWorld", StringUtils.deleteWhitespace("HelloWorld"));

    // 测试 null
    assertNull(StringUtils.deleteWhitespace(null));
  }

  /**
   * 检查字符串是否以指定后缀结尾（区分大小写）。
   */
  @Test
  @Deprecated
  void testEndsWith() {
    // 测试以指定后缀结尾
    assertTrue(StringUtils.endsWith("Hello World", "World"));
    assertTrue(StringUtils.endsWith("Hello World", ""));

    // 测试不以指定后缀结尾
    assertFalse(StringUtils.endsWith("Hello World", "Hello"));
    assertFalse(StringUtils.endsWith("Hello World", "world"));

    // 测试 null
    assertFalse(StringUtils.endsWith(null, "a"));
    assertFalse(StringUtils.endsWith("hello", null));
  }

  /**
   * 检查字符串是否以指定后缀结尾（忽略大小写）。
   */
  @Test
  @Deprecated
  void testEndsWithIgnoreCase() {
    // 测试以指定后缀结尾（忽略大小写）
    assertTrue(StringUtils.endsWithIgnoreCase("Hello World", "world"));
    assertTrue(StringUtils.endsWithIgnoreCase("Hello World", "WORLD"));

    // 测试不以指定后缀结尾
    assertFalse(StringUtils.endsWithIgnoreCase("Hello World", "hello"));

    // 测试 null
    assertFalse(StringUtils.endsWithIgnoreCase(null, "a"));
    assertFalse(StringUtils.endsWithIgnoreCase("hello", null));
  }

  /**
   * 比较两个字符串是否相等（处理 null 情况）。
   */
  @Test
  @Deprecated
  void testEquals() {
    // 测试相等
    assertTrue(StringUtils.equals("Hello", "Hello"));
    assertTrue(StringUtils.equals("", ""));
    assertTrue(StringUtils.equals(null, null));

    // 测试不相等
    assertFalse(StringUtils.equals("Hello", "hello"));
    assertFalse(StringUtils.equals("Hello", null));
    assertFalse(StringUtils.equals(null, "Hello"));
  }

  /**
   * 比较两个字符串是否相等（忽略大小写，处理 null 情况）。
   */
  @Test
  @Deprecated
  void testEqualsIgnoreCase() {
    // 测试相等（忽略大小写）
    assertTrue(StringUtils.equalsIgnoreCase("Hello", "hello"));
    assertTrue(StringUtils.equalsIgnoreCase("HELLO", "hello"));
    assertTrue(StringUtils.equalsIgnoreCase(null, null));

    // 测试不相等
    assertFalse(StringUtils.equalsIgnoreCase("Hello", "World"));
    assertFalse(StringUtils.equalsIgnoreCase("Hello", null));
    assertFalse(StringUtils.equalsIgnoreCase(null, "Hello"));
  }

  /**
   * 获取多个字符串的公共前缀。
   */
  @Test
  void testGetCommonPrefix() {
    // 测试有公共前缀
    assertEquals("Hello ", StringUtils.getCommonPrefix("Hello world", "Hello earth"));
    assertEquals("abc", StringUtils.getCommonPrefix("abcdef", "abcxyz", "abc123"));

    // 测试没有公共前缀
    assertEquals("", StringUtils.getCommonPrefix("abc", "xyz"));

    // 测试完全相同
    assertEquals("Hello", StringUtils.getCommonPrefix("Hello", "Hello", "Hello"));

    // 测试空参数
    assertEquals("", StringUtils.getCommonPrefix());
  }

  /**
   * 从字符串中提取所有数字字符。
   */
  @Test
  void testGetDigits() {
    // 测试包含数字
    assertEquals("12345", StringUtils.getDigits("abc12345xyz"));
    assertEquals("123", StringUtils.getDigits("a1b2c3"));

    // 测试不包含数字
    assertEquals("", StringUtils.getDigits("abcxyz"));

    // 测试 null
    assertNull(StringUtils.getDigits(null));
  }

  /**
   * 检查字符串是否仅包含数字字符。
   */
  @Test
  void testIsNumeric() {
    // 测试纯数字
    assertTrue(StringUtils.isNumeric("12345"));
    assertTrue(StringUtils.isNumeric("0"));

    // 测试包含非数字
    assertFalse(StringUtils.isNumeric("123a45"));
    assertFalse(StringUtils.isNumeric("12.34"));
    assertFalse(StringUtils.isNumeric("-123"));

    // 测试 null 和空
    assertFalse(StringUtils.isNumeric(null));
    assertFalse(StringUtils.isNumeric(""));
  }

  /**
   * 检查字符串是否仅包含字母字符。
   */
  @Test
  void testIsAlpha() {
    // 测试纯字母
    assertTrue(StringUtils.isAlpha("abc"));
    assertTrue(StringUtils.isAlpha("ABC"));

    // 测试包含非字母
    assertFalse(StringUtils.isAlpha("abc123"));
    assertFalse(StringUtils.isAlpha("abc def"));

    // 测试 null 和空
    assertFalse(StringUtils.isAlpha(null));
    assertFalse(StringUtils.isAlpha(""));
  }

  /**
   * 检查字符串是否仅包含字母或数字字符。
   */
  @Test
  void testIsAlphanumeric() {
    // 测试字母数字组合
    assertTrue(StringUtils.isAlphanumeric("abc123"));
    assertTrue(StringUtils.isAlphanumeric("abc"));
    assertTrue(StringUtils.isAlphanumeric("123"));

    // 测试包含特殊字符
    assertFalse(StringUtils.isAlphanumeric("abc 123"));
    assertFalse(StringUtils.isAlphanumeric("abc_123"));

    // 测试 null 和空
    assertFalse(StringUtils.isAlphanumeric(null));
    assertFalse(StringUtils.isAlphanumeric(""));
  }

  /**
   * 比较两个字符串，null 小于非 null，按照字典顺序比较。
   */
  @Test
  @Deprecated
  void testCompare() {
    // 正常比较
    assertTrue(StringUtils.compare("abc", "abd") < 0);
    assertTrue(StringUtils.compare("abd", "abc") > 0);
    assertEquals(0, StringUtils.compare("abc", "abc"));

    // null 处理
    assertTrue(StringUtils.compare(null, "abc") < 0);
    assertTrue(StringUtils.compare("abc", null) > 0);
    assertEquals(0, StringUtils.compare(null, null));
  }

  /**
   * 比较两个字符串，允许指定 null 是否小于非 null。
   */
  @Test
  void testCompare_withNullPolicy() {
    assertEquals(0, StringUtils.compare(null, null, true));
    assertTrue(StringUtils.compare(null, "abc", true) < 0);
    assertTrue(StringUtils.compare(null, "abc", false) > 0);
  }

  /**
   * 忽略大小写比较两个字符串。
   */
  @Test
  @Deprecated
  void testCompareIgnoreCase() {
    assertTrue(StringUtils.compareIgnoreCase("abc", "ABD") < 0);
    assertEquals(0, StringUtils.compareIgnoreCase("ABC", "abc"));
  }

  /**
   * 忽略大小写比较两个字符串，允许指定 null 比较策略。
   */
  @Test
  void testCompareIgnoreCase_withNullPolicy() {
    assertEquals(0, StringUtils.compareIgnoreCase(null, null, true));
    assertEquals(0, StringUtils.compareIgnoreCase("ABC", "abc", true));
  }

  /**
   * 检查字符串是否包含指定字符。
   */
  @Test
  void testContains_char() {
    assertTrue(StringUtils.contains("Hello World", 'H'));
    assertFalse(StringUtils.contains("Hello World", 'h'));
    assertFalse(StringUtils.contains(null, 'H'));
  }

  /**
   * 检查字符串是否包含任意一个指定字符数组中的字符。
   */
  @Test
  void testContainsAny_chars() {
    assertTrue(StringUtils.containsAny("abcdef", 'a', 'x'));
    assertTrue(StringUtils.containsAny("abcdef", "ax"));
    assertFalse(StringUtils.containsAny("abcdef", 'x', 'y'));
  }

  /**
   * 检查字符串是否包含任意一个指定字符串中的字符。
   */
  @Test
  void testContainsAny_string() {
    assertTrue(StringUtils.containsAny("Hello world", "ew"));
    assertFalse(StringUtils.containsAny("Hello world", "xyz"));
  }

  /**
   * 检查字符串是否包含任意一个指定的子字符串。
   */
  @Test
  @Deprecated
  void testContainsAny_strings() {
    assertTrue(StringUtils.containsAny("Hello world", "abc", "world", "def"));
    assertFalse(StringUtils.containsAny("Hello world", "abc", "def", "ghi"));
  }

  /**
   * 忽略大小写检查字符串是否包含任意一个指定子字符串。
   */
  @Test
  @Deprecated
  void testContainsAnyIgnoreCase() {
    assertTrue(StringUtils.containsAnyIgnoreCase("Hello world", "ABC", "WORLD"));
    assertFalse(StringUtils.containsAnyIgnoreCase("Hello world", "ABC", "DEF"));
  }

  /**
   * 检查字符串不包含任何指定字符数组中的字符。
   */
  @Test
  void testContainsNone_chars() {
    assertTrue(StringUtils.containsNone("abcdef", 'x', 'y'));
    assertFalse(StringUtils.containsNone("abcdef", 'a', 'y'));
  }

  /**
   * 检查字符串不包含任何指定字符串中的字符。
   */
  @Test
  void testContainsNone_string() {
    assertTrue(StringUtils.containsNone("abcdef", "xyz"));
    assertFalse(StringUtils.containsNone("abcdef", "axy"));
  }

  /**
   * 检查字符串仅包含指定字符数组中的字符。
   */
  @Test
  void testContainsOnly_chars() {
    assertTrue(StringUtils.containsOnly("abac", 'a', 'b', 'c'));
    assertFalse(StringUtils.containsOnly("abacd", 'a', 'b', 'c'));
  }

  /**
   * 检查字符串仅包含指定字符串中的字符。
   */
  @Test
  void testContainsOnly_string() {
    assertTrue(StringUtils.containsOnly("abac", "abc"));
    assertFalse(StringUtils.containsOnly("abacd", "abc"));
  }

  /**
   * 检查字符串是否包含空白字符。
   */
  @Test
  void testContainsWhitespace() {
    assertTrue(StringUtils.containsWhitespace("Hello World"));
    assertTrue(StringUtils.containsWhitespace("Hello\nWorld"));
    assertFalse(StringUtils.containsWhitespace("HelloWorld"));
    assertFalse(StringUtils.containsWhitespace(null));
  }

  /**
   * 如果字符串为 null 或者空，则返回默认字符串。
   */
  @Test
  @Deprecated
  void testDefaultString_withDefault() {
    // 测试 null 返回默认
    assertEquals("default", StringUtils.defaultString(null, "default"));

    // 非 null 返回原字符串
    assertEquals("Hello", StringUtils.defaultString("Hello", "default"));
  }

  /**
   * 检查字符串是否以任意一个指定后缀结尾。
   */
  @Test
  @Deprecated
  void testEndsWithAny() {
    assertTrue(StringUtils.endsWithAny("filename.txt", ".txt", ".md", ".java"));
    assertFalse(StringUtils.endsWithAny("filename.txt", ".md", ".java"));
  }

  /**
   * 检查字符串是否等于任意一个指定字符串。
   */
  @Test
  @Deprecated
  void testEqualsAny() {
    assertTrue(StringUtils.equalsAny("abc", "def", "abc", "ghi"));
    assertFalse(StringUtils.equalsAny("abc", "def", "ghi", "jkl"));
  }

  /**
   * 忽略大小写检查字符串是否等于任意一个指定字符串。
   */
  @Test
  @Deprecated
  void testEqualsAnyIgnoreCase() {
    assertTrue(StringUtils.equalsAnyIgnoreCase("ABC", "def", "abc", "ghi"));
    assertFalse(StringUtils.equalsAnyIgnoreCase("ABC", "def", "ghi"));
  }

  /**
   * 返回第一个非空白的字符串，如果全部都是空白则返回 null。
   */
  @Test
  void testFirstNonBlank() {
    assertEquals("abc", StringUtils.firstNonBlank(null, "", "   ", "abc", "def"));
    assertNull(StringUtils.firstNonBlank(null, "", "   "));
  }

  /**
   * 返回第一个非空的字符串，如果全部都是空则返回 null。
   * empty is null or empty string, "   " is not empty
   */
  @Test
  void testFirstNonEmpty() {
    assertEquals("   ", StringUtils.firstNonEmpty(null, "", "   ", "abc"));
    assertEquals("abc", StringUtils.firstNonEmpty(null, "", null, "abc"));
  }

  /**
   * 将字符串转换为指定字符集的字节数组。
   */
  @Test
  void testGetBytes_charset() {
    assertArrayEquals("abc".getBytes(java.nio.charset.StandardCharsets.UTF_8),
        StringUtils.getBytes("abc", java.nio.charset.StandardCharsets.UTF_8));
  }

  /**
   * 将字符串按名称指定的字符集转换为字节数组。
   */
  @Test
  void testGetBytes_charsetName() throws java.io.UnsupportedEncodingException {
    assertArrayEquals("abc".getBytes(StandardCharsets.UTF_8), StringUtils.getBytes("abc", "UTF-8"));
  }

  /**
   * 如果字符串为空白，通过 Supplier 提供默认值返回。
   */
  @Test
  void testGetIfBlank() {
    assertEquals("default", StringUtils.getIfBlank(null, () -> "default"));
    assertEquals("hello", StringUtils.getIfBlank("hello", () -> "default"));
  }

  /**
   * 如果字符串为空，通过 Supplier 提供默认值返回。
   */
  @Test
  void testGetIfEmpty() {
    assertEquals("default", StringUtils.getIfEmpty(null, () -> "default"));
    assertEquals("   ", StringUtils.getIfEmpty("   ", () -> "default"));
  }

  /**
   * 计算两个字符串的 Jaro-Winkler 相似度距离。
   */
  @Test
  @Deprecated
  void testGetJaroWinklerDistance() {
    assertTrue(StringUtils.getJaroWinklerDistance("ABC", "ABD") > 0.8);
    assertTrue(StringUtils.getJaroWinklerDistance("ABC", "XYZ") < 0.5);
  }

  /**
   * 计算两个字符串的 Levenshtein 编辑距离。
   */
  @Test
  @Deprecated
  void testGetLevenshteinDistance() {
    assertEquals(1, StringUtils.getLevenshteinDistance("abc", "abd"));
    assertEquals(3, StringUtils.getLevenshteinDistance("abc", "def"));
  }

  /**
   * 计算带阈值的 Levenshtein 编辑距离。
   */
  @Test
  @Deprecated
  void testGetLevenshteinDistance_withThreshold() {
    assertEquals(1, StringUtils.getLevenshteinDistance("abc", "abd", 2));
    assertEquals(-1, StringUtils.getLevenshteinDistance("abcdefgh", "ijklmnop", 3));
  }

  /**
   * 查找子字符串在父字符串中第一次出现的索引。
   */
  @Test
  @Deprecated
  void testIndexOf() {
    assertEquals(0, StringUtils.indexOf("abcabc", "abc"));
    assertEquals(3, StringUtils.indexOf("abcabcabc", "abc", 1));
    assertEquals(-1, StringUtils.indexOf("abcabc", "def"));
    assertEquals(-1, StringUtils.indexOf(null, "abc"));
  }

  /**
   * 从指定位置开始查找子字符串第一次出现的索引。
   */
  @Test
  @Deprecated
  void testIndexOf_withStart() {
    assertEquals(3, StringUtils.indexOf("abcabc", "abc", 1));
  }

  /**
   * 查找字符在字符串中第一次出现的索引。
   */
  @Test
  void testIndexOf_char() {
    assertEquals(0, StringUtils.indexOf("abcabc", 'a'));
  }

  /**
   * 从指定位置开始查找字符第一次出现的索引。
   */
  @Test
  void testIndexOf_charWithStart() {
    assertEquals(3, StringUtils.indexOf("abcabc", 'a', 1));
  }

  /**
   * 查找任意一个指定字符数组中字符第一次出现的索引。
   */
  @Test
  void testIndexOfAny_chars() {
    assertEquals(1, StringUtils.indexOfAny("abcde", 'b', 'c'));
  }

  /**
   * 从指定位置开始，查找任意一个指定字符数组中字符第一次出现的索引。
   */
  @Test
  void testIndexOfAny_charsWithStart() {
    // 从位置 2 开始查找，第一个匹配是 c 在位置 2
    assertEquals(2, StringUtils.indexOfAny("abcde", 2, 'b', 'c'));
    // 从位置 3 开始查找，找不到 b/c 返回 -1
    assertEquals(-1, StringUtils.indexOfAny("abcde", 3, 'b', 'c'));
  }

  /**
   * 查找任意一个指定字符串中字符第一次出现的索引。
   */
  @Test
  void testIndexOfAny_stringChars() {
    assertEquals(1, StringUtils.indexOfAny("abcde", "bc"));
  }

  /**
   * 查找任意一个指定子字符串第一次出现的索引。
   */
  @Test
  void testIndexOfAny_strings() {
    assertEquals(4, StringUtils.indexOfAny("abcdefgh", "ef", "gh"));
  }

  /**
   * 查找任意一个字符不在集合中第一个字符的索引。
   */
  @Test
  void testIndexOfAnyBut_chars() {
    assertEquals(3, StringUtils.indexOfAnyBut("aaabbb", 'a'));
  }

  /**
   * 查找任意一个字符不在字符串集合中第一个字符的索引。
   */
  @Test
  void testIndexOfAnyBut_string() {
    assertEquals(3, StringUtils.indexOfAnyBut("aaabbb", "a"));
  }

  /**
   * 返回第一个不同字符的索引。
   * abcde vs abcdx: index 4 (0-based
   */
  @Test
  void testIndexOfDifference() {
    assertEquals(4, StringUtils.indexOfDifference("abcde", "abcdx"));
    assertEquals(0, StringUtils.indexOfDifference("abc", "xyz"));
  }

  /**
   * 对多个字符串返回第一个不同字符的索引。
   */
  @Test
  void testIndexOfDifference_multiple() {
    assertEquals(3, StringUtils.indexOfDifference("abcd", "abce", "abcf"));
  }

  /**
   * 忽略大小写查找子字符串第一次出现的索引。
   */
  @Test
  @Deprecated
  void testIndexOfIgnoreCase() {
    // ABCabc 本身就包含 ABCabc：忽略大小写从位置 0 开始匹配 abc，难道不匹配吗？不对，ABC 忽略大小写也是 abc！
    assertEquals(0, StringUtils.indexOfIgnoreCase("ABCabc", "abc"));
  }

  /**
   * 从指定位置开始忽略大小写查找子字符串第一次出现的索引。
   */
  @Test
  @Deprecated
  void testIndexOfIgnoreCase_withStart() {
    assertEquals(3, StringUtils.indexOfIgnoreCase("ABCabc", "abc", 1));
  }

  /**
   * 检查所有字符串是否都是空白。
   */
  @Test
  void testIsAllBlank() {
    assertTrue(StringUtils.isAllBlank(null, "", "   "));
    assertFalse(StringUtils.isAllBlank(null, "", "abc"));
  }

  /**
   * 检查所有字符串是否都是空。
   */
  @Test
  void testIsAllEmpty() {
    assertTrue(StringUtils.isAllEmpty(null, ""));
    assertFalse(StringUtils.isAllEmpty(null, " "));
  }

  /**
   * 检查字符串是否全部为小写字母。
   */
  @Test
  void testIsAllLowerCase() {
    assertTrue(StringUtils.isAllLowerCase("abcdef"));
    assertFalse(StringUtils.isAllLowerCase("abcDef"));
  }

  /**
   * 检查字符串是否全部为大写字母。
   */
  @Test
  void testIsAllUpperCase() {
    assertTrue(StringUtils.isAllUpperCase("ABCDEF"));
    assertFalse(StringUtils.isAllUpperCase("ABCdEF"));
  }

  /**
   * 检查字符串是否仅包含字母或空格。
   */
  @Test
  void testIsAlphaSpace() {
    assertTrue(StringUtils.isAlphaSpace("abc def"));
    assertFalse(StringUtils.isAlphaSpace("abc 123"));
  }

  /**
   * 检查字符串是否仅包含字母、数字或空格。
   */
  @Test
  void testIsAlphanumericSpace() {
    assertTrue(StringUtils.isAlphanumericSpace("abc 123"));
    assertFalse(StringUtils.isAlphanumericSpace("abc 123!"));
  }

  /**
   * 检查任意一个字符串是否为空白。
   */
  @Test
  void testIsAnyBlank() {
    assertTrue(StringUtils.isAnyBlank("abc", null, "def"));
    assertFalse(StringUtils.isAnyBlank("abc", "def", "ghi"));
  }

  /**
   * 检查任意一个字符串是否为空。
   */
  @Test
  void testIsAnyEmpty() {
    assertTrue(StringUtils.isAnyEmpty("abc", "", "def"));
    assertFalse(StringUtils.isAnyEmpty("abc", " ", "def"));
  }

  /**
   * 检查字符串是否全部为 ASCII 可打印字符。
   */
  @Test
  void testIsAsciiPrintable() {
    assertTrue(StringUtils.isAsciiPrintable("abc 123!"));
    assertFalse(StringUtils.isAsciiPrintable("\u0000"));
  }

  /**
   * 检查字符串是否包含混合大小写（既有大写又有小写）。
   */
  @Test
  void testIsMixedCase() {
    assertTrue(StringUtils.isMixedCase("HelloWorld"));
    assertFalse(StringUtils.isMixedCase("helloworld"));
    assertFalse(StringUtils.isMixedCase("HELLOWORLD"));
  }

  /**
   * 检查所有字符串都不是空白。
   */
  @Test
  void testIsNoneBlank() {
    assertTrue(StringUtils.isNoneBlank("abc", "def", "ghi"));
    assertFalse(StringUtils.isNoneBlank("abc", "", "def"));
  }

  /**
   * 检查所有字符串都不为空。
   */
  @Test
  void testIsNoneEmpty() {
    assertTrue(StringUtils.isNoneEmpty("abc", " ", "def"));
    assertFalse(StringUtils.isNoneEmpty("abc", null, "def"));
  }

  /**
   * 检查字符串不是空白。
   */
  @Test
  void testIsNotBlank() {
    assertFalse(StringUtils.isNotBlank(null));
    assertFalse(StringUtils.isNotBlank(""));
    assertFalse(StringUtils.isNotBlank("   "));
    assertTrue(StringUtils.isNotBlank(" abc "));
  }

  /**
   * 检查字符串不为空。
   */
  @Test
  void testIsNotEmpty() {
    assertFalse(StringUtils.isNotEmpty(null));
    assertFalse(StringUtils.isNotEmpty(""));
    assertTrue(StringUtils.isNotEmpty("   "));
  }

  /**
   * 检查字符串是否仅包含数字或空格。
   */
  @Test
  void testIsNumericSpace() {
    assertTrue(StringUtils.isNumericSpace("123 456"));
    assertFalse(StringUtils.isNumericSpace("123a456"));
  }

  /**
   * 检查字符串是否仅包含空白字符。
   */
  @Test
  void testIsWhitespace() {
    assertTrue(StringUtils.isWhitespace("   "));
    assertTrue(StringUtils.isWhitespace("\t\n\r"));
    assertFalse(StringUtils.isWhitespace(" a "));
  }

  /**
   * 使用指定分隔符连接 boolean 数组。
   */
  @Test
  void testJoin_booleanArray() {
    assertEquals("true,false,true", StringUtils.join(new boolean[]{true, false, true}, ','));
  }

  /**
   * 使用指定分隔符连接 boolean 数组的指定范围。
   */
  @Test
  void testJoin_booleanArrayRange() {
    assertEquals("true,false", StringUtils.join(new boolean[]{true, false, true}, ',', 0, 2));
  }

  /**
   * 使用指定分隔符连接 byte 数组。
   */
  @Test
  void testJoin_byteArray() {
    assertEquals("1,2,3", StringUtils.join(new byte[]{1, 2, 3}, ','));
  }

  /**
   * 使用指定分隔符连接 byte 数组的指定范围。
   */
  @Test
  void testJoin_byteArrayRange() {
    assertEquals("2,3", StringUtils.join(new byte[]{1, 2, 3, 4}, ',', 1, 3));
    assertEquals("1,2", StringUtils.join(new byte[]{1, 2, 3, 4}, ',', 0, 2));
  }

  /**
   * 使用指定分隔符连接 char 数组。
   */
  @Test
  void testJoin_charArray() {
    assertEquals("a,b,c", StringUtils.join(new char[]{'a', 'b', 'c'}, ','));
  }

  /**
   * 使用指定分隔符连接 char 数组的指定范围。
   */
  @Test
  void testJoin_charArrayRange() {
    assertEquals("b,c", StringUtils.join(new char[]{'a', 'b', 'c', 'd'}, ',', 1, 3));
  }

  /**
   * 使用指定分隔符连接 double 数组。
   */
  @Test
  void testJoin_doubleArray() {
    assertTrue(StringUtils.join(new double[]{1.0, 2.0, 3.0}, ',').startsWith("1.0,2.0"));
  }

  /**
   * 使用指定分隔符连接 double 数组的指定范围。
   */
  @Test
  void testJoin_doubleArrayRange() {
    assertTrue(StringUtils.join(new double[]{1.0, 2.0, 3.0, 4.0}, ',', 1, 3).startsWith("2.0,3.0"));
  }

  /**
   * 使用指定分隔符连接 float 数组。
   */
  @Test
  void testJoin_floatArray() {
    assertTrue(StringUtils.join(new float[]{1.0f, 2.0f}, ',').startsWith("1.0,2.0"));
  }

  /**
   * 使用指定分隔符连接 float 数组的指定范围。
   */
  @Test
  void testJoin_floatArrayRange() {
    assertTrue(StringUtils.join(new float[]{1.0f, 2.0f, 3.0f}, ',', 1, 3).startsWith("2.0,3.0"));
  }

  /**
   * 使用指定分隔符连接 int 数组。
   */
  @Test
  void testJoin_intArray() {
    assertEquals("1,2,3", StringUtils.join(new int[]{1, 2, 3}, ','));
  }

  /**
   * 使用指定分隔符连接 int 数组的指定范围。
   */
  @Test
  void testJoin_intArrayRange() {
    assertEquals("2,3", StringUtils.join(new int[]{1, 2, 3, 4}, ',', 1, 3));
  }

  /**
   * 使用指定分隔符连接 long 数组。
   */
  @Test
  void testJoin_longArray() {
    assertEquals("1,2,3", StringUtils.join(new long[]{1, 2, 3}, ','));
  }

  /**
   * 使用指定分隔符连接 long 数组的指定范围。
   */
  @Test
  void testJoin_longArrayRange() {
    assertEquals("2,3", StringUtils.join(new long[]{1, 2, 3, 4}, ',', 1, 3));
  }

  /**
   * 使用指定分隔符连接 short 数组。
   */
  @Test
  void testJoin_shortArray() {
    assertEquals("1,2,3", StringUtils.join(new short[]{1, 2, 3}, ','));
  }

  /**
   * 使用指定分隔符连接 short 数组的指定范围。
   */
  @Test
  void testJoin_shortArrayRange() {
    assertEquals("2,3", StringUtils.join(new short[]{1, 2, 3, 4}, ',', 1, 3));
  }

  /**
   * 使用指定分隔符连接对象集合。
   */
  @Test
  void testJoin_objects() {
    assertEquals("a,b,c", StringUtils.join(Arrays.asList("a", "b", "c"), ','));
  }

  /**
   * 使用指定分隔符连接对象数组。
   */
  @Test
  void testJoin_objectArray() {
    assertEquals("a,b,c", StringUtils.join(new Object[]{"a", "b", "c"}, ','));
  }

  /**
   * 使用指定分隔符连接对象数组的指定范围。
   */
  @Test
  void testJoin_objectArrayRangeChar() {
    assertEquals("b,c", StringUtils.join(new Object[]{"a", "b", "c", "d"}, ',', 1, 3));
  }

  /**
   * 使用指定分隔符字符串连接对象数组的指定范围。
   */
  @Test
  void testJoin_objectArrayRangeString() {
    assertEquals("b||c", StringUtils.join(new Object[]{"a", "b", "c", "d"}, "||", 1, 3));
  }

  /**
   * 连接迭代器中的元素。
   */
  @Test
  void testJoin_iterator() {
    final Iterator<String> it = Arrays.asList("a", "b", "c").iterator();
    assertEquals("a,b,c", StringUtils.join(it, ','));
  }

  /**
   * 使用字符串分隔符连接可迭代对象中的元素。
   */
  @Test
  void testJoin_iterableStringSeparator() {
    final Iterable<String> list = Arrays.asList("a", "b", "c");
    assertEquals("a||b||c", StringUtils.join(list, "||"));
    assertEquals("a,b,c", StringUtils.join(list, ","));
  }

  // Continuing with more methods...

  /**
   * 左侧填充字符串到指定长度，使用空格。
   */
  @Test
  void testLeftPad() {
    assertEquals("  abc", StringUtils.leftPad("abc", 5));
    assertEquals("abc", StringUtils.leftPad("abc", 3));
  }

  /**
   * 左侧填充字符串到指定长度，使用指定字符。
   */
  @Test
  void testLeftPad_char() {
    assertEquals("**abc", StringUtils.leftPad("abc", 5, '*'));
  }

  /**
   * 左侧填充字符串到指定长度，使用指定字符串。
   */
  @Test
  void testLeftPad_string() {
    assertEquals("ababc", StringUtils.leftPad("abc", 5, "ab"));
  }

  /**
   * 将字符串转换为小写使用指定区域设置。
   */
  @Test
  void testLowerCase_locale() {
    assertEquals("hello world", StringUtils.lowerCase("HELLO WORLD", Locale.US));
  }

  /**
   * 获取字符串的中间部分，从指定位置开始取指定长度。
   */
  @Test
  void testMid() {
    assertEquals("abc", StringUtils.mid("abcdef", 0, 3));
    assertEquals("cde", StringUtils.mid("abcdef", 2, 3));
  }

  /**
   * 如果指定前缀不存在，在开头添加前缀。
   */
  @Test
  @Deprecated
  void testPrependIfMissing() {
    assertEquals("/prefix/string", StringUtils.prependIfMissing("string", "/prefix/"));
    assertEquals("/prefix/string", StringUtils.prependIfMissing("/prefix/string", "/prefix/"));
  }

  /**
   * 如果指定前缀不存在，在开头添加前缀（忽略大小写）。
   */
  @Test
  @Deprecated
  void testPrependIfMissingIgnoreCase() {
    // 我们按原样添加前缀，不会改变已有字符串的大小写
    assertEquals("/PREFIX/string", StringUtils.prependIfMissingIgnoreCase("string", "/PREFIX/"));
    // 忽略大小写已匹配，所以保留原有字符串不变
    assertEquals("/prefix/string", StringUtils.prependIfMissingIgnoreCase("/prefix/string", "/PREFIX/"));
  }

  /**
   * 获取字符串最后 n 个字符。
   */
  @Test
  void testRight() {
    assertEquals("cde", StringUtils.right("abcde", 3));
    assertEquals("abcde", StringUtils.right("abcde", 10));
  }

  /**
   * 右侧填充字符串到指定长度，使用空格。
   */
  @Test
  void testRightPad() {
    assertEquals("abc  ", StringUtils.rightPad("abc", 5));
  }

  /**
   * 右侧填充字符串到指定长度，使用指定字符。
   */
  @Test
  void testRightPad_char() {
    assertEquals("abc**", StringUtils.rightPad("abc", 5, '*'));
  }

  /**
   * 右侧填充字符串到指定长度，使用指定字符串。
   */
  @Test
  void testRightPad_string() {
    assertEquals("abcab", StringUtils.rightPad("abc", 5, "ab"));
  }

  /**
   * 循环移位字符串。
   * Positive shift is to the right, shift n moves last n characters to front.
   * abcabc with shift 1: last one character is c -> puts it to the front: cabcab.
   */
  @Test
  void testRotate() {
    assertEquals("cabcab", StringUtils.rotate("abcabc", 1));
    assertEquals("bcabca", StringUtils.rotate("abcabc", 2));
  }

  /**
   * 去掉末尾空白。
   */
  @Test
  void testStripEnd() {
    assertEquals("  abc", StringUtils.stripEnd("  abc   ", null));
  }

  /**
   * 去掉开头空白。
   */
  @Test
  void testStripStart() {
    assertEquals("abc   ", StringUtils.stripStart("  abc   ", null));
  }

  /**
   * 分割字符串为数组，使用空白字符作为分隔符。
   */
  @Test
  void testSplit() {
    assertArrayEquals(new String[]{"a", "b", "c"}, StringUtils.split("a b c"));
  }

  /**
   * 使用字符分割字符串。
   */
  @Test
  void testSplit_char() {
    assertArrayEquals(new String[]{"a", "b", "c"}, StringUtils.split("a,b,c", ','));
  }

  /**
   * 使用字符串分割。
   */
  @Test
  void testSplit_string() {
    assertArrayEquals(new String[]{"a", "b", "c"}, StringUtils.split("a|b|c", "|"));
  }

  /**
   * 按字符类型分割字符串。
   * Hello: uppercase H is different from lowercase ello
   */
  @Test
  void testSplitByCharacterType() {
    assertArrayEquals(new String[]{"H", "ello", " ", "W", "orld", "123"}, StringUtils.splitByCharacterType("Hello World123"));
  }

  /**
   * 交换字符串大小写。
   */
  @Test
  void testSwapCase() {
    assertEquals("hELLO wORLD", StringUtils.swapCase("Hello World"));
  }

  /**
   * 将字符串首字母转为小写。
   */
  @Test
  void testUncapitalize() {
    assertEquals("hello world", StringUtils.uncapitalize("Hello world"));
  }

  /**
   * 转换为大写使用指定区域设置。
   */
  @Test
  void testUpperCase_locale() {
    assertEquals("HELLO WORLD", StringUtils.upperCase("hello world", Locale.US));
  }

  /**
   * 检查字符串是否以指定前缀开头。
   */
  @Test
  @Deprecated
  void testStartsWith() {
    assertTrue(StringUtils.startsWith("Hello World", "Hello"));
    assertFalse(StringUtils.startsWith("Hello World", "hello"));
  }

  /**
   * 检查字符串是否以任意一个指定前缀开头。
   */
  @Test
  @Deprecated
  void testStartsWithAny() {
    assertTrue(StringUtils.startsWithAny("Hello World", "abc", "Hello", "xyz"));
  }

  /**
   * 检查字符串是否以指定前缀开头（忽略大小写）。
   */
  @Test
  @Deprecated
  void testStartsWithIgnoreCase() {
    assertTrue(StringUtils.startsWithIgnoreCase("Hello World", "hello"));
  }

  /**
   * 移除字符串两端的指定字符。
   */
  @Test
  void testStrip() {
    assertEquals("abc", StringUtils.strip("!!abc!!", "!"));
  }

  /**
   * 移除指定字符串的结尾部分。
   */
  @Test
  @Deprecated
  void testRemoveEnd() {
    assertEquals("Hello", StringUtils.removeEnd("HelloWorld", "World"));
  }

  /**
   * 移除指定字符串的结尾部分（忽略大小写）。
   */
  @Test
  @Deprecated
  void testRemoveEndIgnoreCase() {
    assertEquals("Hello", StringUtils.removeEndIgnoreCase("HelloWORLD", "world"));
  }

  /**
   * 移除第一次出现匹配正则的部分。
   */
  @Test
  @Deprecated
  void testRemoveFirst() {
    assertEquals("foo", StringUtils.removeFirst("abcfoo", "abc"));
  }

  /**
   * 忽略大小写移除所有指定字符串。
   */
  @Test
  @Deprecated
  void testRemoveIgnoreCase() {
    assertEquals("a", StringUtils.removeIgnoreCase("aBcBc", "bc"));
  }

  /**
   * 移除所有匹配正则表达式的部分。
   */
  @Test
  @Deprecated
  void testRemovePattern() {
    assertEquals("abc", StringUtils.removePattern("a1b2c", "\\d"));
  }

  /**
   * 移除开头的指定字符。
   */
  @Test
  void testRemoveStart_char() {
    assertEquals("bc", StringUtils.removeStart("abc", 'a'));
  }

  /**
   * 移除开头的指定字符串。
   */
  @Test
  @Deprecated
  void testRemoveStart_string() {
    assertEquals("World", StringUtils.removeStart("HelloWorld", "Hello"));
  }

  /**
   * 移除开头的指定字符串（忽略大小写）。
   */
  @Test
  @Deprecated
  void testRemoveStartIgnoreCase() {
    assertEquals("World", StringUtils.removeStartIgnoreCase("HELLOWorld", "hello"));
  }

  /**
   * 重复单个字符指定次数。
   */
  @Test
  void testRepeat_char() {
    assertEquals("aaa", StringUtils.repeat('a', 3));
  }

  /**
   * 重复字符串指定次数。
   */
  @Test
  void testRepeat_string() {
    assertEquals("abcabc", StringUtils.repeat("abc", 2));
  }

  /**
   * 使用分隔符重复字符串指定次数。
   */
  @Test
  void testRepeat_withSeparator() {
    assertEquals("abc|abc", StringUtils.repeat("abc", "|", 2));
  }

  /**
   * 替换所有匹配的字符串。
   */
  @Test
  @Deprecated
  void testReplace() {
    assertEquals("aXXc", StringUtils.replace("abc", "b", "XX"));
  }

  /**
   * 替换最多 max 次匹配的字符串。
   */
  @Test
  @Deprecated
  void testReplace_max() {
    assertEquals("aXXcb", StringUtils.replace("abcb", "b", "XX", 1));
  }

  /**
   * 替换所有匹配正则表达式的内容。
   */
  @Test
  @Deprecated
  void testReplaceAll() {
    assertEquals("abc", StringUtils.replaceAll("a1b2c", "\\d", ""));
  }

  /**
   * 单个字符替换。
   */
  @Test
  void testReplaceChars_single() {
    assertEquals("aec", StringUtils.replaceChars("abc", 'b', 'e'));
  }

  /**
   * 批量字符替换。
   * abc becomes xy, the c has no replacement so it's removed
   */
  @Test
  void testReplaceChars() {
    assertEquals("xy", StringUtils.replaceChars("abc", "abc", "xy"));
  }

  /**
   * 批量替换多个字符串。
   */
  @Test
  void testReplaceEach() {
    final String[] search = {"a", "b"};
    final String[] replace = {"x", "y"};
    assertEquals("xyc", StringUtils.replaceEach("abc", search, replace));
  }

  /**
   * 重复替换多个字符串。
   */
  @Test
  void testReplaceEachRepeatedly() {
    final String[] search = {"a", "b"};
    final String[] replace = {"b", "c"};
    assertEquals("cc", StringUtils.replaceEachRepeatedly("ab", search, replace));
  }

  /**
   * 替换第一个匹配正则的内容。
   */
  @Test
  @Deprecated
  void testReplaceFirst() {
    assertEquals("Xbc", StringUtils.replaceFirst("abc", "a", "X"));
  }

  /**
   * 忽略大小写替换所有匹配内容。
   */
  @Test
  @Deprecated
  void testReplaceIgnoreCase() {
    assertEquals("XyXy", StringUtils.replaceIgnoreCase("Abab", "ab", "Xy"));
  }

  /**
   * 忽略大小写替换最多 max 次。
   */
  @Test
  @Deprecated
  void testReplaceIgnoreCase_max() {
    assertEquals("Xyab", StringUtils.replaceIgnoreCase("Abab", "ab", "Xy", 1));
  }

  /**
   * 只替换一次。
   */
  @Test
  @Deprecated
  void testReplaceOnce() {
    assertEquals("aXb", StringUtils.replaceOnce("abb", "b", "X"));
  }

  /**
   * 忽略大小写只替换一次。
   */
  @Test
  @Deprecated
  void testReplaceOnceIgnoreCase() {
    assertEquals("Xy b", StringUtils.replaceOnceIgnoreCase("ab b", "AB", "Xy"));
  }

  /**
   * 根据正则替换。
   */
  @Test
  @Deprecated
  void testReplacePattern() {
    assertEquals("axc", StringUtils.replacePattern("a123c", "\\d+", "x"));
  }

  /**
   * 反转字符串。
   */
  @Test
  void testReverse() {
    assertEquals("cba", StringUtils.reverse("abc"));
    assertEquals("", StringUtils.reverse(""));
    assertNull(StringUtils.reverse(null));
  }

  /**
   * 按照分隔符反转字符串。
   */
  @Test
  void testReverseDelimited() {
    assertEquals("def.abc", StringUtils.reverseDelimited("abc.def", '.'));
  }
}
