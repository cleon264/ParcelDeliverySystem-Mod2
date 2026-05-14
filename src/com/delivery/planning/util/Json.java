package com.delivery.planning.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Minimal JSON parser and serializer in pure Java (no external dependencies).
 *
 * Supports the standard JSON value types:
 *   - object  ->  Map<String, Object>  (LinkedHashMap, preserves key order)
 *   - array   ->  List<Object>          (ArrayList)
 *   - string  ->  String
 *   - number  ->  Long (integer) or Double (decimal/exponent)
 *   - boolean ->  Boolean
 *   - null    ->  Java null
 *
 * Intentionally compact (~250 lines) so first-year students can read it end to end.
 */
public final class Json {

    private Json() {}

    // -------- Public API --------

    public static Object parse(String text) {
        Parser p = new Parser(text);
        p.skipWhitespace();
        Object value = p.readValue();
        p.skipWhitespace();
        if (!p.atEnd()) {
            throw new IllegalArgumentException("JSON parse error: unexpected trailing content at position " + p.pos);
        }
        return value;
    }

    public static String stringify(Object value) {
        return stringify(value, true);
    }

    public static String stringify(Object value, boolean pretty) {
        StringBuilder sb = new StringBuilder();
        write(sb, value, pretty, 0);
        return sb.toString();
    }

    public static Object readFile(Path path) throws IOException {
        String text = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
        return parse(text);
    }

