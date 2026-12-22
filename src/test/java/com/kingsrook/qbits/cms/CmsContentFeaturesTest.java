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

package com.kingsrook.qbits.cms;


import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import com.kingsrook.qbits.cms.metadata.CmsValueListCheck;
import com.kingsrook.qbits.cms.security.CmsRole;
import com.kingsrook.qbits.cms.security.CmsSecurity;
import com.kingsrook.qqq.backend.core.actions.customizers.TableCustomizers;
import com.kingsrook.qqq.backend.core.actions.dashboard.RenderWidgetAction;
import com.kingsrook.qqq.backend.core.actions.tables.CountAction;
import com.kingsrook.qqq.backend.core.actions.tables.DeleteAction;
import com.kingsrook.qqq.backend.core.actions.tables.GetAction;
import com.kingsrook.qqq.backend.core.actions.tables.InsertAction;
import com.kingsrook.qqq.backend.core.actions.tables.QueryAction;
import com.kingsrook.qqq.backend.core.actions.tables.UpdateAction;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.exceptions.QPermissionDeniedException;
import com.kingsrook.qqq.backend.core.instances.QInstanceValidator;
import com.kingsrook.qqq.backend.core.model.actions.tables.count.CountInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.delete.DeleteInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.get.GetInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.insert.InsertInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QCriteriaOperator;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterCriteria;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QueryInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.update.UpdateInput;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetInput;
import com.kingsrook.qqq.backend.core.model.actions.widgets.RenderWidgetOutput;
import com.kingsrook.qqq.backend.core.model.dashboard.widgets.RawHTML;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.fields.AdornmentType;
import com.kingsrook.qqq.backend.core.model.metadata.fields.FieldAdornment;
import com.kingsrook.qqq.backend.core.model.metadata.fields.QFieldType;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QAppMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.permissions.PermissionLevel;
import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.QPossibleValueSourceType;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.utils.JsonUtils;
import com.kingsrook.qqq.backend.module.rdbms.jdbc.ConnectionManager;
import com.kingsrook.qqq.backend.module.rdbms.model.metadata.RDBMSBackendMetaData;
import com.kingsrook.qqq.backend.module.rdbms.model.metadata.RDBMSTableBackendDetails;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


/*******************************************************************************
 ** The content features (MEDIA, BLOG, PROJECTS, PHOTOS): what they produce,
 ** how they depend on each other, their install on H2 and content written
 ** through QQQ's own actions.
 *******************************************************************************/
class CmsContentFeaturesTest
{
   private static final List<String> CONTENT_TABLES = List.of("cms_media_type", "cms_media", "cms_blog_type", "cms_blog", "cms_author", "cms_blog_tag", "cms_blog_post",
      "cms_blog_post_tag_int", "cms_blog_post_media", "cms_blog_post_version", "cms_project_category", "cms_project", "cms_project_update", "cms_photo_album_folder",
      "cms_photo_album", "cms_photo", "cms_photo_tag", "cms_photo_tag_int");

   private static final List<String> VALUE_LISTS = List.of("cms_media_rendition_format", "cms_media_cache_class", "cms_content_channel", "cms_content_format",
      "cms_content_version_status", "cms_project_status");



   /*******************************************************************************
    **
    *******************************************************************************/
   @AfterEach
   void afterEach()
   {
      QContext.clear();
   }



