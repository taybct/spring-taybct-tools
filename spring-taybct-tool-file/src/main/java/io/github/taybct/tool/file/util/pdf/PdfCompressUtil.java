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

import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

/**
 *
 * <pre>
 *  PDF 压缩工具
 * </pre>
 *
 * @author XiJieYin
 * @since 2026/8/10 17:34
 */
@Slf4j
public class PdfCompressUtil {

    /**
     * 压缩 pdf 文件
     * @param files 文件
     * @param options 参数
     * @return 压缩后的文件
     * @throws IOException 异常
     */
    public static byte[] compressPdf(MultipartFile files, CompressionOptions options) throws IOException {
        return compressPdf(files.getBytes(), options);
    }

    /**
     * 压缩 pdf 文件
     * @param bytes 字节码
     * @param options 参数
     * @return 压缩后的文件
     * @throws IOException 异常
     */
    public static byte[] compressPdf(byte[] bytes, CompressionOptions options) throws IOException {
        if (bytes == null) {
            throw new IllegalArgumentException("PDF bytes must not be null");
        }
        if (options == null) {
            options = CompressionOptions.defaultOptions();
        }
        // 0. 安全限制：输入文件大小上限（防止恶意大文件 OOM）
        if (bytes.length > options.getMaxFileSizeBytes()) {
            throw new IOException("PDF file too large: " + bytes.length + " bytes, limit "
                    + options.getMaxFileSizeBytes() + " bytes");
        }
        try (PDDocument document = Loader.loadPDF(bytes)) {
            // 0b. 安全限制：页数上限
            int pageCount = document.getNumberOfPages();
            if (pageCount > options.getMaxPages()) {
                throw new IOException("PDF page count too large: " + pageCount + ", limit "
                        + options.getMaxPages());
            }
            // 1. 图片压缩
            if (options.isCompressImages()) {
                compressImages(document, options);
            }

            // 2. 保存文档，使用默认压缩参数
            // PDFBox 3.x 默认已启用压缩，无需额外配置
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            // 使用默认压缩
            document.save(outputStream, CompressParameters.DEFAULT_COMPRESSION);
            // 或使用无参构造：document.save(outputStream, new CompressParameters());

            return outputStream.toByteArray();
        }
    }

    /**
     * 压缩文档中的所有图片（JPEG 格式），支持质量控制和缩放
     */
    private static void compressImages(PDDocument document, CompressionOptions options) throws IOException {
        for (PDPage page : document.getPages()) {
            PDResources resources = page.getResources();
            if (resources == null) {
                continue;
            }

            Iterator<COSName> xObjectNames = resources.getXObjectNames().iterator();
            while (xObjectNames.hasNext()) {
                COSName name = xObjectNames.next();
                PDXObject xobject = resources.getXObject(name);
                if (xobject instanceof PDImageXObject) {
                    PDImageXObject image = (PDImageXObject) xobject;
                    BufferedImage bufferedImage = image.getImage();

                    // 是否需要缩放
                    if (options.isResizeImages()) {
                        int width = bufferedImage.getWidth();
                        int height = bufferedImage.getHeight();
                        if (width > options.getMaxImageWidth() || height > options.getMaxImageHeight()) {
                            float scale = Math.min(
                                    (float) options.getMaxImageWidth() / width,
                                    (float) options.getMaxImageHeight() / height
                            );
                            int newWidth = Math.round(width * scale);
                            int newHeight = Math.round(height * scale);
                            java.awt.Image scaled = bufferedImage.getScaledInstance(newWidth, newHeight, java.awt.Image.SCALE_SMOOTH);
                            bufferedImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);
                            bufferedImage.getGraphics().drawImage(scaled, 0, 0, null);
                        }
                    }

                    // 使用 JPEG 编码并设置质量
                    byte[] compressedImageBytes = encodeJpeg(bufferedImage, options.getImageQuality());
                    PDImageXObject compressedImage = PDImageXObject.createFromByteArray(
                            document, compressedImageBytes, "compressed.jpg");
                    resources.put(name, compressedImage);
                }
            }
        }
    }

    /**
     * 将 BufferedImage 编码为 JPEG 字节数组，指定质量 (0.0~1.0)
     */
    private static byte[] encodeJpeg(BufferedImage image, float quality) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName("jpeg");
        if (!writers.hasNext()) {
            throw new IOException("No JPEG writer available");
        }
        ImageWriter writer = writers.next();
        ImageWriteParam param = writer.getDefaultWriteParam();
        param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
        param.setCompressionQuality(quality);
        writer.setOutput(ImageIO.createImageOutputStream(baos));
        writer.write(null, new IIOImage(image, null, null), param);
        writer.dispose();
        return baos.toByteArray();
    }
}