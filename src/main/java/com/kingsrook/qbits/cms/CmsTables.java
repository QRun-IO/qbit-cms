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


import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.kingsrook.qbits.cms.blog.model.CmsAuthor;
import com.kingsrook.qbits.cms.blog.model.CmsBlog;
import com.kingsrook.qbits.cms.blog.model.CmsBlogPost;
import com.kingsrook.qbits.cms.blog.model.CmsBlogPostMedia;
import com.kingsrook.qbits.cms.blog.model.CmsBlogPostTag;
import com.kingsrook.qbits.cms.blog.model.CmsBlogPostVersion;
import com.kingsrook.qbits.cms.blog.model.CmsBlogTag;
import com.kingsrook.qbits.cms.blog.model.CmsBlogType;
import com.kingsrook.qbits.cms.blog.model.CmsContentChannel;
import com.kingsrook.qbits.cms.blog.model.CmsContentFormat;
import com.kingsrook.qbits.cms.blog.model.CmsContentVersionStatus;
import com.kingsrook.qbits.cms.core.model.CmsDomain;
import com.kingsrook.qbits.cms.core.model.CmsMenu;
import com.kingsrook.qbits.cms.core.model.CmsMenuItem;
import com.kingsrook.qbits.cms.core.model.CmsPage;
import com.kingsrook.qbits.cms.core.model.CmsPageSection;
import com.kingsrook.qbits.cms.core.model.CmsPageSectionType;
import com.kingsrook.qbits.cms.core.model.CmsPageType;
import com.kingsrook.qbits.cms.core.model.CmsRedirect;
import com.kingsrook.qbits.cms.core.model.CmsRedirectType;
import com.kingsrook.qbits.cms.core.model.CmsSite;
import com.kingsrook.qbits.cms.core.model.CmsSnippet;
import com.kingsrook.qbits.cms.media.model.CmsMedia;
import com.kingsrook.qbits.cms.media.model.CmsMediaCacheClass;
import com.kingsrook.qbits.cms.media.model.CmsMediaRenditionFormat;
import com.kingsrook.qbits.cms.media.model.CmsMediaType;
import com.kingsrook.qbits.cms.metadata.CmsTableDefinition;
import com.kingsrook.qbits.cms.metadata.CmsTableDefinition.Kind;
import com.kingsrook.qbits.cms.photos.model.CmsPhoto;
import com.kingsrook.qbits.cms.photos.model.CmsPhotoAlbum;
import com.kingsrook.qbits.cms.photos.model.CmsPhotoAlbumFolder;
import com.kingsrook.qbits.cms.photos.model.CmsPhotoTag;
import com.kingsrook.qbits.cms.photos.model.CmsPhotoTagLink;
import com.kingsrook.qbits.cms.projects.model.CmsProject;
import com.kingsrook.qbits.cms.projects.model.CmsProjectCategory;
import com.kingsrook.qbits.cms.projects.model.CmsProjectStatus;
import com.kingsrook.qbits.cms.projects.model.CmsProjectUpdate;
import com.kingsrook.qqq.backend.core.model.metadata.possiblevalues.PossibleValueEnum;
import com.kingsrook.qqq.backend.core.model.metadata.tables.Tier;


/*******************************************************************************
 ** The CMS tables: logical names (the physical name is the configured prefix
 ** plus the logical name, CmsQBitConfig.applyPrefix) and their definitions.
 ** Java code names CMS tables only through these constants and the config, so
 ** a host can choose any prefix (spec section 2.4).
 *******************************************************************************/
public final class CmsTables
{
   public static final String SITE               = CmsSite.TABLE_NAME;
   public static final String DOMAIN             = CmsDomain.TABLE_NAME;
   public static final String REDIRECT           = CmsRedirect.TABLE_NAME;
   public static final String REDIRECT_TYPE      = CmsRedirectType.TABLE_NAME;
   public static final String PAGE               = CmsPage.TABLE_NAME;
   public static final String PAGE_TYPE          = CmsPageType.TABLE_NAME;
   public static final String PAGE_SECTION       = CmsPageSection.TABLE_NAME;
   public static final String PAGE_SECTION_TYPE  = CmsPageSectionType.TABLE_NAME;
   public static final String SNIPPET            = CmsSnippet.TABLE_NAME;
   public static final String MENU               = CmsMenu.TABLE_NAME;
   public static final String MENU_ITEM          = CmsMenuItem.TABLE_NAME;