   /*******************************************************************************
    ** Every content table is a standard, visible table with its own
    ** possible-value source; value lists, file previews, help text,
    ** associations, areas and the nav are as designed; the instance is valid.
    *******************************************************************************/
   @Test
   void testProduce() throws Exception
   {
      QInstance     qInstance = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
      CmsQBitConfig config    = config();
      new CmsQBitProducer().withQBitConfig(config).produce(qInstance);
      new QInstanceValidator().validate(qInstance);

      assertThat(CmsTables.definitions()).hasSize(29);
      assertThat(CmsTables.valueListNames()).hasSize(6).isSorted();
      for(String name : CONTENT_TABLES)
      {
         QTableMetaData table = qInstance.getTable(name);
         assertThat(table).as(name).isNotNull();
         assertThat(((RDBMSTableBackendDetails) table.getBackendDetails()).getTableName()).isEqualTo(name);
         assertThat(table.getPermissionRules().getLevel()).isEqualTo(PermissionLevel.READ_INSERT_EDIT_DELETE_PERMISSIONS);
         assertThat(table.getIsHidden()).as(name + " is visible").isFalse();
         assertThat(table.getField("createDate").getBackendName()).isEqualTo("create_date");
         assertThat(table.getField("modifyDate").getIsEditable()).isFalse();
         assertThat(qInstance.getPossibleValueSource(name)).as(name + " PVS").isNotNull();
      }
      for(String name : VALUE_LISTS)
      {
         assertThat(qInstance.getPossibleValueSource(name)).as(name).isNotNull();
         assertThat(qInstance.getPossibleValueSource(name).getType()).isEqualTo(QPossibleValueSourceType.ENUM);
      }
      assertThat(qInstance.getTable("cms_media_type").getField("thumbnailFormat").getPossibleValueSourceName()).isEqualTo("cms_media_rendition_format");
      assertThat(qInstance.getTable("cms_media_type").getField("cacheClass").getPossibleValueSourceName()).isEqualTo("cms_media_cache_class");
      assertThat(qInstance.getTable("cms_project").getField("projectStatus").getPossibleValueSourceName()).isEqualTo("cms_project_status");
      assertThat(qInstance.getTable("cms_blog_post_version").getField("channel").getPossibleValueSourceName()).isEqualTo("cms_content_channel");
      assertThat(qInstance.getTable("cms_blog_post").getField("featuredMediaId").getPossibleValueSourceName()).isEqualTo("cms_media");
      assertThat(qInstance.getTable("cms_blog_post").getField("content").getType()).isEqualTo(QFieldType.TEXT);
      assertThat(qInstance.getTable("cms_author").getField("socialLinks").getType()).isEqualTo(QFieldType.TEXT);
      assertThat(qInstance.getTable("cms_photo_album").getField("locationLatitude").getType()).isEqualTo(QFieldType.DECIMAL);
      assertThat(qInstance.getTable("cms_photo_album").getField("photoAlbumFolderId").getBackendName()).isEqualTo("photo_album_folder_id");
      assertThat(qInstance.getTable("cms_blog_post").getRecordLabelFields()).containsExactly("title");
      assertThat(qInstance.getTable("cms_media").getLabel()).isEqualTo("Media");
      assertThat(qInstance.getTable("cms_blog_post_media").getLabel()).isEqualTo("Blog Post Media");
      assertThat(qInstance.getTable("cms_project_category").getLabel()).isEqualTo("Project Categories");

      FieldAdornment stored = qInstance.getTable("cms_media").getField("publicUrl").getAdornment(AdornmentType.FILE_PREVIEW).orElseThrow();
      assertThat(stored.getValues()).containsEntry(AdornmentType.FilePreviewValues.THUMBNAIL_URL_FIELD, "thumbnailUrl")
         .containsEntry(AdornmentType.FilePreviewValues.FILE_NAME_FIELD, "fileName").containsEntry(AdornmentType.FilePreviewValues.ALT_TEXT_FIELD, "altText");
      FieldAdornment image = qInstance.getTable("cms_blog_post").getField("featuredImage").getAdornment(AdornmentType.FILE_PREVIEW).orElseThrow();
      assertThat(image.getValues()).containsEntry(AdornmentType.FilePreviewValues.DEFAULT_MIME_TYPE, "image/*")
         .containsEntry(AdornmentType.FilePreviewValues.ALT_TEXT_FIELD, "title").doesNotContainKey(AdornmentType.FilePreviewValues.THUMBNAIL_URL_FIELD);
      assertThat(qInstance.getTable("cms_media_type").getField("allowedMimeTypes").getHelpContents()).hasSize(1);

      //////////////////////////////////////////////////////////////////
      // a table with a value-list field checks it on every write      //
      //////////////////////////////////////////////////////////////////
      for(String name : List.of("cms_media_type", "cms_blog_post_version", "cms_project"))
      {
         assertThat(qInstance.getTable(name).getCustomizer(TableCustomizers.PRE_INSERT_RECORD.getRole()).orElseThrow().getName()).isEqualTo(CmsValueListCheck.class.getName());
         assertThat(qInstance.getTable(name).getCustomizer(TableCustomizers.PRE_UPDATE_RECORD.getRole()).orElseThrow().getName()).isEqualTo(CmsValueListCheck.class.getName());
      }
      assertThat(qInstance.getTable("cms_blog").getCustomizer(TableCustomizers.PRE_INSERT_RECORD.getRole())).isEmpty();

      assertThat(qInstance.getTable("cms_blog").getAssociations()).extracting("name").containsExactly("tags");
      assertThat(qInstance.getTable("cms_blog_post").getAssociations()).extracting("name").containsExactly("tags", "media");
      assertThat(qInstance.getTable("cms_project").getAssociations()).extracting("name").containsExactly("updates");
      assertThat(qInstance.getTable("cms_photo_album").getAssociations()).extracting("name").containsExactly("photos");
      assertThat(qInstance.getTable("cms_project").getSections()).extracting("name")
         .contains("cms_project_cms_project_update_projectId", "cms_project_cms_photo_album_projectId", "cms_project_cms_blog_post_version_projectId");

      QAppMetaData top = qInstance.getApp("cms");
      assertThat(top.getChildren()).extracting("name").containsExactly("cmsSites", "cmsPages", "cmsNavigation", "cmsMedia", "cmsBlogs", "cmsProjects", "cmsPhotos");
      assertThat(qInstance.getApp("cmsBlogs").getWidgets()).containsExactly("cmsBlogsHome");
      assertThat(navTables(qInstance)).contains("cms_media", "cms_media_type", "cms_blog_post", "cms_blog", "cms_author", "cms_blog_type", "cms_project",
            "cms_project_category", "cms_photo_album", "cms_photo_album_folder", "cms_photo_tag")
         .doesNotContain("cms_blog_tag", "cms_blog_post_tag_int", "cms_blog_post_media", "cms_blog_post_version", "cms_project_update", "cms_photo", "cms_photo_tag_int");
   }



