package com.brainbreak.challenge

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class Story(
    val id: Int,
    val title: String,
    val body: String,
    val question: String,
    val choices: List<String>,
    val correctAnswer: Int,
    val ageRange: List<Int>
)

object StoryProvider {

    private var stories: List<Story>? = null

    fun loadStories(context: Context): List<Story> {
        if (stories != null) return stories!!
        val json = context.resources.openRawResource(
            context.resources.getIdentifier("stories", "raw", context.packageName)
        ).bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Story>>() {}.type
        stories = Gson().fromJson(json, type)
        return stories!!
    }

    fun getRandomStory(context: Context): Story? {
        val all = loadStories(context)
        return if (all.isEmpty()) null else all.random()
    }
}