   public static final String MEDIA_TYPE         = CmsMediaType.TABLE_NAME;
   public static final String MEDIA              = CmsMedia.TABLE_NAME;
   public static final String BLOG_TYPE          = CmsBlogType.TABLE_NAME;
   public static final String BLOG               = CmsBlog.TABLE_NAME;
   public static final String AUTHOR             = CmsAuthor.TABLE_NAME;
   public static final String BLOG_TAG           = CmsBlogTag.TABLE_NAME;
   public static final String BLOG_POST          = CmsBlogPost.TABLE_NAME;
   public static final String BLOG_POST_TAG_INT  = CmsBlogPostTag.TABLE_NAME;
   public static final String BLOG_POST_MEDIA    = CmsBlogPostMedia.TABLE_NAME;
   public static final String BLOG_POST_VERSION  = CmsBlogPostVersion.TABLE_NAME;
   public static final String PROJECT_CATEGORY   = CmsProjectCategory.TABLE_NAME;
   public static final String PROJECT            = CmsProject.TABLE_NAME;
   public static final String PROJECT_UPDATE     = CmsProjectUpdate.TABLE_NAME;
   public static final String PHOTO_ALBUM_FOLDER = CmsPhotoAlbumFolder.TABLE_NAME;
   public static final String PHOTO_ALBUM        = CmsPhotoAlbum.TABLE_NAME;
   public static final String PHOTO              = CmsPhoto.TABLE_NAME;
   public static final String PHOTO_TAG          = CmsPhotoTag.TABLE_NAME;
   public static final String PHOTO_TAG_INT      = CmsPhotoTagLink.TABLE_NAME;

