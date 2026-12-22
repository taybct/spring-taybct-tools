/*
 * Copyright (c) 2025-2026, taybct (https://github.com/taybct).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.taybct.tool.file.util.pdf;


import lombok.Builder;
import lombok.Data;

/**
 *
 * <pre>
 * 压缩参数
 * </pre>
 *
 * @author XiJieYin
 * @since 2026/8/10 17:43
 */
@Data
@Builder
public class CompressionOptions {

    public static final long DEFAULT_MAX_FILE_SIZE = 50L * 1024 * 1024;  // 50MB
    public static final int DEFAULT_MAX_PAGES = 500;
    // 图片压缩相关
    private boolean compressImages;          // 是否压缩图片
    private float imageQuality;               // JPEG质量 0.0~1.0，默认0.8
    private boolean resizeImages;             // 是否按比例缩小图片（需指定最大尺寸）
    private int maxImageWidth;                // 缩放宽阈值（像素）
    private int maxImageHeight;               // 缩小高阈值

    // 内容流压缩
    private boolean compressContentStreams;   // 是否压缩页面内容流（PDF 1.5+ 支持）

    // 冗余清理
    private boolean removeUnusedObjects;      // 移除未使用的对象
    private boolean removeUnusedStreams;      // 移除未使用的流

    // 字体优化
    private boolean subsetFonts;              // 是否对嵌入字体做子集化（需额外处理）

    // 安全限制（防止恶意 PDF 导致 OOM）
    @Builder.Default
    private long maxFileSizeBytes = DEFAULT_MAX_FILE_SIZE;  // 输入文件上限，默认 50MB
    @Builder.Default
    private int maxPages = DEFAULT_MAX_PAGES;                          // PDF 页数上限，默认 500

    // 默认配置（平衡大小与质量）
    public static CompressionOptions defaultOptions() {
        return CompressionOptions.builder()
                .compressImages(true)
                .imageQuality(0.75f)
                .resizeImages(false)
                .compressContentStreams(true)
                .removeUnusedObjects(true)
                .removeUnusedStreams(true)
                .subsetFonts(false)
                .build();
    }

    // 中等压缩
    public static CompressionOptions mediumCompression() {
        return CompressionOptions.builder()
                .compressImages(true)
                .imageQuality(0.5f)
                .resizeImages(true)
                .maxImageWidth(1200)
                .maxImageHeight(1200)
                .compressContentStreams(true)
                .removeUnusedObjects(true)
                .removeUnusedStreams(true)
                .subsetFonts(true)
                .build();
    }

    // 高压缩
    public static CompressionOptions highCompression() {
        return CompressionOptions.builder()
                .compressImages(true)
                .imageQuality(0.25f)
                .resizeImages(true)
                .maxImageWidth(600)
                .maxImageHeight(600)
                .compressContentStreams(true)
                .removeUnusedObjects(true)
                .removeUnusedStreams(true)
                .subsetFonts(true)
                .build();
    }

    // 无损/高质量（适合打印）
    public static CompressionOptions lossless() {
        return CompressionOptions.builder()
                .compressImages(false)
                .compressContentStreams(true)
                .removeUnusedObjects(true)
                .removeUnusedStreams(true)
                .subsetFonts(false)
                .build();
    }
}
