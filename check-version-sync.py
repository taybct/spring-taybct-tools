#!/usr/bin/env python3
"""
校验 Maven (pom.xml) 与 Gradle (gradle.properties) 的版本号是否一致。

用法:
    python3 check-version-sync.py

退出码:
    0 = 两边同名属性版本一致
    1 = 存在不一致或解析失败

说明:
    - Maven 侧读取根 pom.xml 里 <xxx.version>yyy</xxx.version> 形式的属性
    - Gradle 侧读取 gradle.properties 里 taybct-project.xxx.version=yyy 形式的属性
    - 两边各自特有的属性 (如 java.version / io.spring.dependency-management.version)
      通过 ONLY_MAVEN / ONLY_GRADLE 白名单排除，不算不一致
"""

import re
import sys
from pathlib import Path

BASE = Path(__file__).resolve().parent
POM = BASE / "pom.xml"
GRADLE_PROPS = BASE / "gradle.properties"

# 仅在一侧存在的属性，不做一致性校验
ONLY_MAVEN = {"java.version", "project.version"}
ONLY_GRADLE = {
    "version",  # taybct-project.version (项目自身版本，Maven 侧为 ${project.version})
    "io.spring.dependency-management.version",
    "spring-taybct-tools.version",
}
# cloud 仓库特有的属性（tools 侧无）
ONLY_MAVEN |= {"spring-cloud.version", "spring-cloud-alibaba.version",
               "spring-boot.version", "spring-boot-admin.version",
               "dubbo.version", "spring-security-rsa.version",
               "jxls-core.version", "nacos-client.version",
               "sentinel-datasource-nacos.version"}
ONLY_GRADLE |= {"spring-cloud.version", "spring-cloud-alibaba.version",
                "spring-boot.version", "spring-boot-admin.version",
                "dubbo.version", "spring-security-rsa.version",
                "jxls-core.version", "nacos-client.version",
                "sentinel-datasource-nacos.version"}

# cloud 侧 Maven 与 Gradle 属性名不同的映射: Maven名 -> Gradle名
# (例: cloud Maven=spring-security-core.version, Gradle 同名; tools Maven=spring-security-crypto.version)
NAME_ALIAS = {}


def read_maven_versions(path):
    if not path.is_file():
        print(f"[ERROR] 未找到 {path}")
        sys.exit(1)
    text = path.read_text(encoding="utf-8")
    return dict(re.findall(r"<([A-Za-z0-9_.\-]+\.version)>([^<\s]+)</\1>", text))


def read_gradle_versions(path):
    if not path.is_file():
        print(f"[ERROR] 未找到 {path}")
        sys.exit(1)
    result = {}
    for line in path.read_text(encoding="utf-8").splitlines():
        line = line.strip()
        if line.startswith("#") or "=" not in line:
            continue
        key, val = line.split("=", 1)
        if key.startswith("taybct-project.") and key.endswith(".version"):
            result[key[len("taybct-project."):]] = val.strip()
    return result


def main():
    mvn = read_maven_versions(POM)
    gradle = read_gradle_versions(GRADLE_PROPS)
    # 反向别名: gradle名 -> maven名，便于统一比较
    alias_rev = {g: m for m, g in NAME_ALIAS.items()}

    checked = 0
    mismatches = []
    for mvn_name in sorted(set(mvn) - ONLY_MAVEN):
        g_name = NAME_ALIAS.get(mvn_name, mvn_name)
        if g_name not in gradle:
            if mvn_name in ONLY_MAVEN or g_name in ONLY_GRADLE:
                continue
            mismatches.append((mvn_name, mvn[mvn_name], "<缺失>"))
            continue
        checked += 1
        if mvn[mvn_name] != gradle[g_name]:
            mismatches.append((mvn_name, mvn[mvn_name], gradle[g_name]))

    # 检查 Gradle 侧有任何 Maven 中没有的同名属性（排除白名单与别名）
    for g_name in sorted(set(gradle) - ONLY_GRADLE):
        m_name = alias_rev.get(g_name, g_name)
        if m_name in mvn or m_name in ONLY_MAVEN or g_name in ONLY_GRADLE:
            continue
        mismatches.append((g_name, "<缺失>", gradle[g_name]))

    print(f"已比对 {checked} 个同名版本属性")
    if not mismatches:
        print("[OK] Maven 与 Gradle 版本一致")
        return 0

    print(f"[FAIL] 发现 {len(mismatches)} 处不一致:")
    print(f"{'属性':45} {'Maven':20} {'Gradle':20}")
    for name, m, g in mismatches:
        print(f"{name:45} {m:20} {g:20}")
    return 1


if __name__ == "__main__":
    sys.exit(main())