   private static final List<CmsTableDefinition> DEFINITIONS = List.of(
      CmsTableDefinition.builder(SITE, CmsSite.class, CmsFeature.CORE, "Site", "language", Kind.MAIN)
         .recordLabel("name")
         .section("site", "Site", "language", Tier.T1, "id", "name", "shortName", "description")
         .child(DOMAIN, "siteId", "Domains", null, "name")
         .unique("name")
         .build(),
      CmsTableDefinition.builder(DOMAIN, CmsDomain.class, CmsFeature.CORE, "Domain", "dns", Kind.CHILD)
         .recordLabel("fqdn")
         .section("domain", "Domain", "dns", Tier.T1, "id", "fqdn", "siteId", "isPrimary", "name", "shortName", "description")
         .unique("shortName").unique("name").unique("fqdn")
         .build(),
      CmsTableDefinition.builder(REDIRECT, CmsRedirect.class, CmsFeature.CORE, "Redirect", "open_in_new", Kind.MAIN)
         .section("redirect", "Redirect", "open_in_new", Tier.T1, "id", "name", "sourcePath", "targetPath", "redirectTypeId", "siteId", "description")
         .section("matching", "Matching", "tune", Tier.T2, "matchType", "priority", "preserveQueryParams", "isActive", "expiryDate")
         .section("usage", "Usage", "query_stats", Tier.T2, "hitCount", "lastHitDate")
         .build(),
      CmsTableDefinition.builder(REDIRECT_TYPE, CmsRedirectType.class, CmsFeature.CORE, "Redirect Type", "alt_route", Kind.REFERENCE)
         .section("redirectType", "Redirect Type", "alt_route", Tier.T1, "id", "name", "code", "httpStatusCode", "isActive", "sortOrder", "description")
         .unique("code")
         .build(),
      CmsTableDefinition.builder(PAGE, CmsPage.class, CmsFeature.CORE, "Page", "description", Kind.MAIN)
         .recordLabel("title")
         .section("page", "Page", "description", Tier.T1, "id", "title", "name", "slug", "siteId", "pageTypeId", "template", "isPublished", "publishDate")
         .section("content", "Content", "notes", Tier.T2, "content")
         .section("structure", "Structure", "account_tree", Tier.T2, "parentPageId", "sortOrder")
         .section("seo", "SEO", "travel_explore", Tier.T2, "metaDescription", "metaKeywords", "ogImage")
         .child(PAGE_SECTION, "pageId", "Sections", "sections", "sortOrder")
         .child(PAGE, "parentPageId", "Child Pages", null, "sortOrder")
         .unique("slug", "siteId").unique("slug", "parentPageId")
         .text("content")
         .build(),
      CmsTableDefinition.builder(PAGE_TYPE, CmsPageType.class, CmsFeature.CORE, "Page Type", "layers", Kind.REFERENCE)
         .section("pageType", "Page Type", "layers", Tier.T1, "id", "name", "code", "isActive", "sortOrder", "description")
         .unique("name").unique("code")
         .build(),
      CmsTableDefinition.builder(PAGE_SECTION, CmsPageSection.class, CmsFeature.CORE, "Page Section", "view_agenda", Kind.CHILD)
         .section("pageSection", "Page Section", "view_agenda", Tier.T1, "id", "name", "pageId", "sectionTypeId", "sortOrder", "cssClassName")
         .section("content", "Content", "notes", Tier.T2, "content")
         .text("content")
         .build(),
      CmsTableDefinition.builder(PAGE_SECTION_TYPE, CmsPageSectionType.class, CmsFeature.CORE, "Page Section Type", "category", Kind.REFERENCE)
         .section("pageSectionType", "Page Section Type", "category", Tier.T1, "id", "name", "code", "isActive", "sortOrder", "description")
         .unique("code").unique("name")
         .build(),
      CmsTableDefinition.builder(SNIPPET, CmsSnippet.class, CmsFeature.CORE, "Snippet", "code", Kind.MAIN)
         .section("snippet", "Snippet", "code", Tier.T1, "id", "name", "shortName", "siteId", "isActive", "sortOrder", "cssClassName")
         .section("content", "Content", "notes", Tier.T2, "content")
         .unique("shortName", "siteId")
         .text("content")
         .build(),
      CmsTableDefinition.builder(MENU, CmsMenu.class, CmsFeature.CORE, "Menu", "menu", Kind.MAIN)
         .section("menu", "Menu", "menu", Tier.T1, "id", "name", "slug", "menuType", "siteId", "isActive", "description")
         .child(MENU_ITEM, "menuId", "Items", "items", "displayOrder")
         .unique("slug", "siteId")
         .build(),
      CmsTableDefinition.builder(MENU_ITEM, CmsMenuItem.class, CmsFeature.CORE, "Menu Item", "link", Kind.CHILD)
         .section("menuItem", "Menu Item", "link", Tier.T1, "id", "name", "slug", "menuId", "parentId", "itemType", "displayOrder", "isActive")
         .section("target", "Link", "open_in_new", Tier.T2, "linkUrl", "routePath", "target")
         .section("display", "Display", "palette", Tier.T2, "icon", "cssClasses", "description")
         .child(MENU_ITEM, "parentId", "Child Items", null, "displayOrder")
         .build(),
      CmsTableDefinition.builder(MEDIA_TYPE, CmsMediaType.class, CmsFeature.MEDIA, "Media Type", "perm_media", Kind.REFERENCE)
         .section("mediaType", "Media Type", "perm_media", Tier.T1, "id", "name", "code", "description", "isActive", "sortOrder")
         .section("uploadRules", "Upload Rules", "rule", Tier.T2, "allowedMimeTypes", "allowedExtensions", "maxFileSizeMb")
         .section("renditions", "Renditions", "photo_size_select_large", Tier.T2, "thumbnailEnabled", "thumbnailWidth", "thumbnailFormat", "thumbnailQuality", "galleryEnabled", "galleryWidth", "galleryFormat", "galleryQuality", "slideshowEnabled", "slideshowWidth", "slideshowFormat", "slideshowQuality")
         .section("privacy", "Privacy and Required Fields", "privacy_tip", Tier.T2, "stripMetadata", "requireAltText", "requireCaption", "defaultCredit", "defaultLicense")
         .section("cacheStorage", "Cache and Storage", "cached", Tier.T2, "cacheClass", "storagePrefix")
         .child(MEDIA, "mediaTypeId", "Media", null, "name")
         .unique("code")
         .help("allowedMimeTypes", "Comma-separated, e.g. image/jpeg, image/png or image/*. Blank allows any type.")
         .help("allowedExtensions", "Comma-separated, without dots, e.g. jpg, png. Blank allows any extension.")
         .help("maxFileSizeMb", "Largest accepted upload, in megabytes. Blank sets no limit of its own.")
         .help("thumbnailWidth", "Maximum width in pixels. Blank keeps the built-in width.")
         .help("galleryWidth", "Maximum width in pixels. Blank keeps the built-in width.")
         .help("slideshowWidth", "Maximum width in pixels. Blank keeps the built-in width.")
         .help("thumbnailQuality", "JPEG or WebP quality from 1 to 100. Blank means 85.")
         .help("galleryQuality", "JPEG or WebP quality from 1 to 100. Blank means 85.")
         .help("slideshowQuality", "JPEG or WebP quality from 1 to 100. Blank means 85.")
         .help("stripMetadata", "Removes EXIF, GPS, XMP and IPTC data from uploaded images; orientation is applied to the pixels first.")
         .help("cacheClass", "How long browsers and CDNs may keep files of this type.")
         .help("storagePrefix", "The storage folder for new uploads, e.g. media.")
         .build(),
      CmsTableDefinition.builder(MEDIA, CmsMedia.class, CmsFeature.MEDIA, "Media", "perm_media", Kind.MAIN)
         .section("media", "Media", "perm_media", Tier.T1, "id", "name", "publicUrl", "slug", "description", "mediaTypeId", "siteId", "isActive")
         .section("textAndCredit", "Text and Credit", "subtitles", Tier.T2, "altText", "caption", "credit", "license")
         .section("renditions", "Renditions", "photo_size_select_large", Tier.T2, "thumbnailUrl", "galleryUrl", "slideshowUrl")
         .section("file", "File", "insert_drive_file", Tier.T2, "fileName", "fileExtension", "mimeType", "fileSize", "width", "height", "duration", "checksum", "storageKey")
         .filePreview("publicUrl", "thumbnailUrl", "fileName", "altText", "caption")
         .build(),
      CmsTableDefinition.builder(BLOG_TYPE, CmsBlogType.class, CmsFeature.BLOG, "Blog Type", "rss_feed", Kind.REFERENCE)
         .section("blogType", "Blog Type", "rss_feed", Tier.T1, "id", "name", "code", "isActive", "sortOrder", "description")
         .unique("name").unique("code")
         .build(),
      CmsTableDefinition.builder(BLOG, CmsBlog.class, CmsFeature.BLOG, "Blog", "article_person", Kind.MAIN)
         .recordLabel("name")
         .section("blog", "Blog", "article_person", Tier.T1, "id", "name", "shortName", "slug", "blogTypeId", "siteId", "description")
         .section("seo", "SEO", "travel_explore", Tier.T2, "metaTitle", "metaDescription", "metaKeywords")
         .child(BLOG_POST, "blogId", "Posts", null, "title")
         .child(BLOG_TAG, "blogId", "Tags", "tags", "name")
         .unique("name").unique("slug", "siteId").unique("shortName")
         .build(),
      CmsTableDefinition.builder(AUTHOR, CmsAuthor.class, CmsFeature.BLOG, "Author", "person", Kind.MAIN)
         .section("author", "Author", "person", Tier.T1, "id", "name", "shortName", "slug", "isActive", "description")
         .section("links", "Links", "link", Tier.T2, "website", "email", "socialLinks")
         .section("profile", "Profile", "account_circle", Tier.T2, "displayOrder", "profileMediaId", "profileImageUrl")
         .child(BLOG_POST, "authorId", "Posts", null, "title")
         .unique("name").unique("slug")
         .text("socialLinks")
         .imagePreview("profileImageUrl", "name", null)
         .build(),
      CmsTableDefinition.builder(BLOG_TAG, CmsBlogTag.class, CmsFeature.BLOG, "Blog Tag", "local_offer", Kind.CHILD)
         .section("tag", "Tag", "local_offer", Tier.T1, "id", "name", "slug", "blogId", "description")
         .child(BLOG_POST_TAG_INT, "blogTagId", "Posts", null, "id")
         .unique("name", "blogId").unique("slug", "blogId")
         .build(),
      CmsTableDefinition.builder(BLOG_POST, CmsBlogPost.class, CmsFeature.BLOG, "Blog Post", "article", Kind.MAIN)
         .recordLabel("title")
         .section("blogPost", "Blog Post", "article", Tier.T1, "id", "title", "name", "shortName", "slug", "blogId", "authorId", "isPublished", "publishDate")
         .section("content", "Content", "notes", Tier.T2, "content", "excerpt", "description", "readTime")
         .section("featured", "Featured Image", "image", Tier.T2, "featuredMediaId", "featuredImage", "isFeatured")
         .section("seo", "SEO", "travel_explore", Tier.T2, "metaTitle", "metaDescription", "metaKeywords")
         .section("usage", "Usage", "query_stats", Tier.T2, "viewCount")
         .child(BLOG_POST_TAG_INT, "blogPostId", "Tags", "tags", "id")
         .child(BLOG_POST_MEDIA, "blogPostId", "Media", "media", "sortOrder")
         .child(BLOG_POST_VERSION, "blogPostId", "Related Versions", null, "name")
         .unique("name", "blogId").unique("shortName", "blogId").unique("slug", "blogId")
         .text("content", "excerpt")
         .imagePreview("featuredImage", "title", null)
         .build(),
      CmsTableDefinition.builder(BLOG_POST_TAG_INT, CmsBlogPostTag.class, CmsFeature.BLOG, "Blog Post Tag", "label", Kind.CHILD)
         .recordLabel("id")
         .section("blogPostTag", "Blog Post Tag", "label", Tier.T1, "id", "blogPostId", "blogTagId")
         .unique("blogPostId", "blogTagId")
         .build(),
      CmsTableDefinition.builder(BLOG_POST_MEDIA, CmsBlogPostMedia.class, CmsFeature.BLOG, "Blog Post Media", "photo_library", Kind.CHILD)
         .recordLabel("url")
         .section("blogPostMedia", "Blog Post Media", "photo_library", Tier.T1, "id", "blogPostId", "mediaId", "sortOrder", "url", "thumbnailUrl")
         .section("text", "Text", "subtitles", Tier.T2, "altText", "caption")
         .section("size", "Size", "aspect_ratio", Tier.T2, "width", "height")
         .unique("blogPostId", "mediaId")
         .imagePreview("url", "altText", "caption")
         .build(),
      CmsTableDefinition.builder(BLOG_POST_VERSION, CmsBlogPostVersion.class, CmsFeature.BLOG, "Related Version", "content_copy", Kind.CHILD)
         .section("version", "Version", "content_copy", Tier.T1, "id", "name", "variantKey", "channel", "status", "blogPostId", "projectId", "projectUpdateId")
         .section("content", "Content", "notes", Tier.T2, "title", "contentFormat", "content")
         .section("publication", "External Publication", "public", Tier.T2, "publishedUrl", "publishedDate")
         .section("source", "Source", "history", Tier.T2, "sourceDigest", "sourceCommit")
         .unique("blogPostId", "variantKey").unique("projectId", "variantKey").unique("projectUpdateId", "variantKey")
         .text("content")
         .build(),
      CmsTableDefinition.builder(PROJECT_CATEGORY, CmsProjectCategory.class, CmsFeature.PROJECTS, "Project Category", "category", Kind.MAIN)
         .recordLabel("title")
         .section("projectCategory", "Project Category", "category", Tier.T1, "id", "title", "name", "slug", "siteId", "section", "sortOrder", "isPublished", "description")
         .section("featured", "Featured Image", "image", Tier.T2, "featuredMediaId", "featuredImage")
         .child(PROJECT, "categoryId", "Projects", null, "sortOrder")
         .unique("slug", "siteId")
         .imagePreview("featuredImage", "title", null)
         .help("section", "A grouping code the site chooses for its categories, for example a site area. Optional.")
         .build(),
      CmsTableDefinition.builder(PROJECT, CmsProject.class, CmsFeature.PROJECTS, "Project", "code", Kind.MAIN)
         .recordLabel("title")
         .section("project", "Project", "code", Tier.T1, "id", "title", "name", "shortName", "slug", "siteId", "categoryId", "projectStatus", "isPublished", "publishDate", "isFeatured", "sortOrder")
         .section("content", "Content", "notes", Tier.T2, "description", "content")
         .section("links", "Links", "link", Tier.T2, "githubUrl", "liveUrl")
         .section("featured", "Featured Image", "image", Tier.T2, "featuredMediaId", "featuredImage", "imageAlt", "imageCaption", "imageFocalX", "imageFocalY")
         .section("projectDates", "Project Dates", "schedule", Tier.T2, "startDate", "endDate")
         .child(PROJECT_UPDATE, "projectId", "Updates", "updates", "updateDate")
         .child(PHOTO_ALBUM, "projectId", "Photo Albums", null, "sortOrder")
         .child(BLOG_POST_VERSION, "projectId", "Related Versions", null, "name")
         .unique("slug", "siteId")
         .text("description", "content")
         .imagePreview("featuredImage", "imageAlt", "imageCaption")
         .build(),
      CmsTableDefinition.builder(PROJECT_UPDATE, CmsProjectUpdate.class, CmsFeature.PROJECTS, "Project Update", "history", Kind.CHILD)
         .recordLabel("title")
         .section("projectUpdate", "Project Update", "history", Tier.T1, "id", "title", "slug", "projectId", "updateDate", "isPublished", "publishDate", "sortOrder")
         .section("content", "Content", "notes", Tier.T2, "excerpt", "content")
         .section("featured", "Featured Image", "image", Tier.T2, "featuredMediaId", "featuredImage")
         .child(PHOTO_ALBUM, "projectUpdateId", "Photo Albums", null, "sortOrder")
         .child(BLOG_POST_VERSION, "projectUpdateId", "Related Versions", null, "name")
         .unique("slug", "projectId")
         .text("content")
         .imagePreview("featuredImage", "title", null)
         .build(),
      CmsTableDefinition.builder(PHOTO_ALBUM_FOLDER, CmsPhotoAlbumFolder.class, CmsFeature.PHOTOS, "Album Folder", "folder", Kind.MAIN)
         .section("folder", "Album Folder", "folder", Tier.T1, "id", "name", "slug", "siteId", "parentId", "isPublished", "sortOrder")
         .section("content", "Content", "notes", Tier.T2, "description", "folderImageUrl")
         .section("seo", "SEO", "travel_explore", Tier.T2, "metaTitle", "metaDescription")
         .child(PHOTO_ALBUM_FOLDER, "parentId", "Sub-Folders", null, "sortOrder")
         .child(PHOTO_ALBUM, "photoAlbumFolderId", "Albums", null, "sortOrder")
         .unique("slug", "siteId")
         .imagePreview("folderImageUrl", "name", null)
         .build(),
      CmsTableDefinition.builder(PHOTO_ALBUM, CmsPhotoAlbum.class, CmsFeature.PHOTOS, "Photo Album", "photo_library", Kind.MAIN)
         .section("album", "Photo Album", "photo_library", Tier.T1, "id", "name", "shortName", "slug", "siteId", "photoAlbumFolderId", "projectId", "projectUpdateId", "isPublished", "publishDate", "sortOrder")
         .section("content", "Content", "notes", Tier.T2, "title", "description", "coverPhotoId", "coverImageUrl")
         .section("location", "Location", "place", Tier.T2, "location", "locationLatitude", "locationLongitude")
         .section("shoot", "Shoot Details", "camera", Tier.T2, "albumDate", "albumEndDate", "primaryCamera", "primaryLens", "weather")
         .section("seo", "SEO", "travel_explore", Tier.T2, "metaTitle", "metaDescription")
         .child(PHOTO, "photoAlbumId", "Photos", "photos", "sortOrder")
         .unique("slug", "siteId").unique("shortName", "siteId")
         .imagePreview("coverImageUrl", "title", null)
         .build(),
      CmsTableDefinition.builder(PHOTO, CmsPhoto.class, CmsFeature.PHOTOS, "Photo", "photo_camera", Kind.CHILD)
         .recordLabel("title")
         .section("photo", "Photo", "photo_camera", Tier.T1, "id", "title", "slug", "photoAlbumId", "mediaId", "caption", "isPublished", "publishDate", "sortOrder")
         .section("content", "Content", "notes", Tier.T2, "description", "score", "isFavorite", "isAlbumCover")
         .section("renditions", "Renditions", "photo_size_select_large", Tier.T2, "originalUrl", "galleryUrl", "slideshowUrl", "thumbnailUrl")
         .section("file", "File", "insert_drive_file", Tier.T2, "originalFilename", "storageKey", "mimeType", "fileSize", "width", "height")
         .section("exif", "Camera Data", "camera", Tier.T2, "exifDateTaken", "exifCameraMake", "exifCameraModel", "exifLensModel", "exifFocalLength", "exifAperture", "exifShutterSpeed", "exifIso", "exifWhiteBalance", "exifFlash", "exifGpsLatitude", "exifGpsLongitude")
         .child(PHOTO_TAG_INT, "photoId", "Tags", "tags", "id")
         .unique("slug", "photoAlbumId")
         .filePreview("originalUrl", "thumbnailUrl", "originalFilename", "title", "caption")
         .build(),
      CmsTableDefinition.builder(PHOTO_TAG, CmsPhotoTag.class, CmsFeature.PHOTOS, "Photo Tag", "label", Kind.MAIN)
         .section("tag", "Tag", "label", Tier.T1, "id", "name", "slug", "description")
         .child(PHOTO_TAG_INT, "photoTagId", "Photos", null, "id")
         .unique("slug").unique("name")
         .build(),
      CmsTableDefinition.builder(PHOTO_TAG_INT, CmsPhotoTagLink.class, CmsFeature.PHOTOS, "Photo Tag Link", "label", Kind.CHILD)
         .recordLabel("id")
         .section("photoTag", "Photo Tag", "label", Tier.T1, "id", "photoId", "photoTagId")
         .unique("photoId", "photoTagId")
         .build());

