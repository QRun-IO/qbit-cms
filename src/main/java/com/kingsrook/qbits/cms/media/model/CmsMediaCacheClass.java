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

package com.kingsrook.qbits.cms.media.model;


import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.PossibleValueEnum;


/*******************************************************************************
 ** How long browsers and CDNs may keep a media type's files. Its
 ** possible-value source is named after the media tables
 ** (cms_media_cache_class).
 *******************************************************************************/
public enum CmsMediaCacheClass implements PossibleValueEnum<String>
{
   IMMUTABLE("Immutable (1 year)"),
   MUTABLE("Mutable (1 day)");

   /** The logical possible-value source name (the prefix is added). */
   public static final String NAME = "media_cache_class";

   private final String label;



   /*******************************************************************************
    ** Constructor.
    *******************************************************************************/
   CmsMediaCacheClass(String label)
   {
      this.label = label;
   }



   /*******************************************************************************
    ** The stored value.
    *******************************************************************************/
   @Override
   public String getPossibleValueId()
   {
      return (name());
   }



   /*******************************************************************************
    ** The label.
    *******************************************************************************/
   @Override
   public String getPossibleValueLabel()
   {
      return (label);
   }
}
