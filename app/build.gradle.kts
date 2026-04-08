// app モジュールのビルド設定

plugins {
    id("com.android.application") // Android アプリとしてビルドする
    id("org.jetbrains.kotlin.android") // Kotlin を使う
}

android {
    namespace = "com.example.helloworld" // アプリの識別名（パッケージ名）
    compileSdk = 34 // ビルド時に使う Android SDK バージョン

    defaultConfig {
        applicationId = "com.example.helloworld" // Google Play などでの一意ID
        minSdk = 24        // 動作する最低 Android バージョン（Android 7.0）
        targetSdk = 34     // 動作ターゲット SDK バージョン
        versionCode = 1    // 内部バージョン番号（更新のたびに増やす）
        versionName = "1.0" // ユーザーに見せるバージョン文字列
    }

    buildTypes {
        release {
            // リリースビルドの設定（今回はデバッグビルドのみ使用）
            isMinifyEnabled = false
        }
    }

    // Java 17 を使うための設定
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Android の基本 UI コンポーネントを使うためのライブラリ（必要最小限）
    implementation("androidx.appcompat:appcompat:1.6.1")
}
