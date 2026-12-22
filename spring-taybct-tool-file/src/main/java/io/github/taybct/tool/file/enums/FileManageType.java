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

package io.github.taybct.tool.file.enums;

import io.github.taybct.tool.file.service.IFileService;
import io.github.taybct.tool.file.service.impl.*;
import lombok.Getter;

import java.io.Serializable;

/**
 * 配置 对象存储类型，以及类型对应的管理实现类，用于方便随时切换对象存储
 *
 * @author xijieyin <br> 2022/8/4 16:21
 * @since 1.0.0
 */
@Getter
public final class FileManageType implements Serializable {
    /**
     * key键
     */
    private final String key;
    /**
     * 应该获取哪个类
     */
    private final Class<? extends IFileService> implClass;
    /**
     * 存本地指定文件夹
     */
    public static final FileManageType LOCAL = new FileManageType("local", FileServiceLocalImpl.class);
    /**
     * 阿里云对象管理
     */
    public static final FileManageType OSS = new FileManageType("oss", FileServiceOSSImpl.class);
    /**
     * FastDFS，目前没有在维护了
     */
    public static final FileManageType FAST_DFS = new FileManageType("fdfs", FileServiceFastDFSImpl.class);
    /**
     * MinIO 对象存储
     */
    public static final FileManageType MIN_IO = new FileManageType("minio", FileServiceMinioImpl.class);
    /**
     * RustFS 对象存储
     */
    public static final FileManageType RUST_FS = new FileManageType("rustfs", FileServiceRustFSImpl.class);

    public FileManageType(String key, Class<? extends IFileService> implClass) {
        this.key = key;
        this.implClass = implClass;
    }

    public FileManageType(String key) {
        this.key = key;
        this.implClass = switch (key) {
            case "local" -> LOCAL.implClass;
            case "oss" -> OSS.implClass;
            case "fdfs" -> FAST_DFS.implClass;
            case "minio" -> MIN_IO.implClass;
            case "rustfs" -> RUST_FS.implClass;
            default -> throw new IllegalStateException("Unexpected value: " + key);
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        FileManageType that = (FileManageType) obj;
        return this.getKey().equals(that.getKey());
    }

    @Override
    public int hashCode() {
        return this.getKey().hashCode();
    }
}