    public static void writeFile(Path path, Object value) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.write(path, stringify(value, true).getBytes(StandardCharsets.UTF_8));
    }

    // -------- Convenience type helpers --------

    @SuppressWarnings("unchecked")
    public static Map<String, Object> asObject(Object o) {
        if (o == null) return new LinkedHashMap<>();
        if (o instanceof Map) return (Map<String, Object>) o;
        throw new IllegalArgumentException("Expected JSON object, got " + o.getClass().getSimpleName());
    }

    @SuppressWarnings("unchecked")
    public static List<Object> asArray(Object o) {
        if (o == null) return new ArrayList<>();
        if (o instanceof List) return (List<Object>) o;
        throw new IllegalArgumentException("Expected JSON array, got " + o.getClass().getSimpleName());
    }

    public static String asString(Object o) {
        return o == null ? null : o.toString();
    }

    public static int asInt(Object o) {
        if (o == null) return 0;
        if (o instanceof Number) return ((Number) o).intValue();
        return Integer.parseInt(o.toString());
    }

    public static double asDouble(Object o) {
        if (o == null) return 0.0;
        if (o instanceof Number) return ((Number) o).doubleValue();
        return Double.parseDouble(o.toString());
    }

    // -------- Writer --------

    private static void write(StringBuilder sb, Object value, boolean pretty, int indent) {
        if (value == null)                  sb.append("null");
        else if (value instanceof String)   writeString(sb, (String) value);
        else if (value instanceof Boolean)  sb.append(value.toString());
        else if (value instanceof Number)   sb.append(value.toString());
        else if (value instanceof Map)      writeObject(sb, (Map<?, ?>) value, pretty, indent);
        else if (value instanceof List)     writeArray(sb, (List<?>) value, pretty, indent);
        else                                writeString(sb, value.toString());
    }

    private static void writeObject(StringBuilder sb, Map<?, ?> map, boolean pretty, int indent) {
        if (map.isEmpty()) { sb.append("{}"); return; }
        sb.append('{');
        boolean first = true;
        for (Map.Entry<?, ?> e : map.entrySet()) {
            if (!first) sb.append(',');
            if (pretty) newline(sb, indent + 1);
            writeString(sb, e.getKey().toString());
            sb.append(':');
            if (pretty) sb.append(' ');
            write(sb, e.getValue(), pretty, indent + 1);
            first = false;
        }
        if (pretty) newline(sb, indent);
        sb.append('}');
    }

    private static void writeArray(StringBuilder sb, List<?> list, boolean pretty, int indent) {
        if (list.isEmpty()) { sb.append("[]"); return; }
        sb.append('[');
        boolean first = true;
        for (Object item : list) {
            if (!first) sb.append(',');
            if (pretty) newline(sb, indent + 1);
            write(sb, item, pretty, indent + 1);
            first = false;
        }
        if (pretty) newline(sb, indent);
        sb.append(']');
    }

    private static void newline(StringBuilder sb, int indent) {
        sb.append('\n');
        for (int i = 0; i < indent; i++) sb.append("  ");
    }

    private static void writeString(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '\\': sb.append("\\\\"); break;
                case '"':  sb.append("\\\""); break;
                case '\n': sb.append("\\n");  break;
                case '\r': sb.append("\\r");  break;
                case '\t': sb.append("\\t");  break;
                case '\b': sb.append("\\b");  break;
                case '\f': sb.append("\\f");  break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        sb.append('"');
    }

    // -------- Parser --------

    private static final class Parser {
        final String text;
        int pos = 0;

        Parser(String text) { this.text = text; }

        boolean atEnd() { return pos >= text.length(); }

        void skipWhitespace() {
            while (!atEnd() && Character.isWhitespace(text.charAt(pos))) pos++;
        }

        Object readValue() {
            skipWhitespace();
            if (atEnd()) throw err("unexpected end of input");
            char c = text.charAt(pos);
            switch (c) {
                case '{': return readObject();
                case '[': return readArray();
                case '"': return readString();
                case 't': case 'f': return readBoolean();
                case 'n': return readNull();
                default:
                    if (c == '-' || (c >= '0' && c <= '9')) return readNumber();
                    throw err("unexpected character '" + c + "'");
            }
        }

        Map<String, Object> readObject() {
            expect('{');
            Map<String, Object> map = new LinkedHashMap<>();
            skipWhitespace();
            if (peek() == '}') { pos++; return map; }
            while (true) {
                skipWhitespace();
                String key = readString();
                skipWhitespace();
                expect(':');
                Object value = readValue();
                map.put(key, value);
                skipWhitespace();
                char c = peek();
                if (c == ',') { pos++; continue; }
                if (c == '}') { pos++; return map; }
                throw err("expected ',' or '}'");
            }
        }

        List<Object> readArray() {
            expect('[');
            List<Object> list = new ArrayList<>();
            skipWhitespace();
            if (peek() == ']') { pos++; return list; }
            while (true) {
                list.add(readValue());
                skipWhitespace();
                char c = peek();
                if (c == ',') { pos++; continue; }
                if (c == ']') { pos++; return list; }
                throw err("expected ',' or ']'");
            }
        }

        String readString() {
            expect('"');
            StringBuilder sb = new StringBuilder();
            while (!atEnd()) {
                char c = text.charAt(pos++);
                if (c == '"') return sb.toString();
                if (c == '\\') {
                    if (atEnd()) throw err("unterminated escape");
                    char esc = text.charAt(pos++);
                    switch (esc) {
                        case '"':  sb.append('"');  break;
                        case '\\': sb.append('\\'); break;
                        case '/':  sb.append('/');  break;
                        case 'n':  sb.append('\n'); break;
                        case 'r':  sb.append('\r'); break;
                        case 't':  sb.append('\t'); break;
                        case 'b':  sb.append('\b'); break;
                        case 'f':  sb.append('\f'); break;
                        case 'u':
                            if (pos + 4 > text.length()) throw err("invalid unicode escape");
                            sb.append((char) Integer.parseInt(text.substring(pos, pos + 4), 16));
                            pos += 4;
                            break;
                        default: throw err("invalid escape '\\" + esc + "'");
                    }
                } else {
                    sb.append(c);
                }
            }
            throw err("unterminated string");
        }

        Object readNumber() {
            int start = pos;
            if (peek() == '-') pos++;
            while (!atEnd() && "0123456789.eE+-".indexOf(text.charAt(pos)) >= 0) pos++;
            String token = text.substring(start, pos);
            if (token.contains(".") || token.contains("e") || token.contains("E")) {
                return Double.parseDouble(token);
            }
            try { return Long.parseLong(token); }
            catch (NumberFormatException e) { return Double.parseDouble(token); }
        }

        Boolean readBoolean() {
            if (text.startsWith("true", pos))  { pos += 4; return Boolean.TRUE;  }
            if (text.startsWith("false", pos)) { pos += 5; return Boolean.FALSE; }
            throw err("invalid boolean literal");
        }

        Object readNull() {
            if (text.startsWith("null", pos)) { pos += 4; return null; }
            throw err("invalid null literal");
        }

        char peek() { return atEnd() ? '\0' : text.charAt(pos); }

        void expect(char c) {
            if (atEnd() || text.charAt(pos) != c) throw err("expected '" + c + "'");
            pos++;
        }

        IllegalArgumentException err(String msg) {
            return new IllegalArgumentException("JSON parse error at position " + pos + ": " + msg);
        }
    }
}
