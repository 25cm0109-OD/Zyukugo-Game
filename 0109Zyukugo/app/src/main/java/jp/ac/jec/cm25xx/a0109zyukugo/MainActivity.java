package jp.ac.jec.cm25xx.a0109zyukugo;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements TextureView.SurfaceTextureListener {

    private MediaPlayer mediaPlayer;
    private TextureView textureView;
    private String[] mondai;
    private int nowNo = 0;
    private String answer = "";
    private int problem_number = 5;
    private int correct_answer_rate = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        textureView = findViewById(R.id.background);
        textureView.setSurfaceTextureListener(this);




        //問題の登録
        mondai = new String[7];
        mondai[0] = "会計計算総計計量"; // かいけい けいさん そうけい けいりょう
        mondai[1] = "会釈釈明解釈釈然"; // えしゃく しゃくめい かいしゃく しゃくぜん
        mondai[2] = "地峡峡谷山峡峡湾"; // ちきょう きょうこく さんきょう きょうわん
        mondai[3] = "変装装束外装装着"; // へんそう しょうぞく がいそう そうちゃく
        mondai[4] = "徴募募兵公募募金"; // ちょうぼ ぼへい こうぼ ぼきん
        mondai[5] = "七八八日尺八八九"; // しちはち ようか しゃくはち はっく
        mondai[6] = "義理理解整理理科"; // ぎり りかい せいり りか
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Spinner spNumber= findViewById(R.id.spinner);

        Button btnreset = findViewById(R.id.btnreset);
                btnreset.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        nowNo = 0;
                        correct_answer_rate = 0;
                        btnreset.setVisibility(View.GONE);
                        EditText edt = findViewById(R.id.Ans);
                        String enter = edt.getText().toString();
                        edt.setText("");
                        TextView txtUp = findViewById(R.id.txtUp);
                        txtUp.setText("");
                        TextView txtDown = findViewById(R.id.txtDown);
                        txtDown.setText("");
                        TextView txtLeft = findViewById(R.id.txtLeft);
                        txtLeft.setText("");
                        TextView txtRight = findViewById(R.id.txtRight);
                        txtRight.setText("");
                    }

                });

            btnConfirm.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v){
                    String strspNumber = spNumber.getSelectedItem().toString();
                    problem_number = Integer.parseInt(strspNumber);


                    AutonCheckAction();

                    //onCheckAction();
                }

            });
            Button btnGive_Up = findViewById(R.id.btnGive_Up);
            btnGive_Up.setOnClickListener(new View.OnClickListener() {
                  @Override
                  public void onClick(View v) {
                      Toast.makeText(MainActivity.this, "終了します", Toast.LENGTH_SHORT).show();
                      finish();

                  }
            });





        btnreset.setVisibility(View.GONE);
        spNumber.setSelection(3);





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }//ViewEnd

    //NOT自動生成
    public void onCheckAction(){
        boolean check = true;


        EditText edt = findViewById(R.id.Ans);
        String enter = edt.getText().toString();
        //ゲーム終了
        if (nowNo == problem_number){
            Toast.makeText(this, "お疲れ様でした", Toast.LENGTH_SHORT).show();
            if (correct_answer_rate * 100 / problem_number <= 20) {
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　漢字の勉強をやり直そう！", Toast.LENGTH_SHORT).show();
            }else if(correct_answer_rate * 100 / problem_number <= 70){
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　まぁまぁだね", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　すごい！漢字博士か？！", Toast.LENGTH_SHORT).show();
            }
                check = false;



        }else if (enter.equals("")) {
            Toast.makeText(this, "回答を入力してください", Toast.LENGTH_SHORT).show();
            check = false;
        }else if (answer.equals(enter.substring(1,0))){
            Toast.makeText(this, "正解", Toast.LENGTH_SHORT).show();
            correct_answer_rate++;

        }else{
            Toast.makeText(this, "不正解", Toast.LENGTH_SHORT).show();
        }
        if (check){
            TextView txtUp = findViewById(R.id.txtUp);
            txtUp.setText(mondai[nowNo].substring(0,1));
            TextView txtDown = findViewById(R.id.txtDown);
            txtDown.setText(mondai[nowNo].substring(3,4));
            TextView txtLeft = findViewById(R.id.txtLeft);
            txtLeft.setText(mondai[nowNo].substring(4,5));
            TextView txtRight = findViewById(R.id.txtRight);
            txtRight.setText(mondai[nowNo].substring(7,8));
            answer = mondai[nowNo].substring(1,2);
            edt.setText("");
            nowNo++;
        }

    }

    //自動生成
    public void AutonCheckAction() {
        boolean check = true;
        String mondaiUp = "";
        String mondaiDown = "";
        String mondaiRight = "";
        String mondaiLeft = "";
        String basemondaiUp = "";
        String basemondaiDown = "";
        String basemondaiRight = "";
        String basemondaiLeft = "";
        int UpmondaiNo = 0;
        int DownmondaiNo = 0;
        int RightmondaiNO = 0;
        int LeftmondaiNO = 0;



        EditText edt = findViewById(R.id.Ans);
        String enter = edt.getText().toString();

        if (nowNo == 0){
            Toast.makeText(this, "スタート", Toast.LENGTH_SHORT).show();
            check = true;

        } else if (enter.equals("")) {
            Toast.makeText(this, "回答を入力してください", Toast.LENGTH_SHORT).show();
            check = false;
        } else if (answer.equals(enter)){
            Toast.makeText(this, "正解", Toast.LENGTH_SHORT).show();
            correct_answer_rate++;

        }else {
            Toast.makeText(this, "不正解 答え:" + answer, Toast.LENGTH_SHORT).show();
        }

        if (nowNo == problem_number){
            Toast.makeText(this, "お疲れ様でした", Toast.LENGTH_SHORT).show();
            if (correct_answer_rate * 100 / problem_number <= 20) {
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　漢字の勉強をやり直そう！", Toast.LENGTH_SHORT).show();
            }else if(correct_answer_rate * 100 / problem_number <= 70){
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　まぁまぁだね", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(this, problem_number + "問中" + correct_answer_rate + "問正解!　すごい！漢字博士か？！", Toast.LENGTH_SHORT).show();
            }
            check = false;
            Button btnreset = findViewById(R.id.btnreset);
            btnreset.setVisibility(View.VISIBLE);


        }


        CharacterArray Ca = new CharacterArray();
        Random rd = new Random();
        int anserNo = rd.nextInt(Ca.ansjukugo.length);
        //まずは答えを決める

        answer = Ca.ansjukugo[anserNo];
        //その熟語の２文字目を答えにする

        //無限ループ回避カウンター
        int errercount = 0;
        final int MAX_COUNT = 2000;


        //上の問題を生成
        do{
            UpmondaiNo = rd.nextInt(10);
            basemondaiUp = Ca.jukugo[anserNo][UpmondaiNo];

                mondaiUp = basemondaiUp.substring(1, 2);


                errercount++;
                if(errercount == MAX_COUNT){
                    Toast.makeText(this, "問題" + (anserNo + 1) + "(↑)で生成に失敗しました", Toast.LENGTH_SHORT).show();

                    break;
                }



        } while (!answer.equals(mondaiUp));
        errercount = 0;

        //左
        do{
            LeftmondaiNO = rd.nextInt(10);
            basemondaiLeft = Ca.jukugo[anserNo][LeftmondaiNO];

            if(UpmondaiNo == LeftmondaiNO){
                continue;

            }else {
                mondaiLeft = basemondaiLeft.substring(1, 2);
            }

            errercount++;
            if(errercount == MAX_COUNT){
                Toast.makeText(this, "問題" + (anserNo + 1)+ "(←)で生成に失敗しました", Toast.LENGTH_SHORT).show();
                break;

            }

        } while (!answer.equals(mondaiLeft));
        errercount = 0;
        //下
        do{
            DownmondaiNo = rd.nextInt(10);
            basemondaiDown = Ca.jukugo[anserNo][DownmondaiNo];

            mondaiDown = basemondaiDown.substring(0, 1);

            errercount++;
            if(errercount == MAX_COUNT){
                Toast.makeText(this, "問題" + (anserNo + 1) + "(↓)で生成に失敗しました", Toast.LENGTH_SHORT).show();
                break;
            }

        } while (!answer.equals(mondaiDown));
        errercount = 0;
        //右
        do{
            RightmondaiNO = rd.nextInt(10);
            basemondaiRight = Ca.jukugo[anserNo][RightmondaiNO];
            if(DownmondaiNo == RightmondaiNO){
                continue;
            }
            else {
                mondaiRight = basemondaiRight.substring(0, 1);
            }

            errercount++;
            if(errercount == MAX_COUNT){
                Toast.makeText(this, "問題" + (anserNo + 1) + "(→)で生成に失敗しました", Toast.LENGTH_SHORT).show();
                break;
            }


        } while (!answer.equals(mondaiRight));

        //生成処理ここまで



        if(check) {
            TextView txtUp = findViewById(R.id.txtUp);
            txtUp.setText(basemondaiUp.substring(0, 1));
            TextView txtDown = findViewById(R.id.txtDown);
            txtDown.setText(basemondaiDown.substring(1, 2));
            TextView txtLeft = findViewById(R.id.txtLeft);
            txtLeft.setText(basemondaiLeft.substring(0, 1));
            TextView txtRight = findViewById(R.id.txtRight);
            txtRight.setText(basemondaiRight.substring(1, 2));
            edt.setText("");
            nowNo++;
        }

    }


    //背景を設定する
    @Override
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surface, int width, int height) {
        Surface s = new Surface(surface);

        mediaPlayer = MediaPlayer.create(this, R.raw.background);
        mediaPlayer.setSurface(s);
        mediaPlayer.setLooping(true);

        mediaPlayer.setOnPreparedListener(mp -> {
            adjustAspectRatio(mp.getVideoWidth(), mp.getVideoHeight());
            mediaPlayer.start();
        });
    }

    private void adjustAspectRatio(int videoWidth, int videoHeight) {

        int viewWidth = textureView.getWidth();
        int viewHeight = textureView.getHeight();

        float videoRatio = (float) videoWidth / videoHeight;
        float viewRatio = (float) viewWidth / viewHeight;

        float scaleX = 1f, scaleY = 1f;

        if (videoRatio > viewRatio) {
            // 動画が横長 → 高さ合わせて横を拡大（centerCrop）
            scaleX = videoRatio / viewRatio;
        } else {
            // 動画が縦長 → 幅合わせて縦を拡大（centerCrop）
            scaleY = viewRatio / videoRatio;
        }

        Matrix matrix = new Matrix();
        matrix.setScale(scaleX, scaleY, viewWidth / 2f, viewHeight / 2f);
        textureView.setTransform(matrix);
    }

    @Override public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surface) { return false; }
    @Override public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surface, int w, int h) {}
    @Override public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surface) {}













}