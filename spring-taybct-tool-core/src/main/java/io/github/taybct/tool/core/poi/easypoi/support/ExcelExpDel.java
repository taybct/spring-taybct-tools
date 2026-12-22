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

import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import com.alibaba.fastjson2.JSONObject;
import io.github.taybct.tool.core.mybatis.support.SqlPageParams;

import java.util.List;
import java.util.Map;

/**
 * Excel 导出处理类
 */
public interface ExcelExpDel {

    /**
     * 自定义导出的模板
     *
     * @param entities 方便导出一些图片这样的
     */
    default void customExpEntity(List<ExcelExportEntity> entities) {
    }

    /**
     * 获取数据行
     *
     * @param fields        需要查询的字段
     * @param params        查询条件
     * @param sqlPageParams 分页参数
     * @return 获取数据行
     */
    List<Map<String, Object>> getList(List<String> fields, JSONObject params, SqlPageParams sqlPageParams);
}
