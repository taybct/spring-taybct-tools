package io.github.taybct.tool.file.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *
 * <pre>
 * 文件压缩选项
 * </pre>
 *
 * @author XiJieYin
 * @since 2026/8/11 09:56
 */
@AllArgsConstructor
@Getter
public enum FileCompressionOption {
    /**
     * 无压缩
     */
    NONE(1.0f),
    /**
     * 低压缩
     */
    LOW(0.75f),
    /**
     * 中压缩
     */
    MEDIUM(0.5f),
    /**
     * 高压缩
     */
    HIGH(0.25f);

    private final Float ratio;

}
