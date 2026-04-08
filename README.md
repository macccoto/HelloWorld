# HelloWorld Android アプリ

Kotlin で作成した最小構成の Android Hello World アプリです。

---

## セットアップ手順

### 必要なもの

| ツール | バージョン | 備考 |
|--------|-----------|------|
| Java (JDK) | 17 | Eclipse Temurin 推奨 |
| Android SDK | 34 | Android Studio に付属 |

### 1. Java 17 のインストール

**Windows の場合（winget）:**
```
winget install --id EclipseAdoptium.Temurin.17.JDK
```

**macOS の場合（Homebrew）:**
```
brew install --cask temurin@17
```

### 2. Android SDK のインストール

[Android Studio](https://developer.android.com/studio) をインストールすると Android SDK も一緒に入ります。

インストール後、以下の環境変数を設定してください:

**Windows:**
```
set ANDROID_HOME=C:\Users\<ユーザー名>\AppData\Local\Android\Sdk
```

**macOS / Linux:**
```
export ANDROID_HOME=$HOME/Library/Android/sdk
```

### 3. リポジトリのクローン（または zip ダウンロード）

```
git clone <このリポジトリのURL>
cd HelloWorld
```

---

## ビルド手順

プロジェクトのルートディレクトリで以下のコマンドを実行します:

```bash
./gradlew assembleDebug
```

**Windows コマンドプロンプトの場合:**
```
gradlew.bat assembleDebug
```

- 初回実行時は Gradle（約 150MB）と依存ライブラリが自動でダウンロードされます
- `BUILD SUCCESSFUL` と表示されればビルド成功です

---

## APK の出力場所

ビルドが成功すると、以下のパスにデバッグ用 APK が生成されます:

```
app/build/outputs/apk/debug/app-debug.apk
```

---

## APK を Android スマホへ送ってインストールする手順

### 方法 1: USB ケーブルで転送（ADB を使う）

#### 事前準備

1. Android スマホの **開発者オプション** を有効にする
   - 設定 → デバイス情報 → ビルド番号を **7回タップ**
2. 開発者オプション → **USB デバッグ** をオン

#### インストールコマンド

```bash
# スマホを PC に USB 接続してから実行
adb install app/build/outputs/apk/debug/app-debug.apk
```

`Success` と表示されたらインストール完了です。

### 方法 2: ファイルを直接転送してインストール

1. `app-debug.apk` をスマホにコピーする（メール、Google ドライブ、USB など）
2. スマホのファイルマネージャーで APK ファイルを開く
3. **「不明なアプリのインストール」** を許可する（設定 → セキュリティ）
4. インストールボタンをタップ

---

## プロジェクト構成

```
HelloWorld/
├── app/
│   ├── build.gradle.kts         # アプリモジュールのビルド設定
│   └── src/main/
│       ├── AndroidManifest.xml  # アプリの基本情報
│       ├── java/com/example/helloworld/
│       │   └── MainActivity.kt  # メイン画面
│       └── res/layout/
│           └── activity_main.xml # Hello World 表示レイアウト
├── build.gradle.kts             # ルートビルド設定
├── settings.gradle.kts          # プロジェクト設定
├── gradlew                      # ビルドスクリプト（Linux/Mac/Git Bash）
└── gradlew.bat                  # ビルドスクリプト（Windows）
```
