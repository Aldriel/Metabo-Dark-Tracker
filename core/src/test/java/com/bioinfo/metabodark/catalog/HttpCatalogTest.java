/*
 * Copyright 2026 Maxime Ethier - Consultant en Bioinformatique/Biocomputing Consultant
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.bioinfo.metabodark.catalog;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.bioinfo.metabodark.model.ChemicalFamily;
import com.bioinfo.metabodark.model.LibraryEntry;
import com.bioinfo.metabodark.model.MsScan;
import com.bioinfo.metabodark.model.Polarity;

import org.junit.jupiter.api.Test;

import java.net.http.HttpClient;
import java.time.Duration;

/** Public-database calls stop cleanly when the calling thread is interrupted. */
class HttpCatalogTest {

    @Test
    void anInterruptedLookupKeepsTheInterruptFlag() {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
        HttpCatalog catalog = new HttpCatalog("http://127.0.0.1:1", null, null, client);
        LibraryEntry entry =
                new LibraryEntry(
                        "n",
                        "C",
                        "KEY",
                        "",
                        166,
                        Polarity.POSITIVE,
                        ChemicalFamily.UNCLASSIFIED,
                        new double[] {1},
                        new double[] {1});
        MsScan scan =
                new MsScan(
                        1, 2, 1, 166, 1, Polarity.POSITIVE, new double[] {1}, new double[] {1});
        Thread.currentThread().interrupt();
        try {
            assertTrue(catalog.describe(entry, scan).blank());
            assertTrue(Thread.currentThread().isInterrupted());
        } finally {
            Thread.interrupted();
        }
    }

    @Test
    void aBlankIdentifierAndAMissingScanSkipThePublicServices() {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
        HttpCatalog catalog =
                new HttpCatalog(
                        "http://127.0.0.1:1",
                        "http://127.0.0.1:1",
                        "http://127.0.0.1:1",
                        client);
        LibraryEntry blankKey =
                new LibraryEntry(
                        "n",
                        "C",
                        "",
                        "",
                        166,
                        Polarity.POSITIVE,
                        ChemicalFamily.UNCLASSIFIED,
                        new double[] {1},
                        new double[] {1});
        assertTrue(catalog.describe(blankKey, null).blank());
        assertTrue(catalog.describe(null, null).blank());
        LibraryEntry keyed =
                new LibraryEntry(
                        "n",
                        "C",
                        "KEY",
                        "",
                        166,
                        Polarity.POSITIVE,
                        ChemicalFamily.UNCLASSIFIED,
                        new double[] {1},
                        new double[] {1});
        HttpCatalog offline = new HttpCatalog(null, null, null, client);
        assertTrue(offline.describe(keyed, null).blank());
    }
}
