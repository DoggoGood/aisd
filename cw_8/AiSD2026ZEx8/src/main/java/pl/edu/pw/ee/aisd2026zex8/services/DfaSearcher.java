package pl.edu.pw.ee.aisd2026zex8.services;

import java.io.IOException;
import java.io.Reader;

public interface DfaSearcher {
    int findFirst(Reader reader) throws IOException;
    int[] findAll(Reader reader) throws IOException;
}
