package com.danish.feed_impl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import com.danish.designsystem.components.AppButton
import com.danish.designsystem.components.AppText
import com.danish.designsystem.theme.AppTextStyle
import com.danish.designsystem.theme.AppTheme
import com.danish.domain.feed.model.Post

@Composable
fun FeedContent(posts: LazyPagingItems<Post>) {
    val colors = AppTheme.colors

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // App Header Bar
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    AppText(
                        text = "SocialConnect",
                        style = AppTextStyle.Display,
                        color = colors.primary
                    )
                    AppText(
                        text = "Explore posts from your community",
                        style = AppTextStyle.BodySmall,
                        color = colors.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            // Paging Load States (Refresh / Error / Empty)
            item {
                when (val refresh = posts.loadState.refresh) {
                    is LoadState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = colors.primary
                            )
                        }
                    }

                    is LoadState.Error -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AppText(
                                text = refresh.error.message ?: "Failed to load posts",
                                color = colors.error,
                                style = AppTextStyle.Body
                            )

                            AppButton(
                                text = "Retry",
                                onClick = { posts.retry() }
                            )
                        }
                    }

                    is LoadState.NotLoading -> {
                        if (posts.itemCount == 0) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 64.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                AppText(
                                    text = "No posts found",
                                    style = AppTextStyle.Body,
                                    color = colors.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
            }

            // Post items
            items(
                count = posts.itemCount,
                key = posts.itemKey { it.id }
            ) { index ->
                posts[index]?.let { post ->
                    PostCard(post = post)
                }
            }
        }
    }
}
