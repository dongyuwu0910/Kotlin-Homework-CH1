package com.example.lab3

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private enum class Mora(val label: String) {
        SCISSOR("剪刀"), STONE("石頭"), PAPER("布");

        fun beats(other: Mora): Boolean =
            (this == SCISSOR && other == PAPER) ||
            (this == STONE   && other == SCISSOR) ||
            (this == PAPER   && other == STONE)

        companion object {
            fun fromViewId(id: Int): Mora? = when (id) {
                R.id.btnScissor -> SCISSOR
                R.id.btnStone   -> STONE
                R.id.btnPaper   -> PAPER
                else            -> null
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val s = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(s.left, s.top, s.right, s.bottom)
            insets
        }

        // Views
        val edName   = findViewById<EditText>(R.id.edName)
        val tvText   = findViewById<TextView>(R.id.tvText)
        val rg       = findViewById<RadioGroup>(R.id.radioGroup)
        val btnMora  = findViewById<Button>(R.id.btnMora)
        val tvName   = findViewById<TextView>(R.id.tvName)
        val tvWinner = findViewById<TextView>(R.id.tvWinner)
        val tvMy     = findViewById<TextView>(R.id.tvMyMora)
        val tvAi     = findViewById<TextView>(R.id.tvTargetMora)

        btnMora.setOnClickListener {
            val name = edName.text.toString().trim()
            if (name.isEmpty()) {
                tvText.text = "請輸入玩家姓名"
                return@setOnClickListener
            }

            val my = Mora.fromViewId(rg.checkedRadioButtonId)
            if (my == null) {
                tvText.text = "請先選擇出拳"
                return@setOnClickListener
            }

            val ai = Mora.values()[Random.nextInt(Mora.values().size)]

            tvName.text = "名字\n$name"
            tvMy.text   = "我方出拳\n${my.label}"
            tvAi.text   = "電腦出拳\n${ai.label}"

            val (winner, msg) = when {
                my == ai           -> "平手" to "平局，請再試一次！"
                my.beats(ai)       -> name to "恭喜你獲勝了！"
                else               -> "電腦" to "可惜，電腦獲勝了！"
            }
            tvWinner.text = "勝利者\n$winner"
            tvText.text   = msg
        }
    }
}