   /** Value lists by logical possible-value source name (each gets the table prefix when built). */
   private static final Map<String, PossibleValueEnum<String>[]> VALUE_LISTS = Map.of(
      CmsMediaRenditionFormat.NAME, CmsMediaRenditionFormat.values(),
      CmsMediaCacheClass.NAME, CmsMediaCacheClass.values(),
      CmsContentChannel.NAME, CmsContentChannel.values(),
      CmsContentFormat.NAME, CmsContentFormat.values(),
      CmsContentVersionStatus.NAME, CmsContentVersionStatus.values(),
      CmsProjectStatus.NAME, CmsProjectStatus.values());



   /*******************************************************************************
    ** Not instantiable.
    *******************************************************************************/
   private CmsTables()
   {
   }



   /*******************************************************************************
    ** Every table definition, in a stable order.
    *******************************************************************************/
   public static List<CmsTableDefinition> definitions()
   {
      return (DEFINITIONS);
   }



   /*******************************************************************************
    ** The definitions of the features a config turns on.
    *******************************************************************************/
   public static List<CmsTableDefinition> definitions(CmsQBitConfig config)
   {
      return (DEFINITIONS.stream().filter(d -> config.hasFeature(d.feature())).toList());
   }



   /*******************************************************************************
    ** One definition by logical name.
    *******************************************************************************/
   public static Optional<CmsTableDefinition> definition(String logicalName)
   {
      return (DEFINITIONS.stream().filter(d -> d.logicalName().equals(logicalName)).findFirst());
   }



   /*******************************************************************************
    ** The values of a value list (a possible-value source that is a fixed list,
    ** such as the status of a project) by its logical name.
    *******************************************************************************/
   public static Optional<PossibleValueEnum<String>[]> valueList(String logicalName)
   {
      return (Optional.ofNullable(VALUE_LISTS.get(logicalName)));
   }



   /*******************************************************************************
    ** The logical names of the value lists, in a stable order.
    *******************************************************************************/
   public static List<String> valueListNames()
   {
      return (VALUE_LISTS.keySet().stream().sorted().toList());
   }
}
