package com.example.talego

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WriteStoryActivity : AppCompatActivity() {

    private lateinit var storyTitleEditText: EditText
    private lateinit var storyContentEditText: EditText
    private lateinit var publishButton: TextView
    private lateinit var mediaUploadSection: View

    private val PICK_IMAGE_REQUEST = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_write_story)

        initViews()
        setupClickListeners()
        setupTextWatchers()
    }

    private fun initViews() {
        storyTitleEditText = findViewById(R.id.storyTitleEditText)
        storyContentEditText = findViewById(R.id.storyContentEditText)
        publishButton = findViewById(R.id.publishButton)
        mediaUploadSection = findViewById(R.id.mediaUploadSection)
    }

    private fun setupClickListeners() {
        // Back button
        findViewById<ImageView>(R.id.backButton).setOnClickListener {
            onBackPressed()
        }

        // Publish button
        publishButton.setOnClickListener {
            publishStory()
        }

        // More options button
        findViewById<ImageView>(R.id.moreOptionsButton).setOnClickListener {
            showMoreOptions()
        }

        // Media upload section
        mediaUploadSection.setOnClickListener {
            openMediaPicker()
        }
    }

    private fun setupTextWatchers() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updatePublishButtonState()
            }
        }

        storyTitleEditText.addTextChangedListener(textWatcher)
        storyContentEditText.addTextChangedListener(textWatcher)
    }

    private fun updatePublishButtonState() {
        val hasTitle = storyTitleEditText.text.toString().trim().isNotEmpty()
        val hasContent = storyContentEditText.text.toString().trim().isNotEmpty()

        if (hasTitle && hasContent) {
            publishButton.setTextColor(getColor(R.color.primary_orange))
            publishButton.setBackgroundResource(R.drawable.publish_button_active_bg)
            publishButton.isEnabled = true
        } else {
            publishButton.setTextColor(getColor(R.color.text_light))
            publishButton.setBackgroundResource(R.drawable.publish_button_bg)
            publishButton.isEnabled = false
        }
    }

    private fun publishStory() {
        val title = storyTitleEditText.text.toString().trim()
        val content = storyContentEditText.text.toString().trim()

        if (title.isEmpty()) {
            Toast.makeText(this, "Please add a title", Toast.LENGTH_SHORT).show()
            return
        }

        if (content.isEmpty()) {
            Toast.makeText(this, "Please add story content", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: Implement story publishing logic
        Toast.makeText(this, "Story published successfully!", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun showMoreOptions() {
        // TODO: Show popup menu with options like:
        // - Save as draft
        // - Preview
        // - Settings
        Toast.makeText(this, "More options coming soon", Toast.LENGTH_SHORT).show()
    }

    private fun openMediaPicker() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            val imageUri: Uri? = data.data
            if (imageUri != null) {
                // TODO: Handle selected image
                // You can display it in the media section or process it
                Toast.makeText(this, "Image selected", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onBackPressed() {
        val hasContent = storyTitleEditText.text.toString().trim().isNotEmpty() ||
                storyContentEditText.text.toString().trim().isNotEmpty()

        if (hasContent) {
            // TODO: Show dialog asking if user wants to save draft
            // For now, just finish
            super.onBackPressed()
        } else {
            super.onBackPressed()
        }
    }
}