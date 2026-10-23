package com.danish.data.feed.repository

import org.koin.core.logger.MESSAGE

class FeedRequestException(
    message: String,
    val statusCode: Int?=null
):Exception(message)