   /*******************************************************************************
    ** A feature that is off produces nothing, and what refers to it loses its
    ** lookup and its list; blogs, projects and photos need media.
    *******************************************************************************/
   @Test
   void testFeatureSubsets() throws Exception
   {
      QInstance blogs = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
      new CmsQBitProducer().withQBitConfig(config().withFeatures(EnumSet.of(CmsFeature.CORE, CmsFeature.MEDIA, CmsFeature.BLOG))).produce(blogs);
      new QInstanceValidator().validate(blogs);
      assertThat(blogs.getTable("cms_project")).isNull();
      assertThat(blogs.getTable("cms_photo_album")).isNull();
      assertThat(blogs.getTable("cms_blog_post_version").getField("projectId").getPossibleValueSourceName()).isNull();
      assertThat(blogs.getPossibleValueSource("cms_project_status")).isNull();
      assertThat(blogs.getPossibleValueSource("cms_content_channel")).isNotNull();
      assertThat(blogs.getApp("cms").getChildren()).extracting("name").containsExactly("cmsSites", "cmsPages", "cmsNavigation", "cmsMedia", "cmsBlogs");

      QInstance projects = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
      new CmsQBitProducer().withQBitConfig(config().withFeatures(EnumSet.of(CmsFeature.CORE, CmsFeature.MEDIA, CmsFeature.PROJECTS))).produce(projects);
      new QInstanceValidator().validate(projects);
      assertThat(projects.getTable("cms_blog")).isNull();
      assertThat(projects.getTable("cms_project").getSections()).extracting("name").contains("cms_project_cms_project_update_projectId")
         .doesNotContain("cms_project_cms_photo_album_projectId", "cms_project_cms_blog_post_version_projectId");
      assertThat(projects.getPossibleValueSource("cms_content_channel")).isNull();

      QInstance media = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
      new CmsQBitProducer().withQBitConfig(config().withFeatures(EnumSet.of(CmsFeature.CORE, CmsFeature.MEDIA))).produce(media);
      new QInstanceValidator().validate(media);
      assertThat(media.getTable("cms_media")).isNotNull();
      assertThat(media.getTable("cms_author")).isNull();

      QInstance core = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
      new CmsQBitProducer().withQBitConfig(config().withFeatures(EnumSet.of(CmsFeature.CORE))).produce(core);
      assertThat(core.getTables().keySet()).noneMatch(CONTENT_TABLES::contains);
      assertThat(core.getPossibleValueSources().keySet()).noneMatch(VALUE_LISTS::contains);

      for(CmsFeature feature : List.of(CmsFeature.BLOG, CmsFeature.PROJECTS, CmsFeature.PHOTOS))
      {
         QInstance qInstance = CmsTestSupport.blankInstance(CmsTestSupport.h2Backend());
         assertThatThrownBy(() -> new CmsQBitProducer().withQBitConfig(config().withFeatures(EnumSet.of(CmsFeature.CORE, feature))).produce(qInstance))
            .hasMessageContaining("feature " + feature + " requires MEDIA");
      }
   }



   /*******************************************************************************
    ** Fresh install with every feature: the schema check passes, generic media
    ** and blog types are seeded, and content round-trips with its defaults,
    ** its children through associations and its unique keys.
    *******************************************************************************/
   @Test
   void testInstallAndContent() throws Exception
   {
      RDBMSBackendMetaData backend = CmsTestSupport.h2Backend();
      CmsTestSupport.migrate(backend, Map.of());
      QInstance     qInstance = CmsTestSupport.blankInstance(backend);
      CmsQBitConfig config    = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND);
      new CmsQBitProducer().withQBitConfig(config).produce(qInstance);
      new QInstanceValidator().validate(qInstance);
      assertThat(config.getRuntime().getSchemaProblems()).isEmpty();

