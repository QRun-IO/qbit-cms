/*
 * Copyright (c) 2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

/*
 * Copyright © 2026. Kingsrook, LLC
 * 651 N Broad St Ste 205 # 6917 | Middletown DE 19709 | United States
 * contact@kingsrook.com | https://github.com/Kingsrook/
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

package com.kingsrook.qbits.cms;


import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.kingsrook.qqq.backend.module.rdbms.jdbc.ConnectionManager;
import com.kingsrook.qqq.backend.module.rdbms.model.metadata.RDBMSBackendMetaData;
import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** The changelog's contract with installs that already ran it: a released
 ** changeset never changes, and new versions only append.
 **
 ** Two files under src/test/resources/released hold what has shipped:
 **  - qbit-cms.changelog-0.1.0-RC.2.yaml, the first release, as tagged. An
 **    install made by it must migrate on with the current changelog, with no
 **    checksum waiver, and its history must stay as it was.
 **  - qbit-cms.changelog.released.yaml, the changelog as of the latest release.
 **    Every changeset in it must be in the current changelog unchanged and in
 **    the same order; new changesets go after them. When a release is cut, copy
 **    the current changelog over that file in the same change.
 **
 ** One exception is recorded: 0.1.0-RC.3 took runAlways off the first guard
 ** changeset (it rewrote its history row on every migration). Its changes are
 ** what they were, so its checksum is the one existing installs recorded.
 *******************************************************************************/
class CmsChangelogReleasedTest
{
   private static final String FIRST_RELEASE = "released/qbit-cms.changelog-0.1.0-RC.2.yaml";
   private static final String RELEASED      = "released/qbit-cms.changelog.released.yaml";
   private static final String GUARD         = "1.0.0-guard-existing-tables";



   /*******************************************************************************
    ** An install of the first release, migrated more than once as its guard did,
    ** migrates on with the current changelog: no checksum is waived, the rows it
    ** recorded are untouched, the content tables arrive, and a further migration
    ** changes nothing.
    *******************************************************************************/
   @Test
   void testAnInstallOfTheFirstReleaseMigratesOn() throws Exception
   {
      RDBMSBackendMetaData backend = CmsTestSupport.h2Backend();
      CmsTestSupport.migrate(backend, FIRST_RELEASE, Map.of());
      CmsTestSupport.migrate(backend, FIRST_RELEASE, Map.of());
      Map<String, String> first = history(backend);
      assertThat(first).containsKey(GUARD);
      assertThat(first.get(GUARD)).as("the first release ran its guard on every migration").contains("|RERAN");

      CmsTestSupport.migrate(backend, Map.of());
      Map<String, String> upgraded = history(backend);
      for(Map.Entry<String, String> row : first.entrySet())
      {
         assertThat(upgraded.get(row.getKey())).as("the history row of " + row.getKey() + " after the upgrade").isEqualTo(row.getValue());
      }
      assertThat(upgraded.keySet()).as("the content tables are created by the upgrade").contains("1.0.0-create-media", "1.0.0-create-blog_post");

      CmsTestSupport.migrate(backend, Map.of());
      assertThat(history(backend)).as("the history after a further migration").isEqualTo(upgraded);
   }



   /*******************************************************************************
    ** Every released changeset is in the current changelog, unchanged and in the
    ** same order; whatever is new comes after them. None runs on every migration.
    *******************************************************************************/
   @Test
   void testReleasedChangesetsNeverChange() throws Exception
   {
      List<Map<String, Object>> released = changeSets(RELEASED);
      List<Map<String, Object>> current  = changeSets(CmsQBitConfig.CHANGELOG);
      assertThat(released).hasSizeGreaterThan(40);
      assertThat(current.size()).as("changesets are only ever appended").isGreaterThanOrEqualTo(released.size());
      for(int i = 0; i < released.size(); i++)
      {
         assertThat(current.get(i)).as("released changeset " + released.get(i).get("id") + " (position " + i + ")").isEqualTo(released.get(i));
      }
      for(Map<String, Object> changeSet : current)
      {
         assertThat(changeSet).as("changeset " + changeSet.get("id") + " must not run on every migration").doesNotContainKey("runAlways");
         assertThat(changeSet).as("changeset " + changeSet.get("id") + " must not waive its checksum").doesNotContainKey("validCheckSum");
      }
   }



   /*******************************************************************************
    ** The change sets of a changelog on the classpath, in file order.
    *******************************************************************************/
   @SuppressWarnings("unchecked")
   private static List<Map<String, Object>> changeSets(String path) throws Exception
   {
      try(InputStream in = CmsChangelogReleasedTest.class.getClassLoader().getResourceAsStream(path))
      {
         assertThat(in).as(path).isNotNull();
         Map<String, Object>       root       = new Yaml().load(in);
         List<Map<String, Object>> entries    = (List<Map<String, Object>>) root.get("databaseChangeLog");
         List<Map<String, Object>> changeSets = new ArrayList<>();
         for(Map<String, Object> entry : entries)
         {
            if(entry.containsKey("changeSet"))
            {
               changeSets.add((Map<String, Object>) entry.get("changeSet"));
            }
         }
         return (changeSets);
      }
   }



   /*******************************************************************************
    ** The migration history by changeset id: order, date, checksum and how it ran.
    *******************************************************************************/
   private static Map<String, String> history(RDBMSBackendMetaData backend) throws Exception
   {
      Map<String, String> rows = new LinkedHashMap<>();
      try(Connection connection = ConnectionManager.getConnection(backend); Statement statement = connection.createStatement();
         ResultSet resultSet = statement.executeQuery("SELECT ID, ORDEREXECUTED, DATEEXECUTED, MD5SUM, EXECTYPE FROM DATABASECHANGELOG ORDER BY ORDEREXECUTED, ID"))
      {
         while(resultSet.next())
         {
            rows.put(resultSet.getString(1), resultSet.getString(2) + "|" + resultSet.getString(3) + "|" + resultSet.getString(4) + "|" + resultSet.getString(5));
         }
      }
      return (rows);
   }
}
