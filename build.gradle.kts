// ルートプロジェクトのビルド設定
// 各モジュール共通のプラグインバージョンをここで宣言する

plugins {
    // Android アプリ用プラグイン（apply false = ルートでは適用しない、子モジュールで使う）
    id("com.android.application") version "8.2.2" apply false
    // Kotlin for Android プラグイン
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
}
