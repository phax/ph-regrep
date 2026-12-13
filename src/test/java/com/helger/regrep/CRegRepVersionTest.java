/*
 * Copyright (C) 2021-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.regrep;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Test class for class {@link CRegRepVersion}.
 *
 * @author Philip Helger
 */
public final class CRegRepVersionTest
{
  @Test
  public void testBasic ()
  {
    assertNotNull (CRegRepVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CRegRepVersion.BUILD_VERSION);
    assertFalse (CRegRepVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CRegRepVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CRegRepVersion.BUILD_TIMESTAMP);
    assertFalse (CRegRepVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
