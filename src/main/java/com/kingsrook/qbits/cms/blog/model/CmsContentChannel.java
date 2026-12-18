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

package com.kingsrook.qbits.cms.blog.model;


import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.PossibleValueEnum;


/*******************************************************************************
 ** Where a related version of a piece of content is meant to be published.
 ** Its possible-value source gets the table prefix (cms_content_channel).
 *******************************************************************************/
public enum CmsContentChannel implements PossibleValueEnum<String>
{
   WEBSITE("Website"),
   LINKEDIN("LinkedIn"),
   MEDIUM("Medium"),
   FACEBOOK("Facebook"),
   OTHER("Other");

   /** The logical possible-value source name (the prefix is added). */
   public static final String NAME = "content_channel";

   private final String label;



   /*******************************************************************************
    ** Constructor.
    *******************************************************************************/
   CmsContentChannel(String label)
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
