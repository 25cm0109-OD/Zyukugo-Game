# 熟語ゲーム

上下左右の漢字と熟語になるように、中央の漢字を当てるAndroid向け漢字クイズです。  
問題は登録した熟語データからランダムに生成され、1〜20問の範囲で出題数を選べます。

## 主な機能

- 熟語データを組み合わせた問題の自動生成
- 回答の正誤判定と正解の表示
- 正答率に応じた結果メッセージ
- 出題数の選択と再挑戦
- 動画を使ったループ背景

## 遊び方

1. 出題数を選び「確認」を押してスタートします。
2. 上下左右の漢字と矢印を見て、中央に入る漢字を入力します。
3. 「確認」を押すと正誤が表示され、次の問題へ進みます。

たとえば周囲に「会・画・時・算」が表示された場合、中央に入る「計」を答えることで「会計・計画・時計・計算」が完成します。

## 問題の自動生成

50グループ、各10個の熟語と、グループごとの共通漢字を`CharacterArray`に登録しています。

```java
String[][] jukugo = {
    {"会計","会見","会議","会話","協会","社会","大会","集会","会長","会員"},
    {"学生","学問","学力","学校","大学","中学","留学","学者","学科","文学"},
    // ...
};

String[] ansjukugo = {"会", "学", /* ... */};
```

最初にグループをランダムで選び、その共通漢字を答えに設定します。

```java
CharacterArray Ca = new CharacterArray();
Random rd = new Random();
int anserNo = rd.nextInt(Ca.ansjukugo.length);

answer = Ca.ansjukugo[anserNo];
```

続いて同じグループから熟語を抽選します。上・左は「共通漢字が2文字目」、下・右は「共通漢字が1文字目」の熟語を選ぶことで、中央から見て4方向に熟語が成立します。以下は上方向を生成する部分です。

```java
do {
    UpmondaiNo = rd.nextInt(10);
    basemondaiUp = Ca.jukugo[anserNo][UpmondaiNo];
    mondaiUp = basemondaiUp.substring(1, 2);

    errercount++;
    if (errercount == MAX_COUNT) {
        Toast.makeText(this,
                "問題" + (anserNo + 1) + "(↑)で生成に失敗しました",
                Toast.LENGTH_SHORT).show();
        break;
    }
} while (!answer.equals(mondaiUp));
```

最後に共通漢字以外の1文字を画面へ表示します。「上と左」「下と右」で同じ熟語が選ばれないよう、抽選番号の重複も避けています。

```java
txtUp.setText(basemondaiUp.substring(0, 1));
txtDown.setText(basemondaiDown.substring(1, 2));
txtLeft.setText(basemondaiLeft.substring(0, 1));
txtRight.setText(basemondaiRight.substring(1, 2));
```

## 使用技術

- Java 11
- Android SDK（minSdk 29 / targetSdk 36）
- AndroidX / GridLayout
- TextureView / MediaPlayer

## 実行方法

1. Android Studioで`0109Zyukugo`フォルダを開きます。
2. Gradleの同期後、Android 10以上の端末またはエミュレーターで実行します。

## 制作で工夫した点

問題を固定せず、熟語データと共通漢字の位置から毎回組み立てる仕組みにしました。抽選回数に上限を設け、条件に合う熟語が見つからない場合も処理を抜けられるようにしています。
