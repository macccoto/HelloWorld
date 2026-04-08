#!/bin/sh
# Gradle Wrapper 起動スクリプト（Linux / macOS / Git Bash 用）
# ./gradlew assembleDebug のように実行する

# スクリプトのあるディレクトリを起点にする
APP_HOME="$(cd "$(dirname "$0")" && pwd)"

# Java の実行ファイルを探す
if [ -n "$JAVA_HOME" ]; then
    JAVACMD="$JAVA_HOME/bin/java"
else
    JAVACMD="java"
fi

# Gradle Wrapper を Java で起動する
exec "$JAVACMD" \
    -classpath "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" \
    org.gradle.wrapper.GradleWrapperMain \
    "$@"
