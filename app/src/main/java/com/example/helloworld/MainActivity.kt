package com.example.helloworld

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * アプリ起動時に表示される唯一の画面（Activity）
 * activity_main.xml のレイアウトを表示するだけのシンプルな実装
 */
class MainActivity : AppCompatActivity() {

    // アクティビティが作成されたときに呼ばれるメソッド
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // レイアウトファイル（activity_main.xml）を画面に設定する
        setContentView(R.layout.activity_main)
    }
}
