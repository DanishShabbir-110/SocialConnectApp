package com.danish.auth_api

import androidx.navigation3.runtime.NavKey
import com.danish.navigation.FeatureApi

interface AuthFeatureApi: FeatureApi {
    fun homeEntry(): NavKey
}