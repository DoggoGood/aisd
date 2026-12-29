package com.doggogood.io;

import java.io.File;

import org.junit.jupiter.api.Test;

public class DataCheck {
    @Test
    void should_ReadDrogiBdot10k() throws Exception {
        File f = new File("../data/drogi_bdot10k.csv");
        CsvReader r = new CsvReader(f);
        // skip header
        r.next();

        // When
        int good = 0;
        int bad = 0;
        while (r.next()) {
            if (r.numOfFields != 15) {
                System.out.println("Bad line found: " + r.lineNo + ": " + r.numOfFields + " fields");
                bad++;
                continue;
            }
            good++;
            r.decimal(10, 2); // length
            r.decimal(11, 7); // start lon
            r.decimal(12, 7); // start lat
            r.decimal(13, 2); // end lon
            r.decimal(14, 2); // end lat
        }

        System.out.println("Good: " + good);
        System.out.println("Bad: " + bad);
    }
}
