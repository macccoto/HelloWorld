// プロジェクト名の設定
rootProject.name = "HelloWorld"

// プラグインのダウンロード元を指定
pluginManagement {
    repositories {
        google()          // Android 関連のプラグイン
        mavenCentral()    // 汎用ライブラリ
        gradlePluginPortal() // Gradle 公式プラグイン
    }
}

// 依存ライブラリのダウンロード元を指定
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// ビルドするモジュール（サブプロジェクト）を登録
include(":app")
