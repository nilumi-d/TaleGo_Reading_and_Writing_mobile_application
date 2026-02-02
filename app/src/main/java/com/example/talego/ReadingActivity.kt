package com.example.talego

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ReadingActivity : AppCompatActivity() {

    // UI Components
    private lateinit var ivBack: ImageView
    private lateinit var llSwitchToListen: LinearLayout
    private lateinit var ivBookCover: ImageView
    private lateinit var tvBookTitle: TextView
    private lateinit var tvAuthorName: TextView
    private lateinit var tvChapterTitle: TextView
    private lateinit var tvChapterContent: TextView
    private lateinit var cvPrevChapter: CardView
    private lateinit var cvNextChapter: CardView

    // Book data
    private var bookTitle: String = ""
    private var authorName: String = ""
    private var currentChapter: Int = 1
    private var totalChapters: Int = 40

    private val chapters = mapOf(
        1 to ChapterData(
            "Chapter One",
            "Wandering through the quiet town that feels both strange and familiar, she finds herself drawn to an old bookstore hidden between forgotten alleyways. Its windows are dusty, the sign barely readable, but something about it pulls her in.\n\nInside, the air smells of old paper and forgotten stories. Beneath a flickering light, rows of books stretch toward the ceiling like ancient sentinels guarding secrets from another time."
        ),
        2 to ChapterData(
            "Chapter Two",
            "The old woman behind the counter looks up with knowing eyes, as if she's been waiting for this moment. Her fingers, weathered by time, trace the spine of a leather-bound book that seems to glow in the dim light.\n\n'This one,' she whispers, 'has been waiting for you.' The words send a shiver down her spine, but she can't resist reaching for the mysterious tome."
        ),
        3 to ChapterData(
            "Chapter Three",
            "As her fingers touch the ancient leather, memories that aren't her own begin to flood her mind. Images of a different time, a different place, but somehow achingly familiar.\n\nThe bookstore around her begins to shift and change, walls breathing like living things, and she realizes that this is no ordinary story she's stumbled into."
        )
    )

    data class ChapterData(val title: String, val content: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reading)

        initViews()
        setupData()
        setupClickListeners()
    }

    private fun initViews() {
        ivBack = findViewById(R.id.ivBack)
        llSwitchToListen = findViewById(R.id.llSwitchToListen)
        ivBookCover = findViewById(R.id.ivBookCover)
        tvBookTitle = findViewById(R.id.tvBookTitle)
        tvAuthorName = findViewById(R.id.tvAuthorName)
        tvChapterTitle = findViewById(R.id.tvChapterTitle)
        tvChapterContent = findViewById(R.id.tvChapterContent)
        cvPrevChapter = findViewById(R.id.cvPrevChapter)
        cvNextChapter = findViewById(R.id.cvNextChapter)
    }

    private fun setupData() {
        // Get data from intent or set default values
        bookTitle = intent.getStringExtra("book_title") ?: "Girl in Memory"
        authorName = intent.getStringExtra("author_name") ?: "James Huke"
        currentChapter = intent.getIntExtra("current_chapter", 1)
        totalChapters = intent.getIntExtra("total_chapters", 40)

        // Set book info
        tvBookTitle.text = bookTitle
        tvAuthorName.text = "by $authorName"

        // Load book cover
        val bookCoverRes = intent.getIntExtra("book_cover", R.drawable.book2)
        ivBookCover.setImageResource(bookCoverRes)
    }

    private fun setupClickListeners() {
        ivBack.setOnClickListener {
            onBackPressed()
        }

        llSwitchToListen.setOnClickListener {
            switchToAudioMode()
        }
    }

    private fun switchToAudioMode() {
        val intent = Intent(this, NowListeningActivity::class.java)
        startActivity(intent)
        finish()
    }
}