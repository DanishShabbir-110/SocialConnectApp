package com.danish.feed_api

import androidx.navigation3.runtime.NavKey
import com.danish.navigation.FeatureApi

interface FeedFeatureApi: FeatureApi {
    fun feedEntry(): NavKey
}