      CmsTestSupport.session(qInstance, CmsSecurity.permissionsFor(config, Set.of(CmsRole.ADMIN)));
      assertThat(count("cms_media_type")).isEqualTo(5);
      assertThat(count("cms_blog_type")).isEqualTo(2);
      QRecord imageType = one("cms_media_type", "code", "IMAGE");
      assertThat(imageType.getValueString("allowedExtensions")).isEqualTo("jpg,jpeg,png,heic,heif");
      assertThat(imageType.getValueInteger("maxFileSizeMb")).isEqualTo(25);
      assertThat(imageType.getValueBoolean("stripMetadata")).isTrue();
      assertThat(imageType.getValueString("thumbnailFormat")).isEqualTo("JPEG");
      assertThat(one("cms_media_type", "code", "VIDEO").getValueBoolean("stripMetadata")).isFalse();

      Integer siteId  = insert("cms_site", new QRecord().withValue("name", "Example").withValue("shortName", "example"));
      Integer mediaId = insert("cms_media", new QRecord().withValue("name", "Harbour at dawn").withValue("mediaTypeId", imageType.getValue("id")).withValue("siteId", siteId)
         .withValue("publicUrl", "https://files.example.com/harbour.jpg").withValue("thumbnailUrl", "https://files.example.com/harbour-thumb.jpg")
         .withValue("mimeType", "image/jpeg").withValue("altText", "Boats in a harbour at dawn"));
      assertThat(get("cms_media", mediaId).getValueBoolean("isActive")).isTrue();

      Integer blogId = insert("cms_blog", new QRecord().withValue("name", "News").withValue("shortName", "news").withValue("slug", "news")
         .withValue("blogTypeId", one("cms_blog_type", "code", "SITE_BLOG").getValue("id")).withValue("siteId", siteId)
         .withAssociatedRecord("tags", new QRecord().withValue("name", "Releases").withValue("slug", "releases")));
      Integer tagId    = one("cms_blog_tag", "slug", "releases").getValueInteger("id");
      Integer authorId = insert("cms_author", new QRecord().withValue("name", "Ada Example").withValue("shortName", "ada").withValue("slug", "ada")
         .withValue("profileMediaId", mediaId));
      assertThat(get("cms_author", authorId).getValueBoolean("isActive")).isTrue();

      Integer postId = insert("cms_blog_post", post("first", blogId, authorId).withValue("content", "x".repeat(5000)).withValue("featuredMediaId", mediaId)
         .withAssociatedRecord("tags", new QRecord().withValue("blogTagId", tagId))
         .withAssociatedRecord("media", new QRecord().withValue("mediaId", mediaId).withValue("url", "https://files.example.com/harbour.jpg")));
      QRecord post = new GetAction().execute(new GetInput("cms_blog_post").withPrimaryKey(postId).withIncludeAssociations(true)).getRecord();
      assertThat(post.getValueString("content")).hasSize(5000);
      assertThat(post.getValueBoolean("isPublished")).isFalse();
      assertThat(post.getValueBoolean("isFeatured")).isFalse();
      assertThat(post.getValueInteger("readTime")).isEqualTo(4);
      assertThat(post.getValueLong("viewCount")).isZero();
      assertThat(post.getValue("createDate")).isNotNull();
      assertThat(post.getAssociatedRecords().get("tags")).hasSize(1);
      assertThat(post.getAssociatedRecords().get("media")).hasSize(1);
      assertThat(post.getAssociatedRecords().get("media").get(0).getValueInteger("sortOrder")).isZero();

      //////////////////////////////////////////////////////////////////
      // a slug is unique within its blog: the second insert is an    //
      // error on the record, not a second row                        //
      //////////////////////////////////////////////////////////////////
      QRecord duplicate = new InsertAction().execute(new InsertInput("cms_blog_post").withRecord(post("first", blogId, authorId).withValue("name", "Other")
         .withValue("shortName", "other"))).getRecords().get(0);
      assertThat(duplicate.getErrors()).isNotEmpty();
      assertThat(count("cms_blog_post")).isEqualTo(1);

      Integer versionId = insert("cms_blog_post_version", new QRecord().withValue("blogPostId", postId).withValue("name", "LinkedIn").withValue("variantKey", "linkedin")
         .withValue("channel", "LINKEDIN").withValue("content", "Short version"));
      assertThat(get("cms_blog_post_version", versionId).getValueString("contentFormat")).isEqualTo("MARKDOWN");
      assertThat(get("cms_blog_post_version", versionId).getValueString("status")).isEqualTo("DRAFT");

      Integer categoryId = insert("cms_project_category", new QRecord().withValue("siteId", siteId).withValue("name", "Software").withValue("title", "Software projects")
         .withValue("slug", "software"));
      Integer projectId = insert("cms_project", new QRecord().withValue("name", "Harbour").withValue("shortName", "harbour").withValue("slug", "harbour")
         .withValue("title", "The Harbour Project").withValue("siteId", siteId).withValue("categoryId", categoryId)
         .withAssociatedRecord("updates", new QRecord().withValue("slug", "kickoff").withValue("title", "Kickoff").withValue("content", "We started.")
            .withValue("updateDate", Instant.parse("2026-11-01T12:00:00Z"))));
      QRecord project = new GetAction().execute(new GetInput("cms_project").withPrimaryKey(projectId).withIncludeAssociations(true)).getRecord();
      assertThat(project.getValueString("projectStatus")).isEqualTo("ACTIVE");
      assertThat(project.getValueInteger("imageFocalX")).isEqualTo(50);
      assertThat(project.getValueBoolean("isPublished")).isFalse();
      assertThat(project.getAssociatedRecords().get("updates")).hasSize(1);

