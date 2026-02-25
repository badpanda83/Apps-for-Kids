package com.brainbreak.data

import android.content.Context
import com.brainbreak.challenge.Story
import com.brainbreak.challenge.StoryProvider

class StoryRepository(private val context: Context) {

    fun getAllStories(): List<Story> = StoryProvider.loadStories(context)

    fun getRandomStory(): Story? = StoryProvider.getRandomStory(context)
}
