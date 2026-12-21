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

package com.bioinfo.metabodark.parse;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.bioinfo.metabodark.model.Polarity;

import org.junit.jupiter.api.Test;

class ReaderDetailsTest {

    @Test
    void blankRetentionAndPolarity() {
        assertEquals(0, SpectrumReader.retentionSeconds("   "), 0);
        assertEquals(0, SpectrumReader.retentionSeconds(null), 0);
        assertEquals(Polarity.UNKNOWN, SpectrumReader.polarity(null));
        assertEquals(Polarity.UNKNOWN, SpectrumReader.polarity("other"));
        assertEquals(Polarity.POSITIVE, SpectrumReader.polarity("Positive"));
        assertEquals(Polarity.NEGATIVE, SpectrumReader.polarity("neg"));
        assertEquals(45, SpectrumReader.retentionSeconds("PT45S"), 0);
        assertEquals(0, SpectrumReader.retentionSeconds("PT10X"), 0);
    }
}