      //////////////////////////////////////////////////////////////////
      // a value-list field takes only the values of its list: an      //
      // insert or an edit with another value is an error on the       //
      // record, and the database refuses it too                       //
      //////////////////////////////////////////////////////////////////
      QRecord odd = new InsertAction().execute(new InsertInput("cms_project").withRecord(new QRecord().withValue("name", "Odd").withValue("shortName", "odd")
         .withValue("slug", "odd").withValue("title", "Odd").withValue("siteId", siteId).withValue("categoryId", categoryId).withValue("projectStatus", "NO_SUCH_STATUS")))
         .getRecords().get(0);
      assertThat(odd.getErrors()).extracting(Object::toString).anyMatch(e -> e.contains("must be one of: ACTIVE, ARCHIVED, IN_PROGRESS, PLANNED"));
      assertThat(count("cms_project")).isEqualTo(1);
      QRecord oddEdit = new UpdateAction().execute(new UpdateInput("cms_project").withRecord(new QRecord().withValue("id", projectId).withValue("projectStatus", "NOPE")))
         .getRecords().get(0);
      assertThat(oddEdit.getErrors()).isNotEmpty();
      assertThat(get("cms_project", projectId).getValueString("projectStatus")).isEqualTo("ACTIVE");
      assertThat(new UpdateAction().execute(new UpdateInput("cms_project").withRecord(new QRecord().withValue("id", projectId).withValue("projectStatus", "ARCHIVED")))
         .getRecords().get(0).getErrors()).isEmpty();
      assertThat(new UpdateAction().execute(new UpdateInput("cms_project").withRecord(new QRecord().withValue("id", projectId).withValue("title", "The Harbour Project")))
         .getRecords().get(0).getErrors()).isEmpty();
      assertThat(get("cms_project", projectId).getValueString("projectStatus")).isEqualTo("ARCHIVED");
      try(Connection connection = ConnectionManager.getConnection(backend); Statement statement = connection.createStatement())
      {
         assertThatThrownBy(() -> statement.execute("UPDATE cms_project SET project_status = 'NOPE'")).isInstanceOf(SQLException.class);
         assertThatThrownBy(() -> statement.execute("UPDATE cms_project SET image_focal_x = 101")).isInstanceOf(SQLException.class);
         assertThatThrownBy(() -> statement.execute("UPDATE cms_media_type SET thumbnail_format = 'GIF'")).isInstanceOf(SQLException.class);
         assertThatThrownBy(() -> statement.execute("UPDATE cms_blog_post_version SET channel = 'FAX'")).isInstanceOf(SQLException.class);
      }

      Integer folderId = insert("cms_photo_album_folder", new QRecord().withValue("siteId", siteId).withValue("name", "Travel").withValue("slug", "travel"));
      Integer albumId = insert("cms_photo_album", new QRecord().withValue("siteId", siteId).withValue("photoAlbumFolderId", folderId).withValue("projectId", projectId)
         .withValue("name", "Harbour mornings").withValue("shortName", "harbour").withValue("slug", "harbour").withValue("locationLatitude", new BigDecimal("41.878100"))
         .withAssociatedRecord("photos", new QRecord().withValue("title", "First light").withValue("slug", "first-light").withValue("mediaId", mediaId)));
      QRecord album = new GetAction().execute(new GetInput("cms_photo_album").withPrimaryKey(albumId).withIncludeAssociations(true)).getRecord();
      assertThat(album.getValueBigDecimal("locationLatitude")).isEqualByComparingTo("41.8781");
      assertThat(album.getAssociatedRecords().get("photos")).hasSize(1);
      Integer photoId    = album.getAssociatedRecords().get("photos").get(0).getValueInteger("id");
      Integer photoTagId = insert("cms_photo_tag", new QRecord().withValue("name", "Dawn").withValue("slug", "dawn"));
      insert("cms_photo_tag_int", new QRecord().withValue("photoId", photoId).withValue("photoTagId", photoTagId));
      assertThat(new GetAction().execute(new GetInput("cms_photo").withPrimaryKey(photoId).withIncludeAssociations(true)).getRecord().getAssociatedRecords().get("tags"))
         .hasSize(1);

