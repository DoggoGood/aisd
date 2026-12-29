package com.doggogood.io;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * Reads a semicolon-separated file one line at a time.
 * Works on raw bytes, so memory use does not depend on the size of the file.
 */
final class CsvReader {

    private final InputStream in;
    private final byte[] buf = new byte[1 << 20]; // 1 MB buffer
    private int pos, lim;

    int len;
    byte[] line = new byte[1 << 14]; // 16 KB line buffer
    int lineNo = 0;

    int numOfFields = 0;

    // keep indexes of start and end of each field in line
    int fieldStarts[] = new int[64];
    int fieldEnds[] = new int[64];

    /**
     * Opens a CSV file for reading.
     *
     * @param f file to read
     * @throws IOException if the file cannot be opened
     */
    CsvReader(File f) throws IOException {
        in = new FileInputStream(f);
    }


    
    /**
     * Reads the next line and splits it into fields.
     * The previous line's data is overwritten.
     *
     * @return true if a line was read, false at the end of the file
     * @throws IOException if reading the file fails
     */
    boolean next() throws IOException {
        len = 0;
        boolean anyRead = false;
        boolean inQuotes = false;
        while(true) {
            if (pos == lim) {
                lim = in.read(buf, 0, buf.length);
                pos = 0;
                // EOF handling
                if (lim <= 0) {
                    lim = 0;
                    // in case there is no \n at end of file, we still want to return true for the last line
                    if (!anyRead) {
                        return false;
                    }
                    break;
                }
            }
            anyRead = true;
            int start = pos;
            // move pos to the end of row, the next \n that is not in quotes or to the end of buf
            while (pos < lim && (buf[pos] != '\n' || inQuotes)) {
                if (buf[pos] == '"') {
                    inQuotes = !inQuotes;
                }
                pos++;
            }
            int n = pos - start;
            // if not possible to fit in line, then resize, should be very rare, but better to be safe
            if (len + n > line.length) {
                line = Arrays.copyOf(line, Math.max(line.length * 2, len + n));
            }
            // copy bytes from buf to line, copy to line starting at len in case when \n was not found and we need to read more bytes from buf
            System.arraycopy(buf, start, line, len, n);
            len += n;
            // step over \n and finish reading line
            if (pos < lim) {
                pos++;
                break;
            }
        }
        // Excel check to fix EF BB BF at start of file, which is the UTF-8 BOM (Byte Order Mark)
        if (lineNo == 0 && len >= 3 && (line[0] & 0xFF) == 0xEF && (line[1] & 0xFF) == 0xBB && (line[2] & 0xFF) == 0xBF) {
            System.arraycopy(line, 3, line, 0, len - 3);
            len -= 3;
        }
        // Windows check to remove \r at end of line, which is the carriage return character
        if (len > 0 && line[len - 1] == '\r') {
           len--;
        }
        lineNo++;
        split();
        return true;
    }
    
    /**
     * Finds where each field of the current line starts and ends.
     * Saves the positions in fieldStarts and fieldEnds (end is exclusive).
     */
    void split() {
        numOfFields = 0;
        int start = 0;
        boolean inQuotes = false;
        for (int i = 0; i <= len; i++) {
            if (i < len && line[i] == '"') {
                inQuotes = !inQuotes;
            }
            // splits on ; outside quotes or at the end of a line
            if (i == len || (line[i] == ';' && !inQuotes)) {
                // if needed resize
                if (numOfFields == fieldStarts.length) {
                    fieldStarts = Arrays.copyOf(fieldStarts, fieldStarts.length * 2);
                    fieldEnds = Arrays.copyOf(fieldEnds, fieldEnds.length * 2);
                }
                int from = start;
                int to = i;
                // Remove quotes if needed
                if (to - from >= 2 && line[from] == '"' && line[to - 1] == '"') {
                    from++;
                    to--;
                }
                fieldStarts[numOfFields] = from;
                fieldEnds[numOfFields] = to;
                start = i + 1;
                numOfFields++;
            }
        }
    }
    /**
     * Reads a field as a decimal number multiplied by 10^places.
     * For example, 21.37 with 2 places gives 2137, and 67.42 with 3 places gives 67420.
     *
     * @param i index of field, starting from 0
     * @param places number of digits after the dot
     * @return the number as an int
     */

    int decimal(int i, int places) {
        int value = 0;
        int decimals = 0;
        boolean afterDecimal = false;
        if (fieldStarts[i] == fieldEnds[i]) {
            throw new NumberFormatException("empty field in line: " + lineNo);
        }
        for (int j = fieldStarts[i]; j < fieldEnds[i]; j++) {
            if (line[j] == '.') {
                afterDecimal = true;
                continue;
            }
            // Count number of decimal places 
            if (afterDecimal) {
                if (decimals == places) {
                    break;
                }
                decimals++;
            }
            if (line[j] < '0' || line[j] > '9') {
                throw new NumberFormatException("not a number: " + field(i) + " in line: " + lineNo);
            }
            value = value * 10 + (line[j] - '0');
        }
        // Add 0s at the end to reach desired lenght
        while (decimals < places) {
            value *= 10;
            decimals++;
        }
        return value;
    }
    // for testing    
    /**
     * Returns one field of the current line as text.
     * Creates a new String on every call, so avoid it in loops over large files.
     *
     * @param i index of the field, starting from 0
     * @return text of the field, decoded as UTF-8
     */
    String field(int i) {
        return new String(line, fieldStarts[i], fieldEnds[i] - fieldStarts[i], StandardCharsets.UTF_8);
    }

}
