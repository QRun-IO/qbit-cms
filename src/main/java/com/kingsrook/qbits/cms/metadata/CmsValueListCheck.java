/*
 * Copyright (c) 2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

/*
 * Copyright 2026 Kingsrook, LLC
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

package com.kingsrook.qbits.cms.metadata;


import java.io.Serializable;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.kingsrook.qqq.backend.core.actions.customizers.TableCustomizerInterface;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.actions.AbstractActionInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.insert.InsertInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.update.UpdateInput;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.metadata.fields.QFieldMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.QPossibleValueSource;
import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.QPossibleValueSourceType;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.statusmessages.BadInputStatusMessage;


/*******************************************************************************
 ** Keeps a field whose possible-value source is a fixed list (a project's
 ** status, a rendition's format) to the values of that list: QQQ offers the
 ** list in a form but accepts any value in a write. A record with a value that
 ** is not on the list gets an error and is not written. On an update only the
 ** fields the update names are checked.
 **
 ** The table builder puts it on every table that has such a field; the
 ** changelog guards the same columns with check constraints.
 *******************************************************************************/
public class CmsValueListCheck implements TableCustomizerInterface
{

   /*******************************************************************************
    ** Mark each record whose value is not on its field's list.
    *******************************************************************************/
   @Override
   public List<QRecord> preInsertOrUpdate(AbstractActionInput input, List<QRecord> records, boolean isPreview, Optional<List<QRecord>> oldRecordList) throws QException
   {
      String tableName = input instanceof InsertInput insert ? insert.getTableName() : input instanceof UpdateInput update ? update.getTableName() : null;
      if(tableName == null || records == null)
      {
         return (records);
      }
      QTableMetaData table = QContext.getQInstance().getTable(tableName);
      for(QFieldMetaData field : table.getFields().values())
      {
         QPossibleValueSource source = field.getPossibleValueSourceName() == null ? null : QContext.getQInstance().getPossibleValueSource(field.getPossibleValueSourceName());
         if(source == null || source.getType() != QPossibleValueSourceType.ENUM)
         {
            continue;
         }
         Set<String> allowed = source.getEnumValues().stream().map(value -> String.valueOf(value.getId())).collect(Collectors.toSet());
         for(QRecord record : records)
         {
            Serializable value = record.getValue(field.getName());
            if(value != null && !"".equals(value) && !allowed.contains(String.valueOf(value)))
            {
               String label = field.getLabel() == null ? field.getName() : field.getLabel();
               record.addError(new BadInputStatusMessage(label + " must be one of: " + allowed.stream().sorted().collect(Collectors.joining(", "))));
            }
         }
      }
      return (records);
   }
}