      /////////////////////////////////////////////////////////////////
      // every child list of the content features renders for a row //
      /////////////////////////////////////////////////////////////////
      Map<String, Integer> lists = Map.ofEntries(Map.entry("cms_media_type_cms_media_mediaTypeId", imageType.getValueInteger("id")),
         Map.entry("cms_blog_cms_blog_post_blogId", blogId), Map.entry("cms_blog_cms_blog_tag_blogId", blogId), Map.entry("cms_author_cms_blog_post_authorId", authorId),
         Map.entry("cms_blog_tag_cms_blog_post_tag_int_blogTagId", tagId), Map.entry("cms_blog_post_cms_blog_post_tag_int_blogPostId", postId),
         Map.entry("cms_blog_post_cms_blog_post_media_blogPostId", postId), Map.entry("cms_blog_post_cms_blog_post_version_blogPostId", postId),
         Map.entry("cms_project_category_cms_project_categoryId", categoryId), Map.entry("cms_project_cms_project_update_projectId", projectId),
         Map.entry("cms_project_cms_photo_album_projectId", projectId), Map.entry("cms_project_cms_blog_post_version_projectId", projectId),
         Map.entry("cms_photo_album_folder_cms_photo_album_folder_parentId", folderId), Map.entry("cms_photo_album_folder_cms_photo_album_photoAlbumFolderId", folderId),
         Map.entry("cms_photo_album_cms_photo_photoAlbumId", albumId), Map.entry("cms_photo_cms_photo_tag_int_photoId", photoId),
         Map.entry("cms_photo_tag_cms_photo_tag_int_photoTagId", photoTagId));
      for(Map.Entry<String, Integer> list : lists.entrySet())
      {
         assertThat(qInstance.getWidget(list.getKey())).as(list.getKey()).isNotNull();
         RenderWidgetOutput output = new RenderWidgetAction().execute(new RenderWidgetInput().withWidgetMetaData(qInstance.getWidget(list.getKey()))
            .withUrlParams(new HashMap<>(Map.of("id", String.valueOf(list.getValue())))));
         assertThat(JsonUtils.toJson(output.getWidgetData())).as(list.getKey()).isNotEmpty();
      }

