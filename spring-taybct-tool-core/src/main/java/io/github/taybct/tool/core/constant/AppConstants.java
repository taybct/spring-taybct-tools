package io.github.taybct.tool.core.constant;

/**
 * 应用常量
 *
 * @author xijieyin <br> 2022/8/5 18:14
 * @since 1.0.0
 */
public interface AppConstants {
    /**
     * 基础包名
     */
    String BASE_PACKAGES = "io.github.taybct";

    /**
     * 缓存前缀配置项
     */
    String CACHE_PREFIX_CONFIG_KEY = "taybct.cache.prefix";

    /**
     * 缓存前缀配置项
     */
    String CACHE_PREFIX_CONFIG_ENV_KEY = "taybct_cache_prefix";

    /**
     * 开发环境
     */
    String DEV_CODE = "dev";
    /**
     * 生产环境
     */
    String PROD_CODE = "prod";
    /**
     * 测试环境
     */
    String TEST_CODE = "test";
    /**
     * API 默认版本号
     */
    int DEFAULT_API_VERSION = 1;

    /**
     * 匿名用户
     */
    String ANONYMOUS = "anonymous";
}
