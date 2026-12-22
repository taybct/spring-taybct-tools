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

package io.github.taybct.tool.core.poi.easypoi.support;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * <pre>
 * 参数
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/10/9 17:34
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "excel 操作参数")
public class ExcelParamsDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 5229459259657346485L;

    /**
     * 表名
     */
    @Schema(description = "表名", defaultValue = "sheet1")
    private String sheetName = "sheet1";
    /**
     * 传入的信息行
     */
    @Schema(description = "传入的信息行")
    private String infoRows;
    /**
     * 是否读取多行数据
     */
    @Schema(description = "是否读取多行数据", defaultValue = "true")
    private Boolean multiRows = true;
    /**
     * 是否合并表头数据
     */
    @Schema(description = "是否合并表头数据", defaultValue = "false")
    private Boolean mergeInfoRows = false;
    /**
     * 标题行
     */
    @Schema(description = "标题行", defaultValue = "0")
    private Integer titleRows = 0;
    /**
     * 头部行
     */
    @Schema(description = "头部行", defaultValue = "1")
    private Integer headerRows = 1;
    /**
     * 模型类型
     */
    @Schema(description = "模型类型")
    private String modelType;
}