      /////////////////////////////////////////////////////////////////
      // the homes count the new content and say what needs a look  //
      /////////////////////////////////////////////////////////////////
      String top = html(qInstance, "cmsHome");
      assertThat(top).contains("Media", "Blogs", "Projects", "Photos", "/app/cmsBlogs", "1 blog post");
      String blogsHome = html(qInstance, "cmsBlogsHome");
      assertThat(blogsHome).contains("Unpublished blog posts", "New blog post", "New author", "/app/cms_blog_post/");
      assertThat(html(qInstance, "cmsMediaHome")).contains("Harbour at dawn", "New media").doesNotContain("medias");
      assertThat(html(qInstance, "cmsProjectsHome")).contains("The Harbour Project", "Unpublished projects");
      assertThat(html(qInstance, "cmsPhotosHome")).contains("Unpublished photo albums", "New album folder");
   }



   /*******************************************************************************
    ** Features can be installed later: a run that names a feature creates its
    ** tables, and the links between two features appear when both are there. A
    ** feature whose needs are not named installs nothing.
    *******************************************************************************/
   @Test
   void testFeaturesInstalledLater() throws Exception
   {
      RDBMSBackendMetaData backend = CmsTestSupport.h2Backend();
      CmsTestSupport.migrate(backend, Map.of("cms.features", "CORE,MEDIA,BLOG"));
      CmsQBitConfig blogs = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND).withFeatures(EnumSet.of(CmsFeature.CORE, CmsFeature.MEDIA, CmsFeature.BLOG));
      new CmsQBitProducer().withQBitConfig(blogs).produce(CmsTestSupport.blankInstance(backend));
      assertThat(blogs.getRuntime().getSchemaProblems()).isEmpty();
      assertThat(exists(backend, "TABLES", "TABLE_NAME", "cms_blog_post")).isTrue();
      assertThat(exists(backend, "TABLES", "TABLE_NAME", "cms_project")).isFalse();
      assertThat(exists(backend, "TABLE_CONSTRAINTS", "CONSTRAINT_NAME", "fk_cms_blog_post_version_project_id")).isFalse();

      CmsQBitConfig all = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND).withStartupMode(CmsStartupMode.DEGRADED);
      new CmsQBitProducer().withQBitConfig(all).produce(CmsTestSupport.blankInstance(backend));
      assertThat(all.getRuntime().getSchemaProblems()).anyMatch(p -> p.contains("1.0.0-create-project") && p.contains("PROJECTS"))
         .noneMatch(p -> p.contains("1.0.0-create-blog_post "));

      CmsTestSupport.migrate(backend, Map.of());
      CmsQBitConfig later = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND);
      new CmsQBitProducer().withQBitConfig(later).produce(CmsTestSupport.blankInstance(backend));
      assertThat(later.getRuntime().getSchemaProblems()).isEmpty();
      assertThat(exists(backend, "TABLES", "TABLE_NAME", "cms_project")).isTrue();
      assertThat(exists(backend, "TABLE_CONSTRAINTS", "CONSTRAINT_NAME", "fk_cms_blog_post_version_project_id")).isTrue();
      assertThat(exists(backend, "TABLE_CONSTRAINTS", "CONSTRAINT_NAME", "fk_cms_photo_album_project_update_id")).isTrue();

      RDBMSBackendMetaData incomplete = CmsTestSupport.h2Backend();
      CmsTestSupport.migrate(incomplete, Map.of("cms.features", "CORE,BLOG"));
      assertThat(exists(incomplete, "TABLES", "TABLE_NAME", "cms_page")).isTrue();
      assertThat(exists(incomplete, "TABLES", "TABLE_NAME", "cms_blog")).isFalse();
      assertThat(exists(incomplete, "TABLES", "TABLE_NAME", "cms_media")).isFalse();
   }



   /*******************************************************************************
    ** An existing table with a content-feature name halts the install; nothing
    ** is overwritten.
    *******************************************************************************/
   @Test
   void testExistingContentTableHalts() throws Exception
   {
      RDBMSBackendMetaData backend = CmsTestSupport.h2Backend();
      try(Connection connection = ConnectionManager.getConnection(backend); Statement statement = connection.createStatement())
      {
         statement.execute("CREATE TABLE cms_media (id INT PRIMARY KEY, name VARCHAR(10))");
         statement.execute("INSERT INTO cms_media VALUES (1, 'theirs')");
      }
      assertThatThrownBy(() -> CmsTestSupport.migrate(backend, Map.of())).hasStackTraceContaining("was not created by qbit-cms");
      try(Connection connection = ConnectionManager.getConnection(backend); Statement statement = connection.createStatement();
         ResultSet resultSet = statement.executeQuery("SELECT name FROM cms_media WHERE id = 1"))
      {
         assertThat(resultSet.next()).isTrue();
         assertThat(resultSet.getString(1)).isEqualTo("theirs");
      }
      assertThat(exists(backend, "TABLES", "TABLE_NAME", "cms_blog")).isFalse();
   }



   /*******************************************************************************
    ** Role ceilings hold for content: editors write content and not the media
    ** and blog types, drafters do not delete, viewers only read, and a feature
    ** that is off grants nothing.
    *******************************************************************************/
   @Test
   void testRoleCeilings() throws Exception
   {
      CmsQBitConfig config = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND);
      Set<String>   editor = CmsSecurity.permissionsFor(config, Set.of(CmsRole.EDITOR));
      assertThat(editor).contains("cms_blog_post.insert", "cms_blog_post.delete", "cms_media.edit", "cms_photo.insert", "cms_project_update.edit", "cms_media_type.read")
         .doesNotContain("cms_media_type.edit", "cms_blog_type.insert");
      assertThat(CmsSecurity.permissionsFor(config, Set.of(CmsRole.DRAFTER))).contains("cms_blog_post.insert").doesNotContain("cms_blog_post.delete");
      assertThat(CmsSecurity.permissionsFor(config, Set.of(CmsRole.VIEWER))).contains("cms_photo.read").allMatch(p -> p.endsWith(".read"));
      CmsQBitConfig coreOnly = new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND).withFeatures(EnumSet.of(CmsFeature.CORE));
      assertThat(CmsSecurity.permissionsFor(coreOnly, Set.of(CmsRole.ADMIN))).noneMatch(p -> p.startsWith("cms_blog") || p.startsWith("cms_media"));

      RDBMSBackendMetaData backend = CmsTestSupport.h2Backend();
      CmsTestSupport.migrate(backend, Map.of());
      QInstance qInstance = CmsTestSupport.blankInstance(backend);
      qInstance.setEnforcePermissionsInCoreActions(true);
      new CmsQBitProducer().withQBitConfig(config).produce(qInstance);

      CmsTestSupport.session(qInstance, editor);
      Integer siteId = insert("cms_site", new QRecord().withValue("name", "Example").withValue("shortName", "example"));
      Integer mediaId = insert("cms_media", new QRecord().withValue("name", "Chart").withValue("mediaTypeId", 1).withValue("siteId", siteId));
      assertThatThrownBy(() -> new UpdateAction().execute(new UpdateInput("cms_media_type").withRecord(new QRecord().withValue("id", 1).withValue("name", "X"))))
         .isInstanceOf(QPermissionDeniedException.class);
      assertThatThrownBy(() -> new InsertAction().execute(new InsertInput("cms_blog_type").withRecord(new QRecord().withValue("name", "X").withValue("code", "X"))))
         .isInstanceOf(QPermissionDeniedException.class);

      CmsTestSupport.session(qInstance, CmsSecurity.permissionsFor(config, Set.of(CmsRole.DRAFTER)));
      assertThatThrownBy(() -> new DeleteAction().execute(new DeleteInput("cms_media").withPrimaryKey(mediaId))).isInstanceOf(QPermissionDeniedException.class);

      CmsTestSupport.session(qInstance, CmsSecurity.permissionsFor(config, Set.of(CmsRole.VIEWER)));
      assertThat(new QueryAction().execute(new QueryInput("cms_media")).getRecords()).hasSize(1);
      assertThatThrownBy(() -> new InsertAction().execute(new InsertInput("cms_photo_tag").withRecord(new QRecord().withValue("name", "X").withValue("slug", "x"))))
         .isInstanceOf(QPermissionDeniedException.class);

      CmsTestSupport.session(qInstance, Set.of());
      assertThatThrownBy(() -> new QueryAction().execute(new QueryInput("cms_blog_post"))).isInstanceOf(QPermissionDeniedException.class);
      assertThat(html(qInstance, "cmsBlogsHome")).contains("do not have access to Blogs");
   }



   /*******************************************************************************
    ** The configuration without a database check.
    *******************************************************************************/
   private static CmsQBitConfig config()
   {
      return (new CmsQBitConfig().withBackendName(CmsTestSupport.BACKEND).withStartupMode(CmsStartupMode.SKIP));
   }



   /*******************************************************************************
    ** A post of a blog.
    *******************************************************************************/
   private static QRecord post(String slug, Integer blogId, Integer authorId)
   {
      return (new QRecord().withValue("name", slug).withValue("shortName", slug).withValue("title", "Post " + slug).withValue("slug", slug)
         .withValue("content", "Text").withValue("authorId", authorId).withValue("blogId", blogId));
   }



   /*******************************************************************************
    ** The tables in the nav.
    *******************************************************************************/
   private static List<String> navTables(QInstance qInstance)
   {
      return (qInstance.getApps().values().stream().filter(a -> a.getSections() != null).flatMap(a -> a.getSections().stream())
         .flatMap(s -> s.getTables() == null ? Stream.<String>empty() : s.getTables().stream()).toList());
   }



   /*******************************************************************************
    ** Whether the database catalog lists a name (H2 folds unquoted names to
    ** upper case).
    *******************************************************************************/
   private static boolean exists(RDBMSBackendMetaData backend, String catalogTable, String column, String name) throws Exception
   {
      String sql = switch(catalogTable + "." + column)
      {
         case "TABLES.TABLE_NAME" -> "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE LOWER(TABLE_NAME) = ?";
         case "TABLE_CONSTRAINTS.CONSTRAINT_NAME" -> "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS WHERE LOWER(CONSTRAINT_NAME) = ?";
         default -> throw (new IllegalArgumentException("Unsupported catalog lookup: " + catalogTable + "." + column));
      };
      try(Connection connection = ConnectionManager.getConnection(backend);
         java.sql.PreparedStatement statement = connection.prepareStatement(sql))
      {
         statement.setString(1, name);
         try(ResultSet resultSet = statement.executeQuery())
         {
            resultSet.next();
            return (resultSet.getInt(1) > 0);
         }
      }
   }



   /*******************************************************************************
    ** A home widget's HTML.
    *******************************************************************************/
   private static String html(QInstance qInstance, String widgetName) throws QException
   {
      RawHTML html = (RawHTML) new RenderWidgetAction().execute(new RenderWidgetInput().withWidgetMetaData(qInstance.getWidget(widgetName))).getWidgetData();
      return (html.getHtml());
   }



   /*******************************************************************************
    ** Insert a record that must be accepted.
    *******************************************************************************/
   private static Integer insert(String table, QRecord record) throws QException
   {
      List<QRecord> records = new InsertAction().execute(new InsertInput(table).withRecord(record)).getRecords();
      assertThat(records.get(0).getErrors()).as(table).isEmpty();
      return (records.get(0).getValueInteger("id"));
   }



   /*******************************************************************************
    ** One record by primary key.
    *******************************************************************************/
   private static QRecord get(String table, Integer id) throws QException
   {
      return (new GetAction().execute(new GetInput(table).withPrimaryKey(id)).getRecord());
   }



   /*******************************************************************************
    ** The one record with a field value.
    *******************************************************************************/
   private static QRecord one(String table, String field, String value) throws QException
   {
      List<QRecord> records = new QueryAction().execute(new QueryInput(table).withFilter(new QQueryFilter(new QFilterCriteria(field, QCriteriaOperator.EQUALS, value))))
         .getRecords();
      assertThat(records).as(table + " " + field + " " + value).hasSize(1);
      return (records.get(0));
   }



   /*******************************************************************************
    ** The number of records of a table.
    *******************************************************************************/
   private static Integer count(String table) throws QException
   {
      return (new CountAction().execute(new CountInput(table)).getCount());
   }
}
