package com.k2boot.commons.lang3;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.text.StrBuilder;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ObjectUtilsTest {

  /**
   * 测试数组中所有值是否都不为null。
   * 如果任何值为null或数组为null，返回false；如果所有元素都不为null或数组为空，返回true。
   */
  @Test
  void testAllNotNull() {
    assertTrue(ObjectUtils.allNotNull(1, 2, 3));
    assertTrue(ObjectUtils.allNotNull());
    assertFalse(ObjectUtils.allNotNull((Object[]) null));
    assertFalse(ObjectUtils.allNotNull(null, null));
    assertFalse(ObjectUtils.allNotNull(null, 1));
    assertFalse(ObjectUtils.allNotNull(1, null));
    assertFalse(ObjectUtils.allNotNull(1, 2, null, 3));
  }

  /**
   * 测试数组中所有值是否都为null。
   * 如果所有值都为null，或数组为null/空，返回true；否则返回false。
   */
  @Test
  void testAllNull() {
    assertFalse(ObjectUtils.allNull(1, null));
    assertTrue(ObjectUtils.allNull((Object[]) null));
    assertTrue(ObjectUtils.allNull(null, null));
    assertFalse(ObjectUtils.allNull(1, 2));
  }

  /**
   * 测试数组中是否存在任何一个值不为null。
   * 如果所有值都为null，或数组为null/空，返回false；否则返回true。
   */
  @Test
  void testAnyNotNull() {
    assertTrue(ObjectUtils.anyNotNull(1, null));
    assertFalse(ObjectUtils.anyNotNull((Object[]) null));
    assertFalse(ObjectUtils.anyNotNull(null, null));
    assertTrue(ObjectUtils.anyNotNull(null, 1, null));
  }

  /**
   * 测试数组中是否存在任何一个值为null。
   * 如果任何一个值为null，或数组为null/空，返回true；否则返回false。
   */
  @Test
  void testAnyNull() {
    assertTrue(ObjectUtils.anyNull((Object[]) null));
    assertTrue(ObjectUtils.anyNull(null, null));
    assertTrue(ObjectUtils.anyNull(1, null));
    assertFalse(ObjectUtils.anyNull(1, 2, 3));
  }

  /**
   * 克隆一个对象。
   * 如果对象实现了Cloneable接口，则返回克隆，否则返回null。
   */
  @Test
  void testClone() {
    int[] original = {1, 2, 3};
    int[] cloned = ObjectUtils.clone(original);
    assertArrayEquals(original, cloned);

    String[] originalStr = {"a", "b", "c"};
    String[] clonedStr = ObjectUtils.clone(originalStr);
    assertArrayEquals(originalStr, clonedStr);

    assertNull(ObjectUtils.clone(null));

    Object obj = new Object();
    assertNull(ObjectUtils.clone(obj));
  }

  /**
   * 如果可能则克隆对象，否则返回原对象。
   * 如果对象实现了Cloneable接口，则返回克隆，否则返回原对象。
   */
  @Test
  void testCloneIfPossible() {
    int[] original = {1, 2, 3};
    int[] cloned = ObjectUtils.cloneIfPossible(original);
    assertArrayEquals(original, cloned);

    Object obj = new Object();
    assertSame(obj, ObjectUtils.cloneIfPossible(obj));
  }

  /**
   * 空安全比较两个可比较对象。null被认为小于非null值。
   */
  @Test
  void testCompare() {
    assertEquals(0, ObjectUtils.compare(null, null));
    assertTrue(ObjectUtils.compare(null, 1) < 0);
    assertTrue(ObjectUtils.compare(1, null) > 0);
    assertTrue(ObjectUtils.compare(1, 2) < 0);
    assertTrue(ObjectUtils.compare(2, 1) > 0);
    assertEquals(0, ObjectUtils.compare(1, 1));
  }

  /**
   * 空安全比较两个可比较对象，允许指定null是否大于非null值。
   */
  @Test
  void testCompareWithNullGreater() {
    assertEquals(0, ObjectUtils.compare(null, null, true));
    assertTrue(ObjectUtils.compare(null, 1, true) > 0);
    assertTrue(ObjectUtils.compare(1, null, true) < 0);
    assertTrue(ObjectUtils.compare(null, 1, false) < 0);
    assertTrue(ObjectUtils.compare(1, null, false) > 0);
  }

  /**
   * 返回传入的布尔值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTBoolean() {
    assertTrue(ObjectUtils.CONST(true));
    assertFalse(ObjectUtils.CONST(false));
  }

  /**
   * 返回传入的byte值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTByte() {
    assertEquals((byte) 127, ObjectUtils.CONST((byte) 127));
  }

  /**
   * 返回传入的char值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTChar() {
    assertEquals('a', ObjectUtils.CONST('a'));
  }

  /**
   * 返回传入的double值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTDouble() {
    assertEquals(1.0, ObjectUtils.CONST(1.0), 0.0001);
  }

  /**
   * 返回传入的float值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTFloat() {
    assertEquals(1.0f, ObjectUtils.CONST(1.0f), 0.0001);
  }

  /**
   * 返回传入的int值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTInt() {
    assertEquals(123, ObjectUtils.CONST(123));
  }

  /**
   * 返回传入的long值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTLong() {
    assertEquals(123L, ObjectUtils.CONST(123L));
  }

  /**
   * 返回传入的short值，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTShort() {
    assertEquals((short) 123, ObjectUtils.CONST((short) 123));
  }

  /**
   * 返回传入的对象，防止javac内联常量。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONSTObject() {
    String str = "abc";
    assertSame(str, ObjectUtils.CONST(str));
  }

  /**
   * 将传入的int转换为byte并返回，防止javac内联常量。
   * 如果传入值超出byte范围(-128到127)，则抛出IllegalArgumentException。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONST_BYTE() {
    assertEquals((byte) 127, ObjectUtils.CONST_BYTE(127));
    assertThrows(IllegalArgumentException.class, () -> ObjectUtils.CONST_BYTE(128));
  }

  /**
   * 将传入的int转换为short并返回，防止javac内联常量。
   * 如果传入值超出short范围(-32768到32767)，则抛出IllegalArgumentException。
   * 这可以在常量值未来变更时避免重新编译依赖此常量的代码。
   */
  @Test
  void testCONST_SHORT() {
    assertEquals((short) 127, ObjectUtils.CONST_SHORT(127));
    assertThrows(IllegalArgumentException.class, () -> ObjectUtils.CONST_SHORT(32768));
  }

  /**
   * 如果对象为null，返回默认值，否则返回对象本身。
   * 已废弃，使用 getIfNull(Object, Object) 替代。
   */
  @Test
  @Deprecated
  void testDefaultIfNull() {
    assertNull(ObjectUtils.defaultIfNull(null, null));
    assertEquals("", ObjectUtils.defaultIfNull(null, ""));
    assertEquals("zz", ObjectUtils.defaultIfNull(null, "zz"));
    assertEquals("abc", ObjectUtils.defaultIfNull("abc", "default"));
  }

  /**
   * 比较两个对象是否相等，处理null输入。
   * 已废弃，Java 7中已被 java.util.Objects.equals(Object, Object) 替代。
   */
  @Test
  @Deprecated
  void testEquals() {
    assertTrue(ObjectUtils.equals(null, null));
    assertFalse(ObjectUtils.equals(null, ""));
    assertFalse(ObjectUtils.equals("", null));
    assertTrue(ObjectUtils.equals("", ""));
    assertTrue(ObjectUtils.equals(Boolean.TRUE, Boolean.TRUE));
    assertFalse(ObjectUtils.equals(Boolean.TRUE, Boolean.FALSE));
  }

  /**
   * 返回数组中第一个不为null的值。
   * 如果所有值都为null或数组为null/空，则返回null。
   */
  @Test
  void testFirstNonNull() {
    assertNull(ObjectUtils.firstNonNull(null, null));
    assertEquals("", ObjectUtils.firstNonNull(null, ""));
    assertEquals("", ObjectUtils.firstNonNull(null, null, ""));
    assertEquals("zz", ObjectUtils.firstNonNull(null, "zz"));
    assertEquals("abc", ObjectUtils.firstNonNull("abc", "def"));
    assertNull(ObjectUtils.firstNonNull());
  }

  /**
   * 获取对象的Class，使用泛型。
   * 如果对象为null，返回null。
   */
  @Test
  void testGetClass() {
    String str = "abc";
    assertEquals(String.class, ObjectUtils.getClass(str));
    assertNull(ObjectUtils.getClass(null));
  }

  /**
   * 按顺序执行多个Supplier，返回第一个不为null的结果。
   * 一旦找到非null值，后续Supplier不再执行。如果所有结果都为null或没有提供Supplier，则返回null。
   */
  @Test
  void testGetFirstNonNull() {
    assertNull(ObjectUtils.getFirstNonNull(() -> null, () -> null));
    assertEquals("", ObjectUtils.getFirstNonNull(() -> null, () -> ""));
    assertEquals("zz", ObjectUtils.getFirstNonNull(() -> null, () -> "zz"));
    assertEquals("abc", ObjectUtils.getFirstNonNull(() -> "abc", () -> {
      throw new RuntimeException("Should not be called");
    }));
  }

  /**
   * 如果对象不为null返回对象，否则返回Supplier提供的默认值。
   */
  @Test
  void testGetIfNullWithSupplier() {
    assertNull(ObjectUtils.getIfNull(null, () -> null));
    assertEquals("", ObjectUtils.getIfNull(null, () -> ""));
    assertEquals("zz", ObjectUtils.getIfNull(null, () -> "zz"));
    assertEquals("abc", ObjectUtils.getIfNull("abc", () -> "default"));
  }

  /**
   * 如果对象不为null返回对象，否则返回默认值。
   */
  @Test
  void testGetIfNullWithDefault() {
    assertNull(ObjectUtils.getIfNull(null, null));
    assertEquals("", ObjectUtils.getIfNull(null, ""));
    assertEquals("zz", ObjectUtils.getIfNull(null, "zz"));
    assertEquals("abc", ObjectUtils.getIfNull("abc", "default"));
  }

  /**
   * 获取对象的哈希码，如果对象为null返回0。
   * 已废弃，Java 7中已被 java.util.Objects.hashCode(Object) 替代。
   */
  @Test
  @Deprecated
  void testHashCode() {
    assertEquals(0, ObjectUtils.hashCode(null));
    assertEquals("abc".hashCode(), ObjectUtils.hashCode("abc"));
  }

  /**
   * 返回对象哈希码的十六进制字符串表示。
   * 这是 Integer.toHexString(Objects.hashCode(object)) 的简写。
   */
  @Test
  void testHashCodeHex() {
    String str = "abc";
    assertEquals(Integer.toHexString(str.hashCode()), ObjectUtils.hashCodeHex(str));
  }

  /**
   * 计算多个对象的组合哈希码。
   * 已废弃，Java 7中已被 java.util.Objects.hash(Object...) 替代。
   */
  @Test
  @Deprecated
  void testHashCodeMulti() {
    assertEquals(1, ObjectUtils.hashCodeMulti());
    assertEquals(1, ObjectUtils.hashCodeMulti((Object[]) null));
  }

  /**
   * 返回对象标识哈希码的十六进制字符串表示。
   * 这是 Integer.toHexString(System.identityHashCode(object)) 的简写。
   */
  @Test
  void testIdentityHashCodeHex() {
    Object obj = new Object();
    assertEquals(Integer.toHexString(System.identityHashCode(obj)), ObjectUtils.identityHashCodeHex(obj));
  }

  /**
   * 将对象的标识toString追加到Appendable。
   * 如果对象没有覆盖toString方法，产生与Object类相同格式的输出。
   */
  @Test
  void testIdentityToStringAppendable() {
    StringBuilder sb = new StringBuilder();
    ObjectUtils.identityToString(sb, "");
    assertTrue(sb.toString().startsWith("java.lang.String@"));
  }

  /**
   * 获取对象的标识toString，如果对象为null返回null。
   * 如果对象没有覆盖toString方法，产生与Object类相同格式的输出。
   */
  @Test
  void testIdentityToStringObject() {
    assertNull(ObjectUtils.identityToString(null));
    String str = ObjectUtils.identityToString("");
    assertTrue(str.startsWith("java.lang.String@"));
  }

  /**
   * 将对象的标识toString追加到StrBuilder。
   * 已废弃，因为StrBuilder已移至commons-text，请使用其他identityToString方法。
   */
  @Deprecated
  @Test
  void testIdentityToStringStrBuilder() {
    StrBuilder builder = new StrBuilder();
    ObjectUtils.identityToString(builder, "");
    assertTrue(builder.toString().startsWith("java.lang.String@"));
  }

  /**
   * 将对象的标识toString追加到StringBuffer。
   * 如果对象没有覆盖toString方法，产生与Object类相同格式的输出。
   */
  @Test
  void testIdentityToStringStringBuffer() {
    StringBuffer buffer = new StringBuffer();
    ObjectUtils.identityToString(buffer, "");
    assertTrue(buffer.toString().startsWith("java.lang.String@"));
  }

  /**
   * 将对象的标识toString追加到StringBuilder。
   * 如果对象没有覆盖toString方法，产生与Object类相同格式的输出。
   */
  @Test
  void testIdentityToStringStringBuilder() {
    StringBuilder builder = new StringBuilder();
    ObjectUtils.identityToString(builder, "");
    assertTrue(builder.toString().startsWith("java.lang.String@"));
  }

  /**
   * 判断给定对象是否为数组（对象数组或基本类型数组），空安全。
   * 如果对象为null返回false，如果是数组返回true。
   */
  @Test
  void testIsArray() {
    assertFalse(ObjectUtils.isArray(null));
    assertFalse(ObjectUtils.isArray(""));
    assertTrue(ObjectUtils.isArray(new int[]{}));
    assertTrue(ObjectUtils.isArray(new Integer[]{1, 2, 3}));
    assertFalse(ObjectUtils.isArray(1234));
  }

  /**
   * 判断对象是否为空或null。
   * 支持以下类型：CharSequence、Array、Collection、Map、Optional。
   * 根据不同类型判断其是否为空。
   */
  @Test
  void testIsEmpty() {
    assertTrue(ObjectUtils.isEmpty(null));
    assertTrue(ObjectUtils.isEmpty(""));
    assertTrue(ObjectUtils.isEmpty(new int[]{}));
    assertTrue(ObjectUtils.isEmpty(new ArrayList<>()));
    assertTrue(ObjectUtils.isEmpty(new HashMap<>()));
    assertTrue(ObjectUtils.isEmpty(Optional.empty()));
    assertFalse(ObjectUtils.isEmpty("ab"));
    assertFalse(ObjectUtils.isEmpty(new int[]{1, 2, 3}));
    assertFalse(ObjectUtils.isEmpty(1234));
    assertFalse(ObjectUtils.isEmpty(Optional.of("")));
  }

  /**
   * 判断对象是否不为空且不为null。
   * 支持与isEmpty相同的类型，返回isEmpty的否定结果。
   */
  @Test
  void testIsNotEmpty() {
    assertFalse(ObjectUtils.isNotEmpty(null));
    assertFalse(ObjectUtils.isNotEmpty(""));
    assertTrue(ObjectUtils.isNotEmpty("ab"));
    assertTrue(ObjectUtils.isNotEmpty(new int[]{1, 2, 3}));
    assertFalse(ObjectUtils.isNotEmpty(new int[]{}));
  }

  /**
   * 在多个可比较对象中找到最大值，空安全。
   * null被认为小于非null值。
   */
  @Test
  void testMax() {
    assertEquals(3, ObjectUtils.max(1, 2, 3));
    assertEquals(5, ObjectUtils.max(5, 3, 1));
    assertNull(ObjectUtils.max((Integer[]) null));
    assertEquals(2, ObjectUtils.max(null, 2));
  }

  /**
   * 在多个可比较对象中找到中位数。
   * 如果总数是偶数，返回两个中间值中较小的那个。
   */
  @Test
  void testMedian() {
    assertEquals(3, ObjectUtils.median(1, 5, 3, 2, 4));
  }

  /**
   * 在多个可比较对象中找到最小值，空安全。
   * null被认为小于非null值。
   */
  @Test
  void testMin() {
    assertEquals(1, ObjectUtils.min(1, 2, 3));
    assertEquals(1, ObjectUtils.min(5, 3, 1));
    assertNull(ObjectUtils.min((Integer[]) null));
    assertEquals(1, ObjectUtils.min(null, 1));
  }

  /**
   * 找到出现频率最高的元素。
   * 如果没有唯一的最高频元素或没有提供元素，返回null。
   */
  @Test
  void testMode() {
    assertEquals('a', ObjectUtils.mode('a', 'b', 'a', 'c', 'a'));
    assertNull(ObjectUtils.mode('a', 'a', 'b', 'b'));
    assertNull(ObjectUtils.mode());
  }

  /**
   * 比较两个对象是否不相等，处理null输入。
   * 返回equals的否定结果。
   */
  @Test
  void testNotEqual() {
    assertFalse(ObjectUtils.notEqual(null, null));
    assertTrue(ObjectUtils.notEqual(null, ""));
    assertTrue(ObjectUtils.notEqual("", null));
    assertFalse(ObjectUtils.notEqual("", ""));
    assertTrue(ObjectUtils.notEqual(Boolean.TRUE, null));
    assertTrue(ObjectUtils.notEqual(Boolean.TRUE, "true"));
    assertFalse(ObjectUtils.notEqual(Boolean.TRUE, Boolean.TRUE));
    assertTrue(ObjectUtils.notEqual(Boolean.TRUE, Boolean.FALSE));
  }

  /**
   * 检查指定对象引用不为null也不为空。
   * 如果为null抛出NullPointerException，如果为空抛出IllegalArgumentException。
   * 返回原对象，如果通过检查。
   */
  @Test
  void testRequireNonEmpty() {
    String str = "abc";
    assertSame(str, ObjectUtils.requireNonEmpty(str));
    assertThrows(NullPointerException.class, () -> ObjectUtils.requireNonEmpty(null));
    assertThrows(IllegalArgumentException.class, () -> ObjectUtils.requireNonEmpty(""));
  }

  /**
   * 检查指定对象引用不为null也不为空，使用自定义异常消息。
   * 如果为null抛出NullPointerException，如果为空抛出IllegalArgumentException。
   * 返回原对象，如果通过检查。
   */
  @Test
  void testRequireNonEmptyWithMessage() {
    String str = "abc";
    assertSame(str, ObjectUtils.requireNonEmpty(str, "str"));
    assertThrows(NullPointerException.class, () -> ObjectUtils.requireNonEmpty(null, "null"));
    assertThrows(IllegalArgumentException.class, () -> ObjectUtils.requireNonEmpty("", "empty"));
  }

  /**
   * 获取对象的toString，如果对象为null返回空字符串。
   */
  @Test
  void testToString() {
    assertEquals("", ObjectUtils.toString(null));
    assertEquals("", ObjectUtils.toString(""));
    assertEquals("bat", ObjectUtils.toString("bat"));
    assertEquals("true", ObjectUtils.toString(Boolean.TRUE));
  }

  /**
   * 获取对象的toString，如果对象为null返回指定的默认字符串。
   * 已废弃，Java 7中已被 java.util.Objects.toString(Object, String) 替代。
   */
  @Test
  @Deprecated
  void testToStringWithNullStr() {
    assertNull(ObjectUtils.toString(null, (String) null));
    assertEquals("null", ObjectUtils.toString(null, "null"));
    assertEquals("", ObjectUtils.toString("", "null"));
    assertEquals("bat", ObjectUtils.toString("bat", "null"));
    assertEquals("true", ObjectUtils.toString(Boolean.TRUE, "null"));
  }

  /**
   * 从Supplier获取对象的toString，如果对象为null，使用Supplier提供的默认字符串。
   */
  @Test
  void testToStringWithSupplier() {
    assertEquals("default", ObjectUtils.toString(() -> null, () -> "default"));
    assertEquals("default", ObjectUtils.toString(() -> null, () -> "default"));
    assertEquals("", ObjectUtils.toString(() -> "", () -> "default"));
    assertEquals("bat", ObjectUtils.toString(() -> "bat", () -> "default"));
    assertEquals("true", ObjectUtils.toString(() -> Boolean.TRUE, () -> "default"));
  }
